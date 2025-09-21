package com.mt.pages;

import com.mt.utils.MobileActions;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import java.time.Duration;

public class LoginPage {
    MobileActions mobileActions;

    public LoginPage(WebDriver driver) {
        PageFactory.initElements(new AppiumFieldDecorator(driver, Duration.ofSeconds(5)), this);
        mobileActions = new MobileActions();
    }

    @AndroidFindBy(accessibility = "test-Username")
    private WebElement userNameInputField;

    @AndroidFindBy(accessibility = "test-Password")
    private WebElement passwordNameInputField;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"LOGIN\")")
    private WebElement signInButton;

    public void login(String userName, String passWord) {
        mobileActions.typeValue(userNameInputField, userName);
        mobileActions.typeValue(passwordNameInputField, passWord);
        mobileActions.tapOnMobileElement(signInButton);

    }
}
