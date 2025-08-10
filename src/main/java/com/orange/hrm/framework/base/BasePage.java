package com.orange.hrm.framework.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import com.orange.hrm.framework.reports.Reports;

public class BasePage extends Reports {

	private static WebDriver driver;
	//common methode to get the driver instance and to launched browser
	@BeforeMethod(alwaysRun = true)
	@Parameters({"Browser"})
   // code to setup chrome browser
	public void setUpBrowser(String browserName) {
		// Code to set up the browser
		if (browserName.equalsIgnoreCase("chrome")) {
			// Set up Chrome browser
			driver = new ChromeDriver();
			System.out.println("Setting up Chrome browser");
		} else if (browserName.equalsIgnoreCase("firefox")) {
			// Set up Firefox browser
			driver = new FirefoxDriver();
		} else {
			Assert.fail("Browser not supported");
		}
	}

 
   //common method to close the browser window
	@AfterMethod(alwaysRun = true)
	public void closeBrowser() {
		if(driver!=null) {
			driver.quit();
		}
	}
	
	public static WebDriver getDriver(){
		return driver;
	}
	
	public static void setDriver(WebDriver driver) {
		BasePage.driver = driver;
	}
	
}
