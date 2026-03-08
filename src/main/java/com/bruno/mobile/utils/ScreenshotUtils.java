package com.bruno.mobile.utils;

import com.bruno.mobile.drivers.DriverManager;
import io.qameta.allure.Attachment;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

/**
 * Utilities for capturing screenshots.
 */
public class ScreenshotUtils {

  /**
   * Captures a screenshot and attaches it to the Allure report.
   *
   * @return The screenshot bytes.
   */
  @Attachment(value = "Page Screenshot", type = "image/png")
  public static byte[] captureScreenshot() {
    return ((TakesScreenshot) DriverManager.getDriver()).getScreenshotAs(OutputType.BYTES);
  }
}
