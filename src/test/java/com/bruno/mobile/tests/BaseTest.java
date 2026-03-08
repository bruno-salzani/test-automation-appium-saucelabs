/*
 * Copyright (c) 2024-2026 Bruno Salzani
 *
 * Architect: Bruno Salzani (Staff QA Engineer)
 */

package com.bruno.mobile.tests;

import com.bruno.mobile.drivers.DriverManager;
import com.bruno.mobile.drivers.MobileDriverFactory;
import com.bruno.mobile.tests.extensions.FlakyTestExtension;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.TestInfo;
import org.junit.jupiter.api.extension.ExtendWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@ExtendWith({TestListener.class, FlakyTestExtension.class})
public class BaseTest {

    private static final Logger log = LoggerFactory.getLogger(BaseTest.class);

    @BeforeEach
    public void setUp(TestInfo testInfo) {
        log.info("Starting test: {}", testInfo.getDisplayName());
        String platform = System.getProperty("platform"); // Allow override via CLI
        String deviceName = System.getProperty("deviceName");
        String udid = System.getProperty("udid");
        String port = System.getProperty("port");

        MobileDriverFactory.initializeDriver(platform, deviceName, udid, port);
    }

    @AfterEach
    public void tearDown(TestInfo testInfo) {
        log.info("Finishing test: {}", testInfo.getDisplayName());
        DriverManager.quitDriver();
    }
}
