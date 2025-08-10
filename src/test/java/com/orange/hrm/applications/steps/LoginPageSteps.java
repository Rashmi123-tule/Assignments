package com.orange.hrm.applications.steps;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import com.orange.hrm.applications.elements.LoginPageElement;

public class LoginPageSteps extends LoginPageElement{
	
	//Initialize all element by page factory when the class is instantiated
	public LoginPageSteps(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
    // Method to verify the login page header
	public void verifyLoginPageHeader() {
		waitForElement(loginHeader);
		log("INFO","login header is displayed");
	}

	//Method to enter credentials in the login form
	public void enterCredentials(String username, String password) {
		waitForElement(usernameField);
		enterText(usernameField, "username");
		log("INFO","Username entered: " + username);
		
		waitForElement(passwordField);
		enterText(passwordField, "password");
		log("INFO","Password entered: " + password);
		
	}
	//Method to click the login button
	public void clickLoginButton() {
		waitForElement(loginButton);
		click(loginButton);
		log("INFO","Login button clicked");
	}
	
	//Method to verify the social media links
	public void verifySocialMediaLinks() {
		waitForElement(linkedInLink);
		log("INFO","LinkedIn link is displayed");
		
		waitForElement(facebookLink);
		log("INFO","Facebook link is displayed");
		
		waitForElement(twitterLink);
		log("INFO","Twitter link is displayed");
		
		waitForElement(instagramLink);
		log("INFO","Instagram link is displayed");
		
		waitForElement(youtubeLink);
		log("INFO","YouTube link is displayed");
		
	}
	
	//Method to verify the copyright text
	public void verifyCopyrightText() {
		waitForElement(copyrightText);
		String copyright = getText(copyrightText);
		log("INFO","Copyright text is displayed: " + copyright);
		if (!copyright.contains("All rights reserved.")) {
			log("ERROR","Copyright text is not as expected");
		}
	}
	
}
