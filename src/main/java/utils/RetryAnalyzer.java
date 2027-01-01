package utils;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

/*
 * IRetryAnalyzer is a TestNG interface that provides
 * the mechanism to retry failed test methods.
 *
 * Whenever a test fails, TestNG calls the retry() method
 * to check whether the test should be executed again.
 */
public class RetryAnalyzer implements IRetryAnalyzer {

    // Keeps track of how many times the failed test has been retried.
    private int retryCount = 0;
    // Maximum number of additional attempts allowed after the first execution.
    private static final int MAX_RETRY_COUNT = 2;
     /* TestNG automatically invokes this method when a test fails.
     * @param result Contains execution details of the failed test,
     *               such as test method name and failure information.
     * @return true  - TestNG will execute the failed test again.
     *         false - TestNG will stop retrying the test.              */
    @Override
    public boolean retry(ITestResult result) {
        // Check whether the current retry count is below the allowed limit.
        if (retryCount < MAX_RETRY_COUNT) {
            // Increment the retry counter before scheduling another attempt.
            retryCount++;
            // Print the test name and the upcoming execution attempt.
            System.out.println(
                    "Retrying test: " + result.getName()
                            + " | Attempt: " + (retryCount + 1)
            );
            // Returning true instructs TestNG to retry this failed test.
            return true;
        }
        // Maximum retry limit reached. Do not execute the test again.
        return false;
    }
}