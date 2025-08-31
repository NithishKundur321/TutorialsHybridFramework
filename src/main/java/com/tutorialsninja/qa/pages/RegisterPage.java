package com.tutorialsninja.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage 
{
	WebDriver driver;
	public RegisterPage(WebDriver driver)
	{
		this.driver = driver;
        PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//input[@id='input-firstname']")
	private WebElement firstName;
	
	@FindBy(xpath="//input[@id='input-lastname']")
	private WebElement lastName;
	
	@FindBy(xpath="//input[@id='input-email']")
	private WebElement Email;
	
	@FindBy(xpath="//input[@id='input-telephone']")
	private WebElement telephone;
	
	@FindBy(xpath="//input[@id='input-password']")
	private WebElement password;
	
	@FindBy(xpath="//input[@id='input-confirm']")
	private WebElement confirmPassword;
	
	@FindBy(xpath="//input[@value='Continue']")
	private WebElement button;
	
	@FindBy(xpath="//input[@name='agree']")
	private WebElement privacyPolicy;
	
	@FindBy(xpath="//label[normalize-space()='Yes']")
	private WebElement newsLetter;
	
	@FindBy(xpath="//div[@class='alert alert-danger alert-dismissible']")
	private WebElement alreadyEmailAddressExist;
	
	@FindBy(xpath="//div[@class='alert alert-danger alert-dismissible']")
	private WebElement privacypolicyWarning;
	
	public String retreivealreadyEmailAddressExist()
	{
		String mailexist = alreadyEmailAddressExist.getText();
		return mailexist;
	}
	public String retreivePrivacyPolicyWarning()
	{
		String warningMSG = privacypolicyWarning.getText();
		return warningMSG;
	}
	public void enterFirstName(String firstnameText)
	{
		firstName.sendKeys(firstnameText);
	}
	public void enterLastName(String lastnameText)
	{
		lastName.sendKeys(lastnameText);
	}
	public void enterEmail(String emailText)
	{
		Email.sendKeys(emailText);
	}
	public void enterTelephone(String telephoneText)
	{
		telephone.sendKeys(telephoneText);
	}
	public void enterPassword(String passwordText)
	{
		password.sendKeys(passwordText);
	}
	public void enterconfirmPassword(String confirmPasswordText)
	{
		confirmPassword.sendKeys(confirmPasswordText);
	}
	public void clickOnYesNewsLetter()
	{
		newsLetter.click();
	}
	public void selectPrivacyPolicy()
	{
		privacyPolicy.click();	
	}
	public AccountSuccessPage clickcontinueButton()
	{
		button.click();
		return new AccountSuccessPage(driver);
	}
	
	
	
	

}
