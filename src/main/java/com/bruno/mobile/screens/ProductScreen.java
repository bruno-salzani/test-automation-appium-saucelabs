package com.bruno.mobile.screens;

import com.bruno.mobile.screens.common.BaseScreen;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import io.qameta.allure.Step;
import org.openqa.selenium.WebElement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Page Object for Product Details Screen.
 */
public class ProductScreen extends BaseScreen {

  private static final Logger log = LoggerFactory.getLogger(ProductScreen.class);

  @AndroidFindBy(accessibility = "product-price")
  @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeStaticText[`label == 'Price'`]")
  private WebElement productPrice;

  @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc='product screen title']")
  @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeStaticText[`label == 'Product Title'`]")
  private WebElement productTitle;

  @AndroidFindBy(accessibility = "cart-badge")
  @iOSXCUITFindBy(accessibility = "tab-bar-cart")
  private WebElement cartBadge;

  @AndroidFindBy(accessibility = "Add To Cart button")
  @iOSXCUITFindBy(accessibility = "Add To Cart button")
  private WebElement addToCartButton;

  public String getProductPrice() {
    log.info("Getting product price");
    return getText(productPrice);
  }

  public String getProductTitle() {
    log.info("Getting product title");
    return getText(productTitle);
  }

  @Step("Add product to cart")
  public void addToCart() {
    log.info("Adding product to cart");
    click(addToCartButton);
  }

  public void openCart() {
    log.info("Opening cart");
    click(cartBadge);
  }
}
