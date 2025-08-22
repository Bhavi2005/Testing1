package com.opencart.test;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.poi.xssf.usermodel.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class Lab14 {
    WebDriver driver;
    String projectPath = System.getProperty("user.dir");

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.get("https://tutorialsninja.com/demo/index.php");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) driver.quit();
    }

    @Test(dataProvider = "userData")
    public void registerUser(String firstname, String lastname, String email, String phone, String password, String confirmPassword) {
        driver.findElement(By.xpath("//*[@id='top-links']/ul/li[2]/a")).click();
        driver.findElement(By.linkText("Register")).click();

        driver.findElement(By.name("firstname")).sendKeys(firstname);
        driver.findElement(By.name("lastname")).sendKeys(lastname);
        driver.findElement(By.name("email")).sendKeys(email);
        driver.findElement(By.name("telephone")).sendKeys(phone);
        driver.findElement(By.name("password")).sendKeys(password);
        driver.findElement(By.name("confirm")).sendKeys(confirmPassword);

        driver.findElement(By.name("newsletter")).click();
        driver.findElement(By.name("agree")).click();
        driver.findElement(By.xpath("//*[@id='content']/form/div/div/input[2]")).click();
    }

    @DataProvider(name = "userData")
    public Object[][] getData() throws IOException {
        FileInputStream fis = new FileInputStream(new File(projectPath + "\\UserDetails.xlsx"));
        XSSFSheet sheet = new XSSFWorkbook(fis).getSheetAt(0);

        int rowCount = sheet.getPhysicalNumberOfRows();
        int colCount = sheet.getRow(0).getLastCellNum();
        Object[][] data = new Object[rowCount][colCount];

        for (int i = 0; i < rowCount; i++)
            for (int j = 0; j < colCount; j++)
                data[i][j] = sheet.getRow(i).getCell(j).toString();

        return data;
    }
}
