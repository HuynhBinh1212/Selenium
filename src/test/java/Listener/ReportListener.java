package Listener;

import driver.DriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import reports.AllureManager;
import utils.LogUtils;

/**
 * @author binhht
 * create-date: 5/15/2025 1:44 PM
 * project-name: Selenium
 */
public class ReportListener implements ITestListener {
    WebDriver driver;

    public String getTestName(ITestResult result) {
        return result.getTestName() != null ? result.getTestName()
                : result.getMethod().getConstructorOrMethod().getName();
    }

    public String getTestDescription(ITestResult result) {
        return result.getMethod().getDescription() != null ? result.getMethod().getDescription() : getTestName(result);
    }

    @Override
    public void onStart(ITestContext iTestContext) {
        driver = DriverManager.getDriver();
        LogUtils.info("Start testing " + iTestContext.getName());
        iTestContext.setAttribute("WebDriver", driver);
    }

    @Override
    public void onFinish(ITestContext iTestContext) {
        LogUtils.info("End testing " + iTestContext.getName());

    }

    @Override
    public void onTestStart(ITestResult iTestResult) {
        LogUtils.info(getTestName(iTestResult) + " test is starting...");

    }

    @Override
    public void onTestSuccess(ITestResult iTestResult) {
        LogUtils.info(getTestName(iTestResult) + " test is passed.");
        //ExtentReports log operation for passed tests.

    }

    @Override
    public void onTestFailure(ITestResult iTestResult) {
        LogUtils.error(getTestName(iTestResult) + " test is failed.");
       // AllureManager.saveScreenshotPNG();
    }

    @Override
    public void onTestSkipped(ITestResult iTestResult) {
        LogUtils.warn(getTestName(iTestResult) + " test is skipped.");
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult iTestResult) {
        LogUtils.error("Test failed but it is in defined success ratio " + getTestName(iTestResult));
        AllureManager.saveTextLog("Test failed but it is in defined success ratio " + getTestName(iTestResult));
    }

}
