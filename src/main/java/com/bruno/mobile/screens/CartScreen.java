package com.bruno.mobile.screens;

import com.bruno.mobile.screens.common.BaseScreen;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import io.qameta.allure.Step;
import org.openqa.selenium.WebElement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class CartScreen extends BaseScreen {

    private static final Logger log = LoggerFactory.getLogger(CartScreen.class);

    @AndroidFindBy(accessibility = "Confirms products for checkout")
    @iOSXCUITFindBy(accessibility = "Confirms products for checkout")
    private WebElement checkoutButton;
    
    @AndroidFindBy(accessibility = "total price")
    @iOSXCUITFindBy(accessibility = "total price")
    private WebElement totalPrice;
    
    @AndroidFindBy(xpath = "//android.view.ViewGroup[@content-desc='remove item']")
    @iOSXCUITFindBy(accessibility = "remove item")
    private List<WebElement> removeButtons;
    
    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc='No Items']")
    @iOSXCUITFindBy(accessibility = "No Items")
    private WebElement noItemsLabel;

    @Step("Proceed to Checkout")
    public void proceedToCheckout() {
        log.info("Proceeding to checkout");
        click(checkoutButton);
    }
    
    @Step("Get Total Price")
    public String getTotalPrice() {
        return getText(totalPrice);
    }
    
    @Step("Remove first item from cart")
    public void removeFirstItem() {
        log.info("Removing first item from cart");
        if (!removeButtons.isEmpty()) {
            click(removeButtons.get(0));
        } else {
            log.warn("No items to remove");
        }
    }
    
    @Step("Verify Cart is Empty")
    public boolean isCartEmpty() {
        try {
            return noItemsLabel.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
