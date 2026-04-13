package org.gali;

import org.gali.driver.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;

public class BaseTest {

    protected WebDriver driver;
    protected static final String BASE_URL = "http://training.skillo-bg.com:4200";

    @BeforeMethod
    public void setUp(){
        driver = DriverFactory.getDriver("chrome");
        driver.get(BASE_URL);

    }
    @AfterMethod(alwaysRun = true)
    public void tearDown(){
        System.out.println(">>> Tear down started.");
        DriverFactory.quitDriver();
    }


}
