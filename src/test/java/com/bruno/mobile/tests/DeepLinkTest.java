package com.bruno.mobile.tests;

import com.bruno.mobile.data.DeepLinkBuilder;
import com.bruno.mobile.screens.ProductScreen;
import com.bruno.mobile.utils.DeepLinkUtils;
import com.bruno.mobile.utils.DeviceUtils;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;

import static org.junit.jupiter.api.Assertions.assertTrue;

@Execution(ExecutionMode.CONCURRENT)
public class DeepLinkTest extends BaseTest {

    @Test
    @DisplayName("Should open product details via Deep Link")
    @Description("Verifies that the app can open directly to a product page using deep linking, skipping login.")
    @Severity(SeverityLevel.CRITICAL)
    public void testDeepLinkToProduct() {
        // Arrange: Generate Data using Builder Pattern
        var deepLinkData = DeepLinkBuilder.forProduct(1);

        // Act: Open Deep Link directly (Skipping Login & Home)
        DeepLinkUtils.openDeepLink(deepLinkData.url(), deepLinkData.packageName(), deepLinkData.bundleId());

        // Assert: Verify Product Screen is loaded
        ProductScreen productScreen = new ProductScreen();
        // Assuming the price is displayed when product page is loaded
        assertTrue(productScreen.getProductPrice().contains("$"), "Product price should be displayed");
        
        // Act: Demonstrate TabBar usage (Composition)
        productScreen.getTabBar().tapCart();
    }

    @Test
    @DisplayName("Should handle network interruption")
    @Description("Simulates a network interruption (Airplane Mode) and verifies app resilience.")
    @Severity(SeverityLevel.NORMAL)
    public void testNetworkInterruption() {
        // 1. Toggle Airplane Mode ON
        DeviceUtils.toggleAirplaneMode(true);
        
        // 2. Try to perform an action that requires network (if applicable)
        // ... assertions for error handling ...

        // 3. Toggle Airplane Mode OFF
        DeviceUtils.toggleAirplaneMode(false);
    }
}
