package com.tutorialsninja.qa.testcases;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.tutorialsninja.qa.base.Base;
import com.tutorialsninja.qa.base.ConfigFileReader;
import com.tutorialsninja.qa.base.TestDataFileReader;
import com.tutorialsninja.qa.pages.HomePage;
import com.tutorialsninja.qa.pages.SearchPage;

import junit.framework.Assert;

public class SearchTest extends Base {
	public SearchTest()
	{
		super();
	}
	public WebDriver driver;
	ConfigFileReader configFileReader = new ConfigFileReader();
	TestDataFileReader testDataFileReader = new TestDataFileReader();
	SearchPage search;
	@BeforeMethod
	public void setup()
	{
		driver = initializeBrowserandOpenApplicationURL(configFileReader.getProperty("browserName"));
	}
	@AfterMethod
	public void tearDown()
	{
		driver.quit();
	}
	@Test(priority=1)
	public void verifySearchWithValidProduct() 
	{
	   HomePage home = new HomePage(driver);
	   
	   home.enterProductInToSearchBoxFeild(testDataFileReader.getProperty("validProduct"));
	   search = home.clickOnSearchButton();
	   Assert.assertTrue(search.isProductDisplayed());
	}
	@Test(priority=2)
	public void verifySearchWithInvalidProduct()
	{
		HomePage home = new HomePage(driver);
	
		home.enterProductInToSearchBoxFeild(testDataFileReader.getProperty("invalidProduct"));
		search = home.clickOnSearchButton();
		String ActualSearchPage = search.getNoProductMessage();
		Assert.assertEquals(ActualSearchPage, testDataFileReader.getProperty("noProductMessage"));
	}
	@Test(priority=3)
	public void verifySearchWithoutAnyProduct()
	{
		HomePage home = new HomePage(driver);
	
		search = home.clickOnSearchButton();
		String ActualSearchPage = search.getNoProductMessage();
		Assert.assertEquals(ActualSearchPage, testDataFileReader.getProperty("noProductMessage"));
		
	}

}
