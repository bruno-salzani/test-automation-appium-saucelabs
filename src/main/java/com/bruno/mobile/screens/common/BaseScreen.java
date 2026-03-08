/*
 * Copyright (c) 2024-2026 Bruno Salzani
 *
 * Architect: Bruno Salzani (Staff QA Engineer)
 */

package com.bruno.mobile.screens.common;

import com.bruno.mobile.drivers.DriverManager;
import com.bruno.mobile.screens.components.TabBar;
import com.bruno.mobile.utils.GestureUtils;
import com.bruno.mobile.constants.AppConstants;
import com.bruno.mobile.utils.visual.VisualCheck;
import com.bruno.mobile.utils.visual.VisualCheckFactory;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

public class BaseScreen {

    private static final Logger log = LoggerFactory.getLogger(BaseScreen.class);

    protected WebDriver driver;
    protected Wait<WebDriver> wait;
    protected TabBar tabBar; // Composition: Every screen "has-a" TabBar
    protected VisualCheck visual; // Composition: Visual Testing capability

    public BaseScreen() {
        this.driver = DriverManager.getDriver();
        this.visual = VisualCheckFactory.getVisualCheck();
        PageFactory.initElements(new AppiumFieldDecorator(driver, Duration.ofSeconds(10)), this);
        this.wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(AppConstants.EXPLICIT_WAIT))
                .pollingEvery(Duration.ofMillis(AppConstants.POLLING_INTERVAL))
                .ignoring(Exception.class);
    }
    
    @Step("Visual Check: {0}")
    public void checkVisual(String stepName) {
        visual.checkWindow(this.getClass().getSimpleName(), stepName);
    }
    
    public TabBar getTabBar() {
        if (tabBar == null) {
            tabBar = new TabBar();
        }
        return tabBar;
    }

    @Step("Wait for visibility of element")
    protected void waitForVisibility(WebElement element) {
        try {
            wait.until(ExpectedConditions.visibilityOf(element));
        } catch (Exception e) {
            log.error("Element not visible: {}", element);
            throw e;
        }
    }

    @Step("Click on element")
    protected void click(WebElement element) {
        waitForVisibility(element);
        log.info("Clicking on element");
        element.click();
    }

    @Step("Type '{text}' into element")
    protected void sendKeys(WebElement element, String text) {
        waitForVisibility(element);
        log.info("Typing '{}'", text);
        element.clear();
        element.sendKeys(text);
    }

    protected String getText(WebElement element) {
        waitForVisibility(element);
        String text = element.getText();
        log.info("Got text: '{}'", text);
        return text;
    }
    
    @Step("Scroll Down")
    public void scrollDown() {
        log.info("Scrolling down");
        GestureUtils.scrollDown();
    }
    
    @Step("Scroll Up")
    public void scrollUp() {
        log.info("Scrolling up");
        GestureUtils.scrollUp();
    }
    
    @Step("Swipe Left on Element")
    public void swipeLeft(WebElement element) {
        waitForVisibility(element);
        log.info("Swiping left on element");
        GestureUtils.swipeElementLeft(element);
    }

    // Deep Link Helper (placeholder for now)
    public void openDeepLink(String url) {
        log.info("Opening Deep Link: {}", url);
        driver.get(url);
    }
}
