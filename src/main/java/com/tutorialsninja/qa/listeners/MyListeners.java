package com.tutorialsninja.qa.listeners;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.openqa.selenium.io.FileHandler;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.tutorialsninja.qa.utils.ExtentReporter;

public class MyListeners implements ITestListener 
{
	ExtentReports extentReport;
	ExtentTest extentTest;
	public WebDriver driver;
	String testName;
	String reportPath;
	@Override
	public void onStart(ITestContext context) 
	{
		reportPath = System.getProperty("user.dir")+"\\test-output\\ExtentReports\\extentReport.html";
		try {
			extentReport = ExtentReporter.generateExtentReport();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	     
	}
    @Override
	public void onTestStart(ITestResult result) {
		testName = result.getName();
		extentTest = extentReport.createTest(testName);
		extentTest.log(Status.INFO,testName+ "start executing");
		System.out.println(testName+"start executing");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		testName = result.getName();
		extentTest.log(Status.PASS,testName+"got successfully executed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		extentTest.log(Status.FAIL, "Test Failed: " + result.getMethod().getMethodName());
		extentTest.log(Status.FAIL, result.getThrowable());

	        // Get driver instance from test class
	        Object currentClass = result.getInstance();
	        try {
	            driver = (WebDriver) result.getTestClass().getRealClass().getField("driver").get(currentClass);

	            // Capture screenshot
	            String screenshotPath = captureScreenshot(driver, result.getMethod().getMethodName());
	            extentTest.addScreenCaptureFromPath(screenshotPath);

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	}

	@Override
	public void onTestSkipped(ITestResult result) 
	{
		extentTest.log(Status.SKIP, "Test Skipped: " + result.getMethod().getMethodName());
		
	}
    @Override
	public void onFinish(ITestContext context) 
    {
    	extentReport.flush();
    	try {
            File reportFile = new File(reportPath);
            if (reportFile.exists()) {
                Desktop.getDesktop().browse(reportFile.toURI());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
		
	}
    public String captureScreenshot(WebDriver driver, String methodName) throws IOException {
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String screenshotPath = System.getProperty("user.dir") + "\\Screenshots\\"+timestamp+".png";

        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        FileHandler.copy(src, new File(screenshotPath));

        return screenshotPath;
    }
	

}
