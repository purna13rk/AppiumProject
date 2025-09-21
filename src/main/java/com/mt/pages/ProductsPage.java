package com.mt.pages;

import com.mt.utils.MobileActions;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import java.time.Duration;

public class ProductsPage {
    AndroidDriver driver;
    MobileActions mobileActions;

    public ProductsPage(WebDriver driver) {
        this.driver = (AndroidDriver) driver;
        mobileActions = new MobileActions();
        PageFactory.initElements(new AppiumFieldDecorator(driver, Duration.ofSeconds(5)), this);
    }

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Test.allTheThings() T-Shirt (Red)\")")
    private WebElement product;

    public void scrollToElementAndClick() {
        for (int i=0; i<5; i++){
            if(driver.findElements(AppiumBy.androidUIAutomator("new UiSelector().text(\"Test.allTheThings() T-Shirt (Red)\")")).size()>0){
                break;
            }else {
                mobileActions.scroll(driver);
            }
        }

        mobileActions.tapOnMobileElement(product);
    }
}
