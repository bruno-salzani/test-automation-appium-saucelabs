package com.bruno.mobile.utils;

import com.bruno.mobile.drivers.DriverManager;
import io.appium.java_client.AppiumDriver;
import java.time.Duration;
import java.util.Collections;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

/**
 * Utilities for W3C Gestures (Swipe, Scroll).
 */
public class GestureUtils {

  private static final String FINGER = "finger";

  /**
   * Scrolls down the screen.
   */
  public static void scrollDown() {
    AppiumDriver driver = DriverManager.getDriver();
    Dimension size = driver.manage().window().getSize();

    int startX = size.width / 2;
    int startY = (int) (size.height * 0.8);
    int endY = (int) (size.height * 0.2);

    performSwipe(startX, startY, startX, endY);
  }

  /**
   * Scrolls up the screen.
   */
  public static void scrollUp() {
    AppiumDriver driver = DriverManager.getDriver();
    Dimension size = driver.manage().window().getSize();

    int startX = size.width / 2;
    int startY = (int) (size.height * 0.2);
    int endY = (int) (size.height * 0.8);

    performSwipe(startX, startY, startX, endY);
  }

  /**
   * Swipes an element to the left.
   *
   * @param element The element to swipe.
   */
  public static void swipeElementLeft(WebElement element) {
    Point location = element.getLocation();
    Dimension size = element.getSize();

    int startX = location.x + (int) (size.width * 0.9);
    int endX = location.x + (int) (size.width * 0.1);
    int y = location.y + (size.height / 2);

    performSwipe(startX, y, endX, y);
  }

  private static void performSwipe(int startX, int startY, int endX, int endY) {
    AppiumDriver driver = DriverManager.getDriver();
    PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, FINGER);

    Sequence swipe = new Sequence(finger, 1);

    swipe.addAction(finger.createPointerMove(Duration.ofMillis(0),
        PointerInput.Origin.viewport(), startX, startY));
    swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
    swipe.addAction(new Pause(finger, Duration.ofMillis(100)));
    swipe.addAction(finger.createPointerMove(Duration.ofMillis(600),
        PointerInput.Origin.viewport(), endX, endY));
    swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

    driver.perform(Collections.singletonList(swipe));
  }
}
