package com.juaracoding.labs.screens;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

public class ShippingScreen {
  private AndroidDriver driver;
  private By firstName = AppiumBy.xpath("//android.widget.EditText[@content-desc=\"test-First Name\"]");
  private By lastName = AppiumBy.xpath("//android.widget.EditText[@content-desc=\"test-Last Name\"]");
  private By postalCode = AppiumBy.xpath("//android.widget.EditText[@content-desc=\"test-Zip/Postal Code\"]");
  private By continueButton = AppiumBy.xpath("//android.view.ViewGroup[@content-desc=\"test-CONTINUE\"]");
  private WebDriverWait wait;

  public ShippingScreen(AndroidDriver driver) {
    this.driver = driver;
    this.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    wait = new WebDriverWait(driver, Duration.ofSeconds(20));
  }
  
  public void fillFirstName(String firstName) {
    driver.findElement(this.firstName).sendKeys(firstName);
  }


  public void fillLastName(String lastName) {
    driver.findElement(this.lastName).sendKeys(lastName);
  }
  
  public void fillPostalCode(String postalCode) {
    driver.findElement(this.postalCode).sendKeys(postalCode);
  }

  public void click() {
    wait.until(ExpectedConditions.presenceOfElementLocated(continueButton)).click();
  }

  public void fillShippingInformation(String lastName, String firstName, String postalCode) {
    fillFirstName(firstName);
    fillLastName(lastName);
    fillPostalCode(postalCode);
    click();
  }
}
