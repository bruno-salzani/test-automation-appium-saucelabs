package com.bruno.mobile.utils.visual;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Mock implementation of VisualCheck for environments without visual testing tools.
 */
public class NoOpVisualCheck implements VisualCheck {

  private static final Logger log = LoggerFactory.getLogger(NoOpVisualCheck.class);

  @Override
  public void checkWindow(String testName, String stepName) {
    log.info("[VISUAL TESTING] Checking window for '{}' - Step: '{}' (Mock - NoOp)",
        testName, stepName);
  }

  @Override
  public void checkElement(String testName, String stepName, Object element) {
    log.info("[VISUAL TESTING] Checking element for '{}' - Step: '{}' (Mock - NoOp)",
        testName, stepName);
  }
}
