package com.tutorialsninja.qa.testcases;

import org.testng.annotations.AfterMethod;
import java.text.SimpleDateFormat;

import java.util.Date;
import java.util.Properties;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import junit.framework.Assert;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.tutorialsninja.qa.base.Base;
import com.tutorialsninja.qa.base.ConfigFileReader;
import com.tutorialsninja.qa.base.TestDataFileReader;
import com.tutorialsninja.qa.pages.AccountPage;
import com.tutorialsninja.qa.pages.HomePage;
import com.tutorialsninja.qa.pages.LoginPage;
import com.tutorialsninja.qa.utils.Utilities;

public class LoginTest extends Base
{
	public LoginTest()
	{
		super();
	}
	public WebDriver driver;
	LoginPage loginPage;
	AccountPage accountPage;
	ConfigFileReader configFileReader = new ConfigFileReader();
	TestDataFileReader testDataFileReader = new TestDataFileReader();
	@BeforeMethod
	public void setup()
	{
		
		driver = initializeBrowserandOpenApplicationURL(configFileReader.getProperty("browserName"));
		HomePage homePage = new HomePage(driver);
		homePage.clickOnMyAccount();
		loginPage = homePage.selectLoginOption();
		
	}
	@AfterMethod
	public void tearDown()
	{
		driver.quit();
	}
	@Test(priority=1,dataProvider="supplyTestData")
	public void verifyLoginWithValidCredentials(String email,String password)
	{
	
		loginPage.enterEmailAddress(email);
		loginPage.enterPassword(password);
		loginPage.clickLoginButton();
		accountPage = new AccountPage(driver);
	    Assert.assertTrue(accountPage.geteditYourAccountInformationOption());
		
	}
	@DataProvider
	public Object[][] supplyTestData()
	{
		Object[][] data = Utilities.readExcelData("Sheet1");
		return data;
	}
	@Test(priority=2)
	public void verifyLoginWithInvalidCredentials()
	{
		
		loginPage.enterEmailAddress(Utilities.generateTimestampEmail());
		loginPage.enterPassword(testDataFileReader.getProperty("inValidPassword"));
		loginPage.clickLoginButton();	
		String actualWarningMessage = loginPage.getWarningMessage();
		String expectedWarningMessage = testDataFileReader.getProperty("expectedWarningMessage");
		Assert.assertTrue(actualWarningMessage.contains(expectedWarningMessage));
		
	}
	@Test(priority=3)
	public void verifyLoginInvalidEmailValidPassword()
	{
	
		loginPage.enterEmailAddress(Utilities.generateTimestampEmail());
		loginPage.enterPassword(configFileReader.getProperty("validPassword"));
		loginPage.clickLoginButton();
		String actualWarningMessage = loginPage.getWarningMessage();
		String expectedWarningMessage = testDataFileReader.getProperty("expectedWarningMessage");
		Assert.assertTrue(actualWarningMessage.contains(expectedWarningMessage));
	
		
	}
	@Test(priority=4)
	public void verifyLoginValidEmailInvalidPassword()
	{
		
		loginPage.enterEmailAddress(configFileReader.getProperty("validEmail"));
		loginPage.enterPassword(testDataFileReader.getProperty("inValidPassword"));
		loginPage.clickLoginButton();	
		String actualWarningMessage = loginPage.getWarningMessage();
		String expectedWarningMessage = testDataFileReader.getProperty("expectedWarningMessage");
		Assert.assertTrue(actualWarningMessage.contains(expectedWarningMessage));
	
		
	}
	@Test(priority=5)
	public void verifyLoginWithoutProvidingCredentials()
	{
	
		loginPage.clickLoginButton();	
		String actualWarningMessage = loginPage.getWarningMessage();
		String expectedWarningMessage = testDataFileReader.getProperty("expectedWarningMessage");
		Assert.assertTrue(actualWarningMessage.contains(expectedWarningMessage));
	
		
	}
	

}
