/*
 * Copyright (c) 2024-2026 Bruno Salzani
 *
 * Architect: Bruno Salzani (Staff QA Engineer)
 */

package com.bruno.mobile.config;

import org.aeonbits.owner.ConfigCache;

/**
 * Singleton Configuration Manager.
 */
public final class ConfigManager {

    private static FrameworkConfig config;

    private ConfigManager() {
        // Prevent instantiation
    }

    /**
     * Gets the singleton instance of FrameworkConfig.
     * @return FrameworkConfig instance
     */
    public static synchronized FrameworkConfig getConfig() {
        if (config == null) {
            config = ConfigCache.getOrCreate(FrameworkConfig.class);
        }
        return config;
    }
}
