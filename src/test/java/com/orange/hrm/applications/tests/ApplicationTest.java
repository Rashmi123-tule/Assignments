package com.orange.hrm.applications.tests;

import org.testng.annotations.Test;

public class ApplicationTest extends BaseTest {
	@Test(priority = 1, dataProvider = "TestData")
	// This method will be used to verify the application login functionality
	public void verifyApplcationLogin(String username, String password) {
		loginPage.LaunchApplication();
		loginPage.verifyLoginPageHeader();
		loginPage.enterCredentials(username, password);
		loginPage.clickLoginButton();
		loginPage.verifySocialMediaLinks();
		loginPage.verifyCopyrightText();	
	}
	
	
}
	