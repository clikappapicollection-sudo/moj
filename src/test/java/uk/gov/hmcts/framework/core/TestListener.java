package uk.gov.hmcts.framework.core;

import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {
    private static final Logger LOG = LoggerFactory.getLogger(TestListener.class);

    @Override
    public void onStart(ITestContext context) {
        LOG.info("Starting test suite: {}", context.getName());
    }

    @Override
    public void onTestStart(ITestResult result) {
        LOG.info("Starting test: {}", result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        LOG.info("Test passed: {}", result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        LOG.error("Test failed: {}", result.getMethod().getMethodName(), result.getThrowable());
        try {
            WebDriver driver = DriverManager.getDriver();
            String path = ScreenshotUtil.capture(driver, result.getMethod().getMethodName());
            LOG.info("Failure screenshot saved to: {}", path);
        } catch (Exception exception) {
            LOG.warn("Unable to capture failure screenshot: {}", exception.getMessage());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        LOG.warn("Test skipped: {}", result.getMethod().getMethodName());
    }

    @Override
    public void onFinish(ITestContext context) {
        LOG.info("Finished test suite: {}", context.getName());
    }
}
