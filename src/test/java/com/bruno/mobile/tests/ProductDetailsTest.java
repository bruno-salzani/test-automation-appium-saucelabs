package com.bruno.mobile.tests;

import com.bruno.mobile.screens.CatalogScreen;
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
public class ProductDetailsTest extends BaseTest {

  @Test
  @DisplayName("Should display correct product details")
  @Description("Verifies that the product details page shows the correct title and price for the selected item.")
  @Severity(SeverityLevel.NORMAL)
  public void testProductDetails() {
    TabBar tabBar = new TabBar();
    CatalogScreen catalogScreen = tabBar.tapCatalog();

    // 1. Select the first product (usually 'Sauce Labs Backpack')
    catalogScreen.selectProduct(0);
    
    ProductScreen productScreen = new ProductScreen();

    // 2. Verify Title
    // Note: Locators might need adjustment based on real app values, 
    // assuming "Sauce Labs Backpack" is the first item.
    String title = productScreen.getProductTitle();
    assertTrue(title.contains("Backpack"), "Product title should contain 'Backpack'");

    // 3. Verify Price
    String price = productScreen.getProductPrice();
    assertTrue(price.contains("$"), "Product price should contain currency symbol");
  }
}
