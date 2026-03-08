package com.bruno.mobile.utils.visual;

/**
 * Interface for Visual Testing strategies.
 */
public interface VisualCheck {

  /**
   * Checks the entire window.
   *
   * @param testName Name of the test.
   * @param stepName Name of the step.
   */
  void checkWindow(String testName, String stepName);

  /**
   * Checks a specific element.
   *
   * @param testName Name of the test.
   * @param stepName Name of the step.
   * @param element  The element to check.
   */
  void checkElement(String testName, String stepName, Object element);
}
