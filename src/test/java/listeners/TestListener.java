
package listeners;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

    private static final Logger logger =
            LoggerFactory.getLogger(TestListener.class);

    @Override
    public void onStart(ITestContext context) {

        logger.info(
                "[CONTEXT START] {}",
                context.getName()
        );
    }

    @Override
    public void onTestStart(ITestResult result) {

        logger.info(
                "[TEST START] {}",
                result.getName()
        );
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        long duration =
                result.getEndMillis()
                        - result.getStartMillis();

        logger.info(
                "[TEST PASSED] {} | Duration: {} ms",
                result.getName(),
                duration
        );
    }

    @Override
    public void onTestFailure(ITestResult result) {

        logger.error(
                "[TEST FAILED] " + result.getName(),
                result.getThrowable()
        );
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        logger.warn(
                "[TEST SKIPPED] {}",
                result.getName()
        );
    }

    @Override
    public void onFinish(ITestContext context) {

        logger.info(
                "[CONTEXT FINISHED] {}",
                context.getName()
        );

        logger.info(
                "Passed: {} | Failed: {} | Skipped: {}",
                context.getPassedTests().size(),
                context.getFailedTests().size(),
                context.getSkippedTests().size()
        );
    }
}
