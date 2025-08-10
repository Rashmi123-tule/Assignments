package com.orange.hrm.applications.tests;

import java.lang.reflect.Method;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;

import com.orange.hrm.applications.steps.LoginPageSteps;
import com.orange.hrm.framework.base.BasePage;
import com.orange.hrm.framework.utilities.ExcelUtil;

public class BaseTest extends BasePage {
	public LoginPageSteps loginPage ;
	
	@BeforeMethod(alwaysRun = true,dependsOnMethods = "setUpBrowser")
	public void initializePageClasses() {
		WebDriver driver = BasePage.getDriver();
		this.loginPage = new LoginPageSteps(driver);
	}
	
	@DataProvider(name = "TestData")
	public String [] [] getTestData(Method method) {
		String [][]  data = ExcelUtil.readExcelData("TestData.xlsx", method.getName());
		return data;
	}
	
}