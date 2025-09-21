package org.src.Appium;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import java.awt.*;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Collections;

public class DriverLaunch {
    AndroidDriver driver;

    @BeforeSuite
    public void applicationLaunch() throws MalformedURLException {
        UiAutomator2Options uiAutomator2Options = new UiAutomator2Options();
        uiAutomator2Options.setPlatformName("android");
        uiAutomator2Options.setPlatformVersion("16.0");
        uiAutomator2Options.setApp("C:\\Users\\Vandana\\Downloads\\Android.SauceLabs.Mobile.Sample.app.2.7.1.apk");
        uiAutomator2Options.setDeviceName("emulator-5554");
        uiAutomator2Options.setAutomationName("UiAutomator2");
        uiAutomator2Options.setAppActivity("com.swaglabsmobileapp.MainActivity");
        uiAutomator2Options.autoGrantPermissions();
        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), uiAutomator2Options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test
    public void login() {
        driver.findElement(AppiumBy.accessibilityId("test-Username")).sendKeys("standard_user");
        driver.findElement(AppiumBy.accessibilityId("test-Password")).sendKeys("secret_sauce");
        driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"LOGIN\")")).click();
    }

    @Test(dependsOnMethods = "login")
    public void orderItem() throws InterruptedException {
        Thread.sleep(5000);
        scroll();
        Thread.sleep(5000);
        /*driver.findElement(
                AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true))" +
                                ".scrollIntoView(new UiSelector().text(\"Test.allTheThings()T - Shirt(Red)\"));"));*/

        for (int i=0; i<5; i++){
            if(driver.findElements(AppiumBy.androidUIAutomator("new UiSelector().text(\"Test.allTheThings() T-Shirt (Red)\")")).size()>0){
                break;
            }else {
                scroll();
            }
        }
        driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"Test.allTheThings() T-Shirt (Red)\")")).click();

    }

    public void scroll(){
        Dimension dimension = driver.manage().window().getSize();

        int startY = (int) (dimension.getHeight() * .70);
        int endY = (int) (dimension.getHeight() * 0.30);
        int x = dimension.getWidth()/2;

        PointerInput pointerInput = new PointerInput(PointerInput.Kind.TOUCH, "finger1");
        Sequence sequence =  new Sequence(pointerInput, 1);
        sequence.addAction(
                pointerInput.createPointerMove(Duration.ZERO,
                        PointerInput.Origin.viewport(), x, startY));

        sequence.addAction(pointerInput.createPointerDown(
                PointerInput.MouseButton.LEFT.asArg()));

        sequence.addAction(new Pause(pointerInput, Duration.ofSeconds(3)));

        sequence.addAction(pointerInput.createPointerMove(Duration.ofSeconds(2), PointerInput.Origin.viewport(), x, endY));

        sequence.addAction(pointerInput.createPointerUp(
                PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singleton(sequence));




    }
}

