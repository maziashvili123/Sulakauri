package org.example.login;

import Utils.ConfigReader;
import Utils.DriverManager;
import Utils.Utils;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = DriverManager.getDriver();
        driver.manage().window().maximize();
        driver.get(ConfigReader.get("base.url"));
        Utils.logInfo("navigate to :" + ConfigReader.get("base.url"));
    }

    @AfterMethod
    public void tearDown() {
        DriverManager.quit();

    }
    public void assertString(String act ,String exp){
        Assert.assertEquals(act, exp, "costum error msg ");
        Utils.logInfo(" *ASSETION* : act: [" + act + " ] and exp :  [" + exp + " ] ");

    }
}
