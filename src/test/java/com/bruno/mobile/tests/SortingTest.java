package com.bruno.mobile.tests;

import com.bruno.mobile.screens.CatalogScreen;
import com.bruno.mobile.screens.components.TabBar;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;

@Execution(ExecutionMode.CONCURRENT)
public class SortingTest extends BaseTest {

    @Test
    @DisplayName("Should sort products by Name Ascending")
    @Description("Verifies that the catalog can be sorted alphabetically.")
    @Severity(SeverityLevel.NORMAL)
    public void testSortByNameAsc() {
        TabBar tabBar = new TabBar();
        CatalogScreen catalogScreen = tabBar.tapCatalog();

        catalogScreen.sortByNameAsc();
        
        List<String> names = catalogScreen.getProductNames();
        List<String> sortedNames = names.stream().sorted().collect(Collectors.toList());
        
        assertEquals(sortedNames, names, "Products should be sorted by name ascending");
    }

    @Test
    @DisplayName("Should sort products by Price Descending")
    @Description("Verifies that the catalog can be sorted by price (high to low).")
    @Severity(SeverityLevel.NORMAL)
    public void testSortByPriceDesc() {
        TabBar tabBar = new TabBar();
        CatalogScreen catalogScreen = tabBar.tapCatalog();

        catalogScreen.sortByPriceDesc();
        
        List<Double> prices = catalogScreen.getProductPrices();
        List<Double> sortedPrices = prices.stream()
            .sorted(Comparator.reverseOrder())
            .collect(Collectors.toList());
            
        assertEquals(sortedPrices, prices, "Products should be sorted by price descending");
    }
}
