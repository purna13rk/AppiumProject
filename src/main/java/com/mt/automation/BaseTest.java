package com.mt.automation;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import java.time.Duration;

public class BaseTest {
    public static WebDriver driver;

    @BeforeSuite
    public void launchApp(){
        // extends
        // object
        // static
       driver =  DriverFactory.initializeDriver();
       driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @AfterSuite
    public void killServer(){
        driver.quit();
    }

}
