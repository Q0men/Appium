package com.juaracoding.labs.screens;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

public class FinalCheckoutInformation {
  private AndroidDriver driver;
  private By message = AppiumBy.xpath("//android.widget.TextView[@text=\"THANK YOU FOR YOU ORDER\"]");
  private WebDriverWait wait;

  public FinalCheckoutInformation(AndroidDriver driver) {
    this.driver = driver;
    this.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    
    wait = new WebDriverWait(driver, Duration.ofSeconds(10));
  }

  public String getMessage() {
    return wait.until(ExpectedConditions.presenceOfElementLocated(message)).getText();
  }
}
