package com.tutorialsninja.qa.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReporter 
{
	public static ExtentReports generateExtentReport() throws IOException
	{
	  ExtentReports extentReport = new ExtentReports();
	  File extentReportFile = new File(System.getProperty("user.dir")+"\\test-output\\ExtentReports\\extentReport.html");
	  ExtentSparkReporter sparkReporter = new ExtentSparkReporter(extentReportFile);
	  sparkReporter.config().setTheme(Theme.DARK);
	  sparkReporter.config().setReportName("TutorialsNinja Test Automation Result");
	  sparkReporter.config().setDocumentTitle("TN Automation Report");
	  sparkReporter.config().setTimeStampFormat("dd/mm/yyyy hh:mm:ss");
	  
	  extentReport.attachReporter(sparkReporter);
	  Properties configProp = new Properties();
	  File configPropFile = new File(System.getProperty("user.dir")+"\\src\\main\\java\\com\\tutorialsninja\\qa\\config\\config.properties");
	  FileInputStream fis = new FileInputStream(configPropFile);
	  configProp.load(fis);
	  
	  /*extentReport.setSystemInfo("Application URL",configProp.getProperty("url"));
	  extentReport.setSystemInfo("Browser Name",configProp.getProperty("browserName"));
	  extentReport.setSystemInfo("Email",configProp.getProperty("validEmail"));
	  extentReport.setSystemInfo("Password",configProp.getProperty("validPassword"));*/
	  
	  return extentReport;
	  
	  
	  
	  
	}
}
