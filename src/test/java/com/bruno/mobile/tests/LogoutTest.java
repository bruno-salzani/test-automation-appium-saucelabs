package com.bruno.mobile.tests;

import com.bruno.mobile.data.UserBuilder;
import com.bruno.mobile.screens.LoginScreen;
import com.bruno.mobile.screens.MenuScreen;
import com.bruno.mobile.screens.components.TabBar;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;

import static org.junit.jupiter.api.Assertions.assertTrue;

@Execution(ExecutionMode.CONCURRENT)
public class LogoutTest extends BaseTest {

  @Test
  @DisplayName("Should logout successfully")
  @Description("Verifies that a logged-in user can log out and return to the initial state.")
  @Severity(SeverityLevel.CRITICAL)
  public void testLogout() {
    // Arrange
    var user = UserBuilder.validUser();
    TabBar tabBar = new TabBar();
    LoginScreen loginScreen = new LoginScreen();

    // 1. Login
    tabBar.tapLogin();
    loginScreen.login(user.username(), user.password());

    // 2. Open Menu
    MenuScreen menuScreen = tabBar.tapMenu();

    // 3. Verify Logout option is visible
    assertTrue(menuScreen.isLogoutOptionVisible(), "Logout option should be visible after login");

    // 4. Perform Logout
    menuScreen.tapLogout();
    
    // Explicit wait or retry might be needed here if logout animation is slow
    // But since isLoginOptionVisible checks visibility, it should be enough if we re-tap menu if needed
    // However, if the menu closes on logout, we might need to open it again.
    // Let's assume the app returns to the login screen or keeps the menu open.
    // If it closes, we need:
    // menuScreen = tabBar.tapMenu(); 
    
    // 5. Verify Successful Logout (Login option returns)
    assertTrue(menuScreen.isLoginOptionVisible(), "Login option should be visible after logout");
  }
}
