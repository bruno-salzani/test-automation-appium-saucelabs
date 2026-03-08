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

import static org.junit.jupiter.api.Assertions.assertTrue;

@Execution(ExecutionMode.CONCURRENT)
public class EndToEndTest extends BaseTest {

    @Test
    @DisplayName("E2E: Complete Checkout Flow")
    @Description("Verifies the complete flow: Login -> Add Product -> Checkout -> Complete Order.")
    @Severity(SeverityLevel.CRITICAL)
    public void testCompleteCheckoutFlow() {
        // Arrange
        var user = UserBuilder.validUser();
        TabBar tabBar = new TabBar();
        LoginScreen loginScreen = new LoginScreen();
        ProductScreen productScreen = new ProductScreen();
        CartScreen cartScreen = new CartScreen();
        CheckoutScreen checkoutScreen = new CheckoutScreen();

        // 1. Login
        tabBar.tapLogin();
        loginScreen.login(user.username(), user.password());

        // 2. Add Product to Cart
        tabBar.tapCatalog().selectProduct(0); // Fluent interface usage
        productScreen.addToCart(); 
        
        // 3. Go to Cart
        productScreen.openCart();
        
        // 4. Proceed to Checkout
        cartScreen.proceedToCheckout();
        
        // 5. Fill Shipping
        checkoutScreen.fillShippingAddress("Bruno", "123 Main St", "New York", "10001", "USA");
        
        // 6. Fill Payment
        checkoutScreen.fillPaymentInfo("Bruno", "1234567890123456", "03/25", "123");
        
        // 7. Place Order
        checkoutScreen.placeOrder();
        
        // 8. Verify Success
        assertTrue(checkoutScreen.isOrderComplete(), "Order should be completed successfully");
    }
}
