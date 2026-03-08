package com.bruno.mobile.screens.components;

import com.bruno.mobile.screens.CartScreen;
import com.bruno.mobile.screens.CatalogScreen;
import com.bruno.mobile.screens.MenuScreen;
import com.bruno.mobile.screens.common.BaseScreen;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import io.qameta.allure.Step;
import org.openqa.selenium.WebElement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TabBar extends BaseScreen {

    private static final Logger log = LoggerFactory.getLogger(TabBar.class);

    @AndroidFindBy(accessibility = "menu item catalog")
    @iOSXCUITFindBy(accessibility = "tab bar option catalog")
    private WebElement catalogTab;

    @AndroidFindBy(accessibility = "menu item cart")
    @iOSXCUITFindBy(accessibility = "tab bar option cart")
    private WebElement cartTab;
    
    @AndroidFindBy(accessibility = "menu item log in")
    @iOSXCUITFindBy(accessibility = "tab bar option menu") // iOS usually has a burger menu or profile
    private WebElement loginTab;

    @Step("Navigate to Catalog via TabBar")
    public CatalogScreen tapCatalog() {
        log.info("Tapping Catalog Tab");
        click(catalogTab);
        return new CatalogScreen();
    }

    @Step("Navigate to Cart via TabBar")
    public CartScreen tapCart() {
        log.info("Tapping Cart Tab");
        click(cartTab);
        return new CartScreen();
    }
    
    @Step("Navigate to Menu")
    public MenuScreen tapMenu() {
         log.info("Tapping Menu Tab");
         click(loginTab); // Assuming the login tab acts as a menu toggle when logged in or out
         return new MenuScreen();
    }

    @Step("Navigate to Login")
    public void tapLogin() {
         log.info("Tapping Login Tab (or Menu -> Login)");
         click(loginTab);
    }
}
