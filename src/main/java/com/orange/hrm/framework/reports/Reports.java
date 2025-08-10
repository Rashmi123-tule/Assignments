package com.orange.hrm.framework.reports;

import org.testng.ITestResult;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;

public class Reports {

	public static ExtentHtmlReporter html; // White Paper
	public static ExtentReports extent; // Printer
	public static ExtentTest logger; // ink

	@BeforeSuite(alwaysRun = true)
	public  void setupReport() {
		html = new ExtentHtmlReporter(System.getProperty("user.dir") + "\\Reports\\AutomationTestReport.html");
		extent = new ExtentReports();
		extent.attachReporter(html);
	}

	public void startReporting(String testcaseName) {
		logger = extent.createTest(testcaseName);
	}

	public  void stopReporting() {
		extent.flush();
	}

	public void onStart(ITestResult result) {
		// TODO Auto-generated method stub
		
	}
	
}
