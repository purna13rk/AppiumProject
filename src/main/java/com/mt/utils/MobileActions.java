package com.mt.utils;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import java.time.Duration;
import java.util.Collections;

public class MobileActions {

    public void tapOnMobileElement(WebElement element){
        element.click();
    }
    public void typeValue(WebElement element, String value){
        element.sendKeys(value);
    }

    public void scroll(AndroidDriver driver){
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
