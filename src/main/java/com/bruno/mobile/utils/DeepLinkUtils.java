package com.bruno.mobile.utils;

import com.bruno.mobile.drivers.DriverManager;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import java.util.Map;
import org.openqa.selenium.JavascriptExecutor;

/**
 * Utilities for Deep Linking.
 */
public class DeepLinkUtils {

  /**
   * Opens a deep link.
   *
   * @param url         The deep link URL.
   * @param packageName The Android package name.
   * @param bundleId    The iOS bundle ID.
   */
  public static void openDeepLink(String url, String packageName, String bundleId) {
    AppiumDriver driver = DriverManager.getDriver();

    if (driver instanceof AndroidDriver) {
      // Android implementation
      // Using mobile:deepLink command
      ((JavascriptExecutor) driver).executeScript("mobile: deepLink", Map.of(
          "url", url,
          "package", packageName
      ));
    } else if (driver instanceof IOSDriver) {
      // iOS implementation
      // Using mobile:deepLink command (if supported by driver) or opening via Safari
      ((JavascriptExecutor) driver).executeScript("mobile: deepLink", Map.of(
          "url", url,
          "bundleId", bundleId
      ));
    }
  }
}
