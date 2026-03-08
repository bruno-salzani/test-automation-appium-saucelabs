/*
 * Copyright (c) 2024-2026 Bruno Salzani
 *
 * Architect: Bruno Salzani (Staff QA Engineer)
 */

package com.bruno.mobile.tests.extensions;

import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestExecutionExceptionHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * JUnit 5 Extension to handle and log potential flaky tests.
 * Relies on Maven Surefire for actual retry logic but tags failures for observability.
 */
public class FlakyTestExtension implements TestExecutionExceptionHandler {

  private static final Logger log = LoggerFactory.getLogger(FlakyTestExtension.class);

  @Override
  public void handleTestExecutionException(ExtensionContext context, Throwable throwable)
      throws Throwable {
    // This is a naive retry implementation for demonstration.
    // In a real Staff-level implementation, we would use a more sophisticated mechanism
    // or rely on the build tool (Maven Surefire) which is already configured.
    // However, this extension can be used to LOG and TAG flaky tests for observability dashboards.

    String testName = context.getDisplayName();
    log.warn("Test '{}' failed. Potential Flakiness detected. Error: {}", testName,
        throwable.getMessage());

    // We re-throw to let Surefire handle the retry logic properly,
    // but we log a specific marker that CI tools can parse to identify "Flaky" vs "Persistent".
    log.error("[FLAKY_CANDIDATE] Test: {}", testName);

    throw throwable;
  }
}
