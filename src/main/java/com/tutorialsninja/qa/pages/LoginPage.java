package com.tutorialsninja.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage 
{
	WebDriver driver;
	@FindBy(id="input-email")
	private WebElement emailAddressFeild;
	
	@FindBy(id="input-password")
	private WebElement passwordFeild;
	
	@FindBy(xpath="//input[@value='Login']")
	private WebElement loginButton;
	
	@FindBy(xpath="//div[@class='alert alert-danger alert-dismissible']")
	private WebElement warningMessage;
	
	public String getWarningMessage()
	{
		String warningText = warningMessage.getText();
		return warningText;
	}
	
	public LoginPage(WebDriver driver)
	{
		this.driver = driver;
        PageFactory.initElements(driver, this);
	}
	public void enterEmailAddress(String emailText)
	{
		emailAddressFeild.sendKeys(emailText);
	}
	public void enterPassword(String pwdText)
	{
		passwordFeild.sendKeys(pwdText);
	}
	public AccountPage clickLoginButton()
	{
		loginButton.click();
		return new AccountPage(driver);
	}

}
