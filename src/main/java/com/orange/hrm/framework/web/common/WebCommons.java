package com.orange.hrm.framework.web.common;

import java.io.File;
import java.io.IOException;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.orange.hrm.framework.base.BasePage;
import com.orange.hrm.framework.constants.Constants;
import com.orange.hrm.framework.utilities.PropUtil;

public class WebCommons {
   public WebDriver driver = BasePage.getDriver();
   public Properties properties = PropUtil.readData("config.properties");
   
   
   //common method to launch the application and verfiy the title
   public void LaunchApplication() {
	   String url = properties.getProperty("APP_URL");
	   String expectedTitle = properties.getProperty("APP_TITLE");
	   driver.get(url);
	   String actualTitle = driver.getTitle();
	   if(!actualTitle.equals(expectedTitle))
	   {
		   Assert.fail("Application title does not match. Expected: " + expectedTitle + ", but got: " + actualTitle);
	   }
   }
   
	//common method to scroll to an element
	public void scrollToElement(WebElement element) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", element);
   }
	
	//common method to click on an element after scrolling to it
    public void click(WebElement element) {
    			scrollToElement(element);
    			element.click();
    }
    
    //common method to double click on an element
    public void doubleClick(WebElement element) {
    	scrollToElement(element);
    	Actions actions = new Actions(driver);
    	actions.doubleClick(element).perform();
    }
    
    //common method to right click on an element
    public void rightClick(WebElement element) {
		scrollToElement(element);
		Actions actions = new Actions(driver);
		actions.contextClick(element).perform();
	}
    
    //common method to select checkbox
    public void selectCheckbox(WebElement element, boolean status) {
		scrollToElement(element);
		if (element.isSelected()!= status) {
			element.click();
		}
	}
    
    //common method to mouse hover on an element
    public void mouseHover(WebElement element) {
		scrollToElement(element);
		Actions actions = new Actions(driver);
		actions.moveToElement(element).perform();
	}
    
    //common method to enter text in an input text field
    public void enterText(WebElement element, String text){
    	scrollToElement(element);
    	if (element.isDisplayed() && element.isEnabled()) {
			element.clear();
			element.sendKeys(text);
		} else {
			Assert.fail("Element is not interactable: " + element.toString());
		}
    } 
    
    // common method to select the dropdown options
    public void selectOption(WebElement element, String option, String selectBy) {
    	scrollToElement(element);
    	Select select = new Select(element);
    	switch (selectBy.toLowerCase()) {
			case "visibletext":
				select.selectByVisibleText(option);
				break;
			case "value":
				select.selectByValue(option);
				break;
			case "index":
				select.selectByIndex(Integer.parseInt(option));
				break;
			default:
				Assert.fail("Invalid selection method: " + selectBy);
		}
    	
    }
    
    
    //common method to get the text from an element
    public String getText(WebElement element) {
		scrollToElement(element);
		if (element.isDisplayed()) {
			return element.getText();
		} else {
			Assert.fail("Element is not displayed: " + element.toString());
			return null; // This line will not be reached, but added to satisfy return type
		}
	}
    
    //common method to get the attribute value from an element
    public String getAttribute(WebElement element, String attributeName) {
    	return element.getAttribute(attributeName);
    }
    
    //common mthod to get the current URL of the page
    public String getCurrentUrl() {
		return driver.getCurrentUrl();
	}
    
    //common method to refresh the current page
	public void refreshPage() {
		driver.navigate().refresh();
	}
	
	//common method to wait (java wait)
	public void wait(int seconds) {
		try {
			Thread.sleep(seconds * 1000);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt(); // Restore interrupted status
			Assert.fail("Thread was interrupted during wait: " + e.getMessage());
		}
	}
	
	//common method for selenium wait implicit wait
	public void setImplicitWait() {
		driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(Constants.TIMEOUT));
	}
	
	
	//common method for selenium wait explicit wait
	public void setExplicitWait(int seconds) {
		driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(seconds));
	}
	
	//common method to wait for an element to be visible
	public void waitForElement(WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(Constants.TIMEOUT));
		wait.until(ExpectedConditions.visibilityOf(element));
	}
	
	//common method to wait for alert
	
	public void waitForAlert() {
		WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(Constants.TIMEOUT));
		wait.until(ExpectedConditions.alertIsPresent());
	}
	
	//common method to accept / alert / reject an alert
	public void handleAlert(boolean accept) {
		waitForAlert();
		if (accept) {
			driver.switchTo().alert().accept();
		} else {
			driver.switchTo().alert().dismiss();
		}
	}
	//common method to take a screenshot of the current page .
	public static String takeScreenshot(WebDriver driver, String screenshotName) throws IOException {
		String screenshotPath = System.getProperty("user.dir")+"\\Screenshots\\"+screenshotName+".png";
		File screenshotFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(screenshotFile, new File(screenshotPath));
		return screenshotPath;
	}
	
	//common method to take a screenshot of a specific element .
	public static String takeScreenshot(WebElement element, String screenshotName) throws IOException {
		String screenshotPath = System.getProperty("user.dir")+"\\Screenshots\\"+screenshotName+".png";
		File screenshotFile = element.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(screenshotFile, new File(screenshotPath));
		return screenshotPath;
	}
	
	//common method to switch to a fram by name of Id
	public void switchToFrme(String frameNameOrId) {
		try {
			driver.switchTo().frame(frameNameOrId);
		} catch (Exception e) {
			Assert.fail("Failed to switch to frame: " + frameNameOrId + ". Error: " + e.getMessage());
		}
	}
	
	//common method to switch to default frame / main window
	public void switchToDefaultContent() {
		try {
			driver.switchTo().defaultContent();
		} catch (Exception e) {
			Assert.fail("Failed to switch to default frame. Error: " + e.getMessage());
		}
	}
	
	//common method to switch to window by window id
	
	public void switchToWindow(String windowId) {
		try {
			driver.switchTo().window(windowId);
		} catch (Exception e) {
			Assert.fail("Failed to switch to window: " + windowId + ". Error: " + e.getMessage());
		}
	}
	
	//common method to log messages
	public void log(String level, String message) {
	         System.out.println(level + ": " + message);
	}
	
	//common method to close the browser
	public void closeBrowser() {
		if (driver != null) {
			driver.quit();
		}
	}
    
	
}
