package com.bruno.mobile.screens;

import com.bruno.mobile.screens.common.BaseScreen;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import io.qameta.allure.Step;
import org.openqa.selenium.WebElement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Page Object for Menu Screen.
 */
public class MenuScreen extends BaseScreen {

  private static final Logger log = LoggerFactory.getLogger(MenuScreen.class);

  @AndroidFindBy(accessibility = "menu item log out")
  @iOSXCUITFindBy(accessibility = "menu item log out")
  private WebElement logoutButton;

  @AndroidFindBy(accessibility = "menu item log in")
  @iOSXCUITFindBy(accessibility = "menu item log in")
  private WebElement loginButton;

  /**
   * Taps the Logout button.
   */
  @Step("Tap Logout")
  public void tapLogout() {
    log.info("Tapping Logout button");
    click(logoutButton);
    // Confirm logout dialog if exists (handling optional alert)
    try {
      // Assuming there might be a confirmation dialog
      // click(confirmButton); 
    } catch (Exception e) {
      // No dialog, proceed
    }
  }

  /**
   * Checks if the Login option is visible.
   *
   * @return true if visible, false otherwise.
   */
  @Step("Check if Login option is visible")
  public boolean isLoginOptionVisible() {
    return loginButton.isDisplayed();
  }

  /**
   * Checks if the Logout option is visible.
   *
   * @return true if visible, false otherwise.
   */
  @Step("Check if Logout option is visible")
  public boolean isLogoutOptionVisible() {
    try {
      return logoutButton.isDisplayed();
    } catch (Exception e) {
      return false;
    }
  }
}
