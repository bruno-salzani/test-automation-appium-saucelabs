package com.bruno.mobile.tests;

import com.bruno.mobile.screens.CartScreen;
import com.bruno.mobile.screens.ProductScreen;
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
public class CartManipulationTest extends BaseTest {

    @Test
    @DisplayName("Should remove item from cart")
    @Description("Verifies that an item can be removed from the cart and the cart becomes empty.")
    @Severity(SeverityLevel.CRITICAL)
    public void testRemoveItemFromCart() {
        TabBar tabBar = new TabBar();
        ProductScreen productScreen = new ProductScreen();
        
        // 1. Add item to cart
        tabBar.tapCatalog().selectProduct(0);
        productScreen.addToCart();
        
        // 2. Go to Cart
        CartScreen cartScreen = productScreen.getTabBar().tapCart();
        
        // 3. Remove item
        cartScreen.removeFirstItem();
        
        // 4. Verify Empty
        assertTrue(cartScreen.isCartEmpty(), "Cart should be empty after removing the only item");
    }
}
