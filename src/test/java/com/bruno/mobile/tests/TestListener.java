package com.bruno.mobile.tests;

import com.bruno.mobile.utils.ScreenshotUtils;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestWatcher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TestListener implements TestWatcher {

    private static final Logger log = LoggerFactory.getLogger(TestListener.class);

    @Override
    public void testFailed(ExtensionContext context, Throwable cause) {
        log.error("Test Failed: {}", context.getDisplayName());
        byte[] screenshot = ScreenshotUtils.captureScreenshot();
        if (screenshot != null) {
            log.info("Screenshot captured.");
        }
    }
    
    @Override
    public void testSuccessful(ExtensionContext context) {
        log.info("Test Passed: {}", context.getDisplayName());
    }
}
