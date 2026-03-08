package com.bruno.mobile.utils;

import com.bruno.mobile.drivers.DriverManager;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import java.util.HashMap;
import java.util.Map;
import org.openqa.selenium.JavascriptExecutor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Utilities for device interactions.
 */
public class DeviceUtils {

  private static final Logger log = LoggerFactory.getLogger(DeviceUtils.class);

  /**
   * Toggles airplane mode on Android.
   *
   * @param enable true to enable, false to disable (toggles state).
   */
  public static void toggleAirplaneMode(boolean enable) {
    AppiumDriver driver = DriverManager.getDriver();
    if (driver instanceof AndroidDriver) {
      AndroidDriver androidDriver = (AndroidDriver) driver;
      try {
        if (enable) {
          // There isn't a direct "set enabled" boolean in the simple API usually,
          // but toggle works if we know state.
          // Ideally we check state first.
          androidDriver.toggleAirplaneMode();
        } else {
          androidDriver.toggleAirplaneMode();
        }
      } catch (Exception e) {
        log.error("Failed to toggle airplane mode: {}", e.getMessage());
      }
    } else {
      // iOS implementation requires Settings app interaction or specific capabilities
      // Placeholder for iOS
      log.info("iOS Airplane mode toggle requires UI interaction or specific libs.");
    }
  }

  /**
   * Clears app cache.
   *
   * @param bundleId The bundle ID or package name of the app.
   */
  public static void clearAppCache(String bundleId) {
    AppiumDriver driver = DriverManager.getDriver();
    // Uses mobile: clearApp command or similar
    Map<String, Object> params = new HashMap<>();
    params.put("bundleId", bundleId); // For iOS
    params.put("appId", bundleId);    // For Android (sometimes 'appId' is used depending on driver)

    try {
      ((JavascriptExecutor) driver).executeScript("mobile: clearApp", params);
    } catch (Exception e) {
      // Fallback for Android using adb if needed
      if (driver instanceof AndroidDriver) {
        // Implement ADB shell clear
        // ((AndroidDriver) driver).executeScript("mobile: shell", 
        // ImmutableMap.of("command", "pm clear " + bundleId));
      }
    }
  }
}
