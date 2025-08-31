package com.tutorialsninja.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchPage 
{
	WebDriver driver;
	public SearchPage(WebDriver driver)
	{
		this.driver = driver;
        PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//a[normalize-space()='HP LP3065']")
	private WebElement ProductDisplayed;
	
	@FindBy(xpath="//p[contains(text(),'There is no product that matches the search criter')]")
	private WebElement noProductMessage;
	
	public boolean isProductDisplayed()
	{
		boolean text = ProductDisplayed.isDisplayed();
		return text;
	}
	public String getNoProductMessage()
	{
		String text = noProductMessage.getText();
		return text;
	}
    
	
}
