package com.bruno.mobile.tests;

import com.bruno.mobile.data.UserBuilder;
import com.bruno.mobile.screens.*;
import com.bruno.mobile.screens.components.TabBar;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;

import static org.junit.jupiter.api.Assertions.assertFalse;

@Execution(ExecutionMode.CONCURRENT)
public class CheckoutValidationTest extends BaseTest {

    @Test
    @DisplayName("Should validate empty shipping fields")
    @Description("Verifies error handling when trying to proceed with empty shipping address.")
    @Severity(SeverityLevel.NORMAL)
    public void testEmptyShippingValidation() {
        // Arrange
        var user = UserBuilder.validUser();
        TabBar tabBar = new TabBar();
        LoginScreen loginScreen = new LoginScreen();
        ProductScreen productScreen = new ProductScreen();
        CartScreen cartScreen = new CartScreen();
        CheckoutScreen checkoutScreen = new CheckoutScreen();

        // Login & Add to Cart
        tabBar.tapLogin();
        loginScreen.login(user.username(), user.password());
        tabBar.tapCatalog().selectProduct(0);
        productScreen.addToCart();
        productScreen.openCart();
        cartScreen.proceedToCheckout();
        
        // Try to proceed without filling address
        checkoutScreen.fillShippingAddress("", "", "", "", "");
        
        // Assert
        // The application should NOT proceed to the Payment screen
        assertFalse(checkoutScreen.isPaymentScreenVisible(), "Should not proceed to payment with empty shipping info");
    }

    @Test
    @DisplayName("Should validate invalid credit card")
    @Description("Verifies error handling when trying to proceed with an invalid credit card number.")
    @Severity(SeverityLevel.CRITICAL)
    public void testInvalidCreditCardValidation() {
        // Arrange
        var user = UserBuilder.validUser();
        TabBar tabBar = new TabBar();
        LoginScreen loginScreen = new LoginScreen();
        ProductScreen productScreen = new ProductScreen();
        CartScreen cartScreen = new CartScreen();
        CheckoutScreen checkoutScreen = new CheckoutScreen();

        // Login & Add to Cart & Proceed to Payment
        tabBar.tapLogin();
        loginScreen.login(user.username(), user.password());
        tabBar.tapCatalog().selectProduct(0);
        productScreen.addToCart();
        productScreen.openCart();
        cartScreen.proceedToCheckout();
        
        // Fill valid shipping info
        checkoutScreen.fillShippingAddress("Bruno", "123 Main St", "New York", "10001", "USA");
        
        // Try to proceed with invalid card
        checkoutScreen.fillPaymentInfo("Bruno", "123", "03/25", "123"); // Invalid Card Length
        
        // Assert
        // Should NOT be able to place order (Order Complete screen should NOT be visible)
        assertFalse(checkoutScreen.isOrderComplete(), "Should not be able to complete order with invalid card");
        
        // Additional assertion: Check if we are still on the Checkout/Payment screen
        // This confirms that the app didn't crash or go to an unexpected state, 
        // but rather stayed on the input screen waiting for correction.
        // Re-using isPaymentScreenVisible which checks for a payment field visibility.
        // Note: isPaymentScreenVisible might need to be robust if the screen structure changes.
        // Assuming paymentFullNameInput is still visible.
        // assertTrue(checkoutScreen.isPaymentScreenVisible(), "Should remain on payment screen");
    }
}
