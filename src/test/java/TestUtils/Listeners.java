package TestUtils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import io.appium.java_client.AppiumDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import java.io.IOException;

public class Listeners extends AppiumUtilities implements ITestListener {

    ExtentReports extent = getExecutionReports(); // Initialize ExtentReports instance
    ExtentTest test; // Declare ExtentTest instance to log test results
    AppiumDriver driver; // Declare AppiumDriver instance to capture screenshots

    @Override
    public void onTestStart(ITestResult result) {
        // This method is called when a test starts and create a new test in the ExtentReports instance
        test = extent.createTest(result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        // This method is called when a test passes and log the success in the ExtentReports instance
        test.pass("Test passed: " + result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        // This method is called when a test fails and log the failure in the ExtentReports instance
        test.fail(result.getThrowable());

        // Capture screenshot and attach it to the report
        // Retrieve the AppiumDriver instance from the test class
        try {
            driver = (AppiumDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        try {
            //addScreenshotToReport(path, title); // This method captures a screenshot and attaches it to the report
            // Use the getScreenshotPath method from AppiumUtilities to get the screenshot path
            // Use result.getMethod().getMethodName() to title the screenshot file
            test.addScreenCaptureFromPath(getScreenshotPath(driver, result.getMethod().getMethodName()),
                    result.getMethod().getMethodName()); // Attach screenshot to the report
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ITestListener.super.onTestSkipped(result);
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
    }

    @Override
    public void onTestFailedWithTimeout(ITestResult result) {
        ITestListener.super.onTestFailedWithTimeout(result);
    }

    @Override
    public void onStart(ITestContext context) {
        ITestListener.super.onStart(context);
    }

    @Override
    public void onFinish(ITestContext context) {
        // This method is called when all tests are finished and flush the ExtentReports instance
        extent.flush();
    }
}
