package com.juaracoding.labs.screens;

import org.openqa.selenium.By;
import java.time.Duration;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

public class CheckoutScreen {
    private AndroidDriver driver;
   private By checkoutButton = AppiumBy.xpath("//android.view.ViewGroup[@content-desc=\"test-Cart\"]");
   private By checkoutContinue = AppiumBy.xpath("//android.view.ViewGroup[@content-desc=\"test-CHECKOUT\"]");


  public CheckoutScreen(AndroidDriver driver) {
    this.driver = driver;
    this.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
  }

  public void clickCheckout() {
    driver.findElement(checkoutButton).click();
  }

  public void nextCheckout() {
    driver.findElement(checkoutContinue).click();
  }
}
