package org.src.Appium;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.devtools.v139.network.model.WebSocketRequest;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.*;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class Practice {
    AndroidDriver driver;

   @Test
    public void setDriver() throws MalformedURLException {
        UiAutomator2Options uiAutomator2Options = new UiAutomator2Options();
        uiAutomator2Options.setPlatformName("Android");
        uiAutomator2Options.setPlatformVersion("16");
        uiAutomator2Options.setDeviceName("");
        uiAutomator2Options.setAutomationName("uiAutomator2");
        uiAutomator2Options.setApp("C:\\Users\\Vandana\\Downloads\\Android.SauceLabs.Mobile.Sample.app.2.7.1.apk");
        uiAutomator2Options.setAppActivity("com.swaglabsmobileapp.MainActivity");
        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"),uiAutomator2Options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.findElement(AppiumBy.accessibilityId("test-Username")).sendKeys("standard_user");
        driver.findElement(AppiumBy.xpath("//*[@text=\"Password\"]")).sendKeys("secret_sauce");
        driver.findElement(AppiumBy.androidUIAutomator("\t\n" +
                "new UiSelector().description(\"test-LOGIN\")")).click();
        WebElement Element= driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"PRODUCTS\")"));

       System.out.println(Element.getText());
       Assert.assertEquals("PRODUCTS",Element.getText());
      driver.findElement(AppiumBy.androidUIAutomator(
               "new UiScrollable(new UiSelector().scrollable(true))" +
                       ".scrollIntoView(new UiSelector().text(\"Test.allTheThings() T-Shirt (Red)\"))")).click();

       /*driver.findElement(AppiumBy.androidUIAutomator(
               "new UiScrollable(new UiSelector().scrollable(true))" +
                       ".scrollIntoView(new UiSelector().text(\"ADD TO CART\"))")).click();*/
       WebElement Add = driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"ADD TO CART\")"));
       JavascriptExecutor js = (JavascriptExecutor) driver;
       Map<String, Object> params = new HashMap<>();
       params.put("direction", "down");
       params.put("strategy","-android uiautomator");
       params.put("selector","ADD TO CART");
       params.put("element", ((RemoteWebElement) Add).getId());
       js.executeScript("mobile: scroll", params);


    }
}


//new UiSelector().text("ADD TO CART")
