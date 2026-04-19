package Utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;
import java.io.IOException;

public class TestListener implements ITestListener {
    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        ExtentReportManager.createTest(testName);
        ExtentReportManager.getTest().info(" Test started :" + testName); // ლოგირება

        System.out.println("Test Started: " + result.getName());

    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentReportManager.getTest().pass("test passed");
        System.out.println("Test Succeeded: " + result.getName());

    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentReportManager.getTest().fail("test failed");
        System.out.println("Test Failed: " + result.getName());
        WebDriver driver =DriverManager.getDriver();
        File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        try {
            FileUtils.copyFile(screenshot,new File("screenshots/" + result.getName() + ".png"));
        }catch (IOException e){
            e.printStackTrace();
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentReportManager.getTest().skip("test skipped");
        System.out.println("Test Skipped: " + result.getName());

    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {

    }

    @Override
    public void onStart(ITestContext context) {
        System.out.println("Execution started for Test: " + context.getName());
    }

    @Override
    public void onFinish(ITestContext context) {
        System.out.println("Execution finished for Test: " + context.getName());
        ExtentReportManager.flushReports();

    }
}
