package practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import genericUtility.SeleniumUtility;

public class Flipkart {

	@Test
	public void flipkart() {
		SeleniumUtility sutil=new SeleniumUtility();
		WebDriver driver=new ChromeDriver();
		sutil.maximizeWindow(driver);
		sutil.implicitWait(driver, 15);
		driver.get("https://www.flipkart.com/");
		
	}
}
