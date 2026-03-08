package com.bruno.mobile.utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import org.openqa.selenium.remote.DesiredCapabilities;

/**
 * Manager for Appium Capabilities.
 */
public class CapabilitiesManager {

  /**
   * Reads capabilities from JSON file.
   *
   * @param platform   The platform name (Android/iOS).
   * @param deviceName The device name override.
   * @return DesiredCapabilities object.
   * @throws IOException If file not found or parsing error.
   */
  public DesiredCapabilities getCaps(String platform, String deviceName) throws IOException {
    ObjectMapper mapper = new ObjectMapper();
    File capsFile = new File("src/test/resources/capabilities/" + platform.toLowerCase() + ".json");

    if (!capsFile.exists()) {
      throw new RuntimeException("Capabilities file not found: " + capsFile.getAbsolutePath());
    }

    Map<String, Object> capsMap = mapper.readValue(capsFile,
        new TypeReference<Map<String, Object>>() {
        });
    DesiredCapabilities caps = new DesiredCapabilities();
    capsMap.forEach(caps::setCapability);

    // Override device name if provided
    if (deviceName != null && !deviceName.isEmpty()) {
      caps.setCapability("appium:deviceName", deviceName);
    }

    return caps;
  }
}
