package com.bruno.mobile.data;

public class DeepLinkBuilder {

    private static final String ANDROID_PACKAGE = "com.saucelabs.mydemoapp.android";
    private static final String IOS_BUNDLE_ID = "com.saucelabs.mydemoapp.ios";
    private static final String BASE_SCHEME = "saucedemo";

    public static DeepLinkData forProduct(int productId) {
        return new DeepLinkData(
            String.format("%s://product/%d", BASE_SCHEME, productId),
            ANDROID_PACKAGE,
            IOS_BUNDLE_ID
        );
    }

    public static DeepLinkData forCart() {
        return new DeepLinkData(
            String.format("%s://cart", BASE_SCHEME),
            ANDROID_PACKAGE,
            IOS_BUNDLE_ID
        );
    }
    
    // Record pattern for immutable data (Java 16+)
    public record DeepLinkData(String url, String packageName, String bundleId) {}
}
