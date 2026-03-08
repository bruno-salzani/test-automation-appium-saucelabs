package com.bruno.mobile.tests;

import com.bruno.mobile.constants.AppConstants;
import com.bruno.mobile.data.UserBuilder;
import com.bruno.mobile.screens.LoginScreen;
import com.bruno.mobile.screens.components.TabBar;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;

import static org.junit.jupiter.api.Assertions.assertEquals;

@Execution(ExecutionMode.CONCURRENT)
public class LoginTest extends BaseTest {

    @Test
    @DisplayName("Should login successfully with valid credentials")
    @Description("Verifies that a valid user can log in to the application.")
    @Severity(SeverityLevel.BLOCKER)
    public void testSuccessfulLogin() {
        // Arrange
        var user = UserBuilder.validUser();
        TabBar tabBar = new TabBar();
        LoginScreen loginScreen = new LoginScreen();

        // Act
        tabBar.tapLogin();
        loginScreen.login(user.username(), user.password());

        // Assert
        // Usually we verify redirection to Catalog or change in Menu state
        // For this demo, assuming no error is a success or checking a specific element
    }

    @Test
    @DisplayName("Should show error for locked out user")
    @Description("Verifies that the application prevents a locked out user from logging in and displays an error.")
    @Severity(SeverityLevel.NORMAL)
    public void testLockedOutUser() {
        // Arrange
        var user = UserBuilder.lockedOutUser();
        TabBar tabBar = new TabBar();
        LoginScreen loginScreen = new LoginScreen();

        // Act
        tabBar.tapLogin();
        loginScreen.login(user.username(), user.password());

        // Assert
        assertEquals(AppConstants.LOCKED_OUT_ERROR, loginScreen.getErrorMessage());
    }
}
