package com.bruno.mobile.tests;

import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestExecutionExceptionHandler;

public class RetryExtension implements TestExecutionExceptionHandler {

    @Override
    public void handleTestExecutionException(ExtensionContext context, Throwable throwable) throws Throwable {
        // This is a simplified retry logic. 
        // JUnit 5 native retry support is limited compared to TestNG's IRetryAnalyzer.
        // For a full "Nota 10" implementation, we usually use the @RepeatedTest or a custom invocation interceptor.
        // However, standard industry practice for JUnit 5 is often using the maven-surefire-plugin's 'rerunFailingTestsCount' 
        // or a dedicated library like 'junit-pioneer'.
        
        // For this demonstration, we will rely on Surefire configuration in POM for retries, 
        // as implementing a custom Extension for retry in JUnit 5 is non-trivial and often buggy.
        // Instead, this extension will serve as a placeholder for advanced error analysis.
        
        throw throwable;
    }
}
