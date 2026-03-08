package com.bruno.mobile.utils.visual;

import com.bruno.mobile.config.FrameworkConfig;
import org.aeonbits.owner.ConfigCache;

/**
 * Factory for creating VisualCheck instances based on configuration.
 */
public class VisualCheckFactory {

  /**
   * Gets the configured VisualCheck implementation.
   *
   * @return A VisualCheck instance.
   */
  public static VisualCheck getVisualCheck() {
        FrameworkConfig config = ConfigCache.getOrCreate(FrameworkConfig.class);
        
        // Strategy Pattern: Select implementation based on config
        if (config.visualEnabled()) {
             return new PercyVisualCheck();
        }
        return new NoOpVisualCheck();
    }
}
