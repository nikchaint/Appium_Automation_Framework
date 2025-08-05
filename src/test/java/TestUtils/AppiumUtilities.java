package TestUtils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import io.appium.java_client.AppiumDriver;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;

import java.io.File;
import java.io.IOException;

public class AppiumUtilities {
    /**
     * This method generates the execution reports using ExtentReports.
     *
     * @return An instance of ExtentReports configured with the report file path and other settings.
     */
    public ExtentReports getExecutionReports() {
        String reportsFilePath = System.getProperty("user.dir")+"\\src\\TestExecutionReports\\reports.html";

        // ExtentSparkReporter is used to generate HTML reports, and it is configured with the report file path.
        ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportsFilePath);
        sparkReporter.config().setDocumentTitle("Appium Automation Report");
        sparkReporter.config().setReportName("Appium Automation Test Execution Report");

        //ExtentReports is the main class that manages the report generation.
        // It is configured with the ExtentSparkReporter instance and system information.
        ExtentReports extent = new ExtentReports();
        extent.attachReporter(sparkReporter);
        extent.setSystemInfo("Tester", "Nikhil");

        return extent;
    }

    /**
     * This method captures a screenshot and saves it to the specified path.
     *
     * @param driver   The AppiumDriver instance used to capture the screenshot.
     * @param testName The name of the test, which will be used as the screenshot file name.
     * @return The path where the screenshot is saved.
     * @throws IOException If there is an error saving the screenshot.
     */
    public String getScreenshotPath(AppiumDriver driver, String testName) throws IOException {
        File source = driver.getScreenshotAs(OutputType.FILE);
        String destination =
                System.getProperty("user.dir") + "\\src\\TestExecutionReports\\screenshots\\" + testName + ".png";

        // FileUtils inbuilt class is used to copy the screenshot file to the specified destination.
        FileUtils.copyFile(source, new File(destination));
        return destination;
    }
}
