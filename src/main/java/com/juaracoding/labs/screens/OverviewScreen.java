package com.juaracoding.labs.screens;

import java.util.HashMap;
import java.util.Map;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

public class OverviewScreen {
  
  private AndroidDriver driver;
  private By contentDescription = AppiumBy.xpath("//android.widget.ScrollView[@content-desc=\"test-CHECKOUT: OVERVIEW\"]");
  private By finishButton = AppiumBy.xpath("//android.view.ViewGroup[@content-desc=\"test-FINISH\"]");
  private WebDriverWait wait;

  public OverviewScreen(AndroidDriver driver) {
    this.driver = driver;
    this.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

    wait = new WebDriverWait(driver, Duration.ofSeconds(10));
  }


public void scroll() {
  JavascriptExecutor js = (JavascriptExecutor) driver;
  String id = ((RemoteWebElement) driver.findElement(contentDescription)).getId();


  
  WebElement el = wait.until(
    ExpectedConditions.presenceOfElementLocated(contentDescription) // By.id, By.xpath, dll
  );

  // Scroll gesture pakai elementId
  Map<String, Object> params = new HashMap<>();
  params.put("elementId", ((RemoteWebElement) el).getId());
  params.put("direction", "down");
  params.put("percent", 0.7);
  params.put("speed", 1000);

  js.executeScript("mobile: scrollGesture", params);
}

  public void click() {
    wait.until(
      ExpectedConditions.presenceOfElementLocated(finishButton) // By.id, By.xpath, dll
    ).click();
   
  }
}
