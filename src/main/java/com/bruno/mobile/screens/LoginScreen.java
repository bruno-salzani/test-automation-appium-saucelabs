package com.bruno.mobile.screens;

import com.bruno.mobile.screens.common.BaseScreen;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import io.qameta.allure.Step;
import org.openqa.selenium.WebElement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoginScreen extends BaseScreen {

    private static final Logger log = LoggerFactory.getLogger(LoginScreen.class);

    @AndroidFindBy(accessibility = "Username input field")
    @iOSXCUITFindBy(accessibility = "Username input field")
    private WebElement usernameInput;

    @AndroidFindBy(accessibility = "Password input field")
    @iOSXCUITFindBy(accessibility = "Password input field")
    private WebElement passwordInput;

    @AndroidFindBy(accessibility = "Login button")
    @iOSXCUITFindBy(accessibility = "Login button")
    private WebElement loginButton;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, 'Sorry')]")
    @iOSXCUITFindBy(accessibility = "Sorry, this user has been locked out.")
    private WebElement errorMessage;

    @Step("Login with username: {0}")
    public void login(String username, String password) {
        log.info("Attempting to login with user: {}", username);
        sendKeys(usernameInput, username);
        sendKeys(passwordInput, password);
        click(loginButton);
    }

    @Step("Get error message text")
    public String getErrorMessage() {
        log.info("Retrieving error message text");
        return getText(errorMessage);
    }
}
