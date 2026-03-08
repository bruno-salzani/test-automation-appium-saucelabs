package com.bruno.mobile.config;

import org.aeonbits.owner.Config;

@Config.Sources({
    "classpath:config.properties",
    "system:properties",
    "system:env"
})
public interface FrameworkConfig extends Config {

    @Key("platform.name")
    @DefaultValue("Android")
    String platformName();

    @Key("device.name")
    @DefaultValue("Android Emulator")
    String deviceName();

    @Key("appium.server.url")
    @DefaultValue("http://127.0.0.1:4723/")
    String appiumServerUrl();

    @Key("run.mode")
    @DefaultValue("local")
    String runMode(); // local, saucelabs, browserstack

    @Key("sauce.username")
    String sauceUsername();

    @Key("sauce.accessKey")
    String sauceAccessKey();
    
    @Key("visual.enabled")
    @DefaultValue("false")
    boolean visualEnabled();

    @Key("sauce.region")
    @DefaultValue("us-west-1")
    String sauceRegion();
}
