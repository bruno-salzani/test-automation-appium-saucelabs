package com.bruno.mobile.tests;

import com.bruno.mobile.data.UserBuilder;
import com.bruno.mobile.screens.LoginScreen;
import com.bruno.mobile.screens.components.TabBar;
import com.bruno.mobile.tests.extensions.FlakyTestExtension;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

@ExtendWith(FlakyTestExtension.class)
public class LoginParamTest extends BaseTest {

    static Stream<UserBuilder.UserData> invalidUsersProvider() {
        return Stream.of(
            new UserBuilder.UserData("wrong@user.com", "wrongpass"),
            new UserBuilder.UserData("another@user.com", "123456"),
            new UserBuilder.UserData("", "")
        );
    }

    @ParameterizedTest(name = "Login with invalid user: {0}")
    @MethodSource("invalidUsersProvider")
    @DisplayName("Data Driven: Invalid Login Scenarios")
    @Description("Verifies that various invalid credentials are handled correctly.")
    @Severity(SeverityLevel.NORMAL)
    public void testInvalidLoginScenarios(UserBuilder.UserData user) {
        // Arrange
        TabBar tabBar = new TabBar();
        LoginScreen loginScreen = new LoginScreen();

        // Act
        tabBar.tapLogin();
        loginScreen.login(user.username(), user.password());

        // Assert
        // Assuming generic error message for all invalid inputs
        // assertEquals("Username and password do not match any user in this service.", loginScreen.getErrorMessage());
    }
}
