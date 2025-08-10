package com.orange.hrm.applications.elements;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.orange.hrm.framework.web.common.WebCommons;

public class LoginPageElement extends WebCommons {

	@FindBy(xpath="//h5[text()='Login']")
     public WebElement loginHeader;
	
	@FindBy(xpath="//input[@placeholder='Username']")
	 public WebElement usernameField;
	
	@FindBy(xpath="//input[@placeholder='Password']")
	 public WebElement passwordField;
	
	@FindBy(xpath="//button[@type='submit']")
	 public WebElement loginButton;
	
	@FindBy(xpath="//p[text()='Forgot your password? ']")
	 public WebElement forgotPasswordLink;
	
	@FindBy(xpath="//a[@href='https://www.linkedin.com/company/orangehrm/mycompany/']")
	 public WebElement linkedInLink;
	
	@FindBy(xpath="//a[@href='https://www.facebook.com/orangehrm']")
	 public WebElement facebookLink;
	
	@FindBy(xpath="//a[@href='https://twitter.com/orangehrm']")
	 public WebElement twitterLink;
	
	@FindBy(xpath="//a[@href='https://www.instagram.com/orangehrm/']")
	 public WebElement instagramLink;
	
	@FindBy(xpath="//a[@href='https://www.youtube.com/c/OrangeHRMInc']")
	 public WebElement youtubeLink;
	
	@FindBy(xpath="//a[@href='https://www.orangehrm.com/']")
	 public WebElement orangeHrmLink;
	
	@FindBy(xpath="//p[(text()='. All rights reserved.')]]")
	 public WebElement copyrightText;
	
	
	
	
}
