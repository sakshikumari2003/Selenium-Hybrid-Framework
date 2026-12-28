package genericUtility;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import com.google.common.io.Files;

/**
 * This is a utility class which has functionality from Selenium library
 * @author sakshi
 * @version 26.12.05
 */
public class SeleniumUtility {

/**
 * This is a generic method to access a web application
 * @param driver
 * @param URL
 */
	public void accessApplication(WebDriver driver,String URL) {
		driver.get(URL);
	}
	
	/**
	 * This is a generic method to maximize the window
	 * @param driver
	 */
	public void maximizeWindow(WebDriver driver) {
		driver.manage().window().maximize();
	}
	
	/**
	 * This is generic method to provide implicit wait
	 * @param driver
	 * @param maxTime
	 */
	public void implicitWait(WebDriver driver,int maxTime) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(maxTime));
	}
	
	/**
	 * this is a genric method to refresh the webpage
	 * @param driver
	 */
	public void refreshWebpage(WebDriver driver) {
		driver.navigate().refresh();
	}
	
	/**
	 * This is a genric method to close the browser
	 * @param driver
	 */
	public void closeBrowser(WebDriver driver) {
		driver.quit();
	}
	/////*** Handling DropDown***//////
	
	/**
	 * This is a genric method to select an option in dropdown using index
	 * @param dropdownEle
	 * @param index
	 */
	public void selectOptionByIndex(WebElement dropdownEle,int index) {
		new Select(dropdownEle).selectByIndex(index);
	}
	
	/**
	 *  This is a genric method to select an option in dropdown using value attribute
	 * @param dropdownEle
	 * @param value
	 */
	public void selectOptionByValue(WebElement dropdownEle,String value) {
		new Select(dropdownEle).selectByValue(value);
	}
	
	/**
	 * This is a genric method to select an option in dropdown using visible text
	 * @param dropdownEle
	 * @param text
	 */
	public void selectOptionByVisibleText(WebElement dropdownEle,String text) {
		new Select(dropdownEle).selectByVisibleText(text);
	}
	
	/////****** Handling mouse action*****//////
	
	/**
	 * This is generic method to perform mouse hovering action 
	 * @param driver
	 * @param element
	 */
	public void mouseHovering(WebDriver driver,WebElement element) {
		new Actions(driver).moveToElement(element).perform();
	}
	
	/**
	 * This is a generic method to perform right click action 
	 * @param driver
	 * @param element
	 */
	public void rightClick(WebDriver driver,WebElement element) {
		new Actions(driver).contextClick(element).perform();
	}
	
	/**
	 * This is a generic method to perform double click action
	 * @param driver
	 * @param element
	 */
	public void doubleClick(WebDriver driver,WebElement element) {
		new Actions(driver).doubleClick(element).perform();
	}
	
	////*****Handling frame*/////
	
	/**
	 * This is a generic method to switch to frame using its index
	 * @param driver
	 * @param frameIndex
	 */
	public void switchToFrameUsingIndex(WebDriver driver,int frameIndex) {
		driver.switchTo().frame(frameIndex);
	}
	
	/**
	 * This is a generic method to swich to a frame using name or id attribute
	 * @param driver
	 * @param nameOrId
	 */
	public void switchToFrameUsingnameOrId(WebDriver driver,String nameOrId) {
		driver.switchTo().frame(nameOrId);
		
	}
	
	/**
	 * This is a generic method to swich to a frame using frame Element
	 * @param driver
	 * @param frameElement
	 */
	public void switchToFrameUsingElement(WebDriver driver,WebElement frameElement) {
		driver.switchTo().frame(frameElement);
	}
	//***Handling alert*///////
	
	/**
	 * This is a generic method to accept the alert popup
	 * @param driver
	 */
	public void acceptAlert(WebDriver driver) {
		driver.switchTo().alert().accept();
	}
	
	/**
	 * This is generic method to cancel the alert popup
	 * @param driver
	 */
	public void cancelAlert(WebDriver driver) {
		driver.switchTo().alert().dismiss();
	}
	
	//////**** Screenshot of webPage****/////
	
	/**
	 * This is generic method to capture webpage ss
	 * @param driver
	 * @param fileName
	 * @return
	 * @throws IOException
	 */
	public String takeWebpageScreenshot(WebDriver driver,String fileName) throws IOException {
		TakesScreenshot ts=(TakesScreenshot)driver;
		File src=ts.getScreenshotAs(OutputType.FILE);
		File dest=new File(".\\Screenshot\\"+fileName+".png");
		Files.copy(src, dest);
		return dest.getAbsolutePath();    //used for listener
	}
}
