package com.mt.automation;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.WebDriver;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class DriverFactory {


    public static WebDriver initializeDriver(){
        UiAutomator2Options uiAutomator2Options = new UiAutomator2Options();
        uiAutomator2Options.setPlatformName("android");
        uiAutomator2Options.setPlatformVersion("16.0");
        uiAutomator2Options.setApp("C:\\Users\\Vandana\\Downloads\\Android.SauceLabs.Mobile.Sample.app.2.7.1.apk");
        uiAutomator2Options.setDeviceName("emulator-5554");
        uiAutomator2Options.setAutomationName("UiAutomator2");
        uiAutomator2Options.setAppActivity("com.swaglabsmobileapp.MainActivity");
        uiAutomator2Options.autoGrantPermissions();
        try {
           return new AndroidDriver(new URL("http://127.0.0.1:4723"), uiAutomator2Options);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }

    }
    /*public static void killDriver(){
        driver.quit();
    }*/
}
