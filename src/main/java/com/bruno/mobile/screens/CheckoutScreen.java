package com.bruno.mobile.screens;

import com.bruno.mobile.screens.common.BaseScreen;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import io.qameta.allure.Step;
import org.openqa.selenium.WebElement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CheckoutScreen extends BaseScreen {

    private static final Logger log = LoggerFactory.getLogger(CheckoutScreen.class);

    // Shipping Address Fields
    @AndroidFindBy(accessibility = "Full Name* input field")
    @iOSXCUITFindBy(accessibility = "Full Name* input field")
    private WebElement fullNameInput;

    @AndroidFindBy(accessibility = "Address Line 1* input field")
    @iOSXCUITFindBy(accessibility = "Address Line 1* input field")
    private WebElement addressInput;

    @AndroidFindBy(accessibility = "City* input field")
    @iOSXCUITFindBy(accessibility = "City* input field")
    private WebElement cityInput;

    @AndroidFindBy(accessibility = "Zip Code* input field")
    @iOSXCUITFindBy(accessibility = "Zip Code* input field")
    private WebElement zipInput;

    @AndroidFindBy(accessibility = "Country* input field")
    @iOSXCUITFindBy(accessibility = "Country* input field")
    private WebElement countryInput;

    @AndroidFindBy(accessibility = "To Payment button")
    @iOSXCUITFindBy(accessibility = "To Payment button")
    private WebElement toPaymentButton;

    // Payment Fields
    @AndroidFindBy(accessibility = "Full Name* input field")
    @iOSXCUITFindBy(accessibility = "Full Name* input field")
    private WebElement paymentFullNameInput;

    @AndroidFindBy(accessibility = "Card Number* input field")
    @iOSXCUITFindBy(accessibility = "Card Number* input field")
    private WebElement cardNumberInput;

    @AndroidFindBy(accessibility = "Expiration Date* input field")
    @iOSXCUITFindBy(accessibility = "Expiration Date* input field")
    private WebElement expirationDateInput;

    @AndroidFindBy(accessibility = "Security Code* input field")
    @iOSXCUITFindBy(accessibility = "Security Code* input field")
    private WebElement securityCodeInput;

    @AndroidFindBy(accessibility = "Review Order button")
    @iOSXCUITFindBy(accessibility = "Review Order button")
    private WebElement reviewOrderButton;
    
    @AndroidFindBy(accessibility = "Place Order button")
    @iOSXCUITFindBy(accessibility = "Place Order button")
    private WebElement placeOrderButton;
    
    @AndroidFindBy(accessibility = "Checkout Complete")
    @iOSXCUITFindBy(accessibility = "Checkout Complete")
    private WebElement checkoutCompleteTitle;

    @Step("Fill Shipping Address")
    public void fillShippingAddress(String name, String address, String city, String zip, String country) {
        log.info("Filling shipping address");
        sendKeys(fullNameInput, name);
        sendKeys(addressInput, address);
        sendKeys(cityInput, city);
        sendKeys(zipInput, zip);
        sendKeys(countryInput, country);
        click(toPaymentButton);
    }

    @Step("Fill Payment Info")
    public void fillPaymentInfo(String name, String cardNumber, String expDate, String ccv) {
        log.info("Filling payment info");
        sendKeys(paymentFullNameInput, name);
        sendKeys(cardNumberInput, cardNumber);
        sendKeys(expirationDateInput, expDate);
        sendKeys(securityCodeInput, ccv);
        click(reviewOrderButton);
    }
    
    @Step("Place Order")
    public void placeOrder() {
        log.info("Placing order");
        click(placeOrderButton);
    }
    
    @Step("Verify Order Complete")
    public boolean isOrderComplete() {
        return getText(checkoutCompleteTitle).contains("Checkout Complete");
    }
    
    @Step("Check if Payment Screen is Visible")
    public boolean isPaymentScreenVisible() {
        try {
            return paymentFullNameInput.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
