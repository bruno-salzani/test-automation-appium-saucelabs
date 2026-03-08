package com.bruno.mobile.screens;

import com.bruno.mobile.screens.common.BaseScreen;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import io.qameta.allure.Step;
import org.openqa.selenium.WebElement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.stream.Collectors;

public class CatalogScreen extends BaseScreen {

    private static final Logger log = LoggerFactory.getLogger(CatalogScreen.class);

    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc='store item text']")
    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeStaticText[`name == 'store item text'`]")
    private List<WebElement> products;
    
    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc='store item price']")
    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeStaticText[`name == 'store item price'`]")
    private List<WebElement> productPrices;

    @AndroidFindBy(accessibility = "sort button")
    @iOSXCUITFindBy(accessibility = "sort button")
    private WebElement sortButton;
    
    @AndroidFindBy(accessibility = "nameAsc")
    @iOSXCUITFindBy(accessibility = "nameAsc")
    private WebElement sortNameAsc;
    
    @AndroidFindBy(accessibility = "nameDesc")
    @iOSXCUITFindBy(accessibility = "nameDesc")
    private WebElement sortNameDesc;
    
    @AndroidFindBy(accessibility = "priceAsc")
    @iOSXCUITFindBy(accessibility = "priceAsc")
    private WebElement sortPriceAsc;
    
    @AndroidFindBy(accessibility = "priceDesc")
    @iOSXCUITFindBy(accessibility = "priceDesc")
    private WebElement sortPriceDesc;

    @Step("Select product by index: {0}")
    public void selectProduct(int index) {
        log.info("Selecting product at index: {}", index);
        if (!products.isEmpty()) {
            click(products.get(index));
        } else {
            throw new RuntimeException("No products found in catalog");
        }
    }

    @Step("Sort by Name Ascending")
    public void sortByNameAsc() {
        click(sortButton);
        click(sortNameAsc);
    }
    
    @Step("Sort by Price Descending")
    public void sortByPriceDesc() {
        click(sortButton);
        click(sortPriceDesc);
    }
    
    public List<String> getProductNames() {
        return products.stream().map(this::getText).collect(Collectors.toList());
    }
    
    public List<Double> getProductPrices() {
        return productPrices.stream()
            .map(e -> getText(e).replace("$", "").trim())
            .map(Double::parseDouble)
            .collect(Collectors.toList());
    }

    @Step("Sort by Name Descending")
    public void sortByNameDesc() {
        click(sortButton);
        click(sortNameDesc);
    }

    @Step("Sort by Price Ascending")
    public void sortByPriceAsc() {
        click(sortButton);
        click(sortPriceAsc);
    }
}
