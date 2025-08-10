package com.orange.hrm.framework.listeners;
import java.io.IOException;

import org.testng.ITestListener;
import org.testng.ITestResult;

import com.orange.hrm.framework.base.BasePage;
import com.orange.hrm.framework.reports.Reports;
import com.orange.hrm.framework.web.common.WebCommons;

public class TestListener extends Reports implements ITestListener {
   //this class is used to the test event and generate the report accordingly
	
	public void onStart(ITestResult result) {
		String testName = result.getMethod().getMethodName();
		startReporting(testName);
	}
	
	public void onTestSuccess(ITestResult result) {
		String testName = result.getMethod().getMethodName();
		logger.pass("Test passed: " + result.getMethod().getMethodName());
		stopReporting();
	}
	
	public void onTestFailure(ITestResult result) {
		String testName = result.getMethod().getMethodName();
		logger.fail("Test failed: " + result.getThrowable().getLocalizedMessage());
		try {
			logger.addScreenCaptureFromPath(WebCommons.takeScreenshot(BasePage.getDriver(), testName)); // Replace with actual screenshot path
		} catch (IOException e) {
			e.printStackTrace();
		}
		stopReporting();
	
	}
}
