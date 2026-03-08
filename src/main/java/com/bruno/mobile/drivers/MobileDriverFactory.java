/*
 * Copyright (c) 2024-2026 Bruno Salzani
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all
 * copies or substantial portions of the Software.
 *
 * Architect: Bruno Salzani (Staff QA Engineer)
 */

package com.bruno.mobile.drivers;

import com.bruno.mobile.config.ConfigManager;
import com.bruno.mobile.config.FrameworkConfig;
import com.bruno.mobile.utils.CapabilitiesManager;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.net.MalformedURLException;
import java.net.URL;

public class MobileDriverFactory {

    private static final Logger log = LoggerFactory.getLogger(MobileDriverFactory.class);

    public static void initializeDriver(String platform, String deviceName, String udid, String port) {
        AppiumDriver driver;
        CapabilitiesManager capsManager = new CapabilitiesManager();
        FrameworkConfig config = ConfigManager.getConfig();
        
        // Use params if provided, otherwise fallback to config
        String finalPlatform = (platform != null) ? platform : config.platformName();
        String finalDeviceName = (deviceName != null) ? deviceName : config.deviceName();

        log.info("Initializing driver for Platform: {}, Device: {}", finalPlatform, finalDeviceName);
        
        try {
            DesiredCapabilities caps = capsManager.getCaps(finalPlatform, finalDeviceName);
            if (udid != null) {
                caps.setCapability("appium:udid", udid);
            }
            
            URL url = buildUrl(config, port);
            log.info("Connecting to Appium Server at: {}", url);

            switch (finalPlatform.toUpperCase()) {
                case "ANDROID":
                    driver = new AndroidDriver(url, caps);
                    break;
                case "IOS":
                    driver = new IOSDriver(url, caps);
                    break;
                default:
                    throw new IllegalArgumentException("Invalid platform: " + finalPlatform);
            }
            
            DriverManager.setDriver(driver);
            log.info("Driver initialized successfully.");
            
        } catch (Exception e) {
            log.error("Failed to initialize driver", e);
            throw new RuntimeException("Failed to initialize driver", e);
        }
    }
    
    private static URL buildUrl(FrameworkConfig config, String port) throws MalformedURLException {
        String runMode = config.runMode();
        if ("saucelabs".equalsIgnoreCase(runMode)) {
            String sauceUrl = "https://" + config.sauceUsername() + ":" + config.sauceAccessKey() + 
                              "@ondemand." + config.sauceRegion() + ".saucelabs.com:443/wd/hub";
            return java.net.URI.create(sauceUrl).toURL();
        } else {
            // Local
            return java.net.URI.create("http://127.0.0.1:" + (port != null ? port : "4723") + "/").toURL();
        }
    }
}
