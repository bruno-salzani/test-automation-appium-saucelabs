/*
 * Copyright (c) 2024-2026 Bruno Salzani
 *
 * Architect: Bruno Salzani (Staff QA Engineer)
 */

package com.bruno.mobile.utils.visual;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Implementation of VisualCheck using Percy (Mocked for Demo).
 */
public class PercyVisualCheck implements VisualCheck {

  private static final Logger log = LoggerFactory.getLogger(PercyVisualCheck.class);

  @Override
  public void checkWindow(String testName, String stepName) {
    log.info("[VISUAL - PERCY] Snapshotting window: '{}' - Step: '{}'", testName, stepName);
    // Percy logic would go here:
    // percy.snapshot(testName + " - " + stepName);
  }

  @Override
  public void checkElement(String testName, String stepName, Object element) {
    log.info("[VISUAL - PERCY] Snapshotting element: '{}' - Step: '{}'", testName, stepName);
    // Percy logic for element:
    // percy.snapshot(testName + " - " + stepName, element);
  }
}
