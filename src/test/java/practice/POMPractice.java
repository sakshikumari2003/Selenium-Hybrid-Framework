package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import genericUtility.SeleniumUtility;

public class POMPractice {

	public static void main(String[] args) {
		SeleniumUtility sU=new SeleniumUtility();
		WebDriver driver=new ChromeDriver();
		sU.accessApplication(driver, "http://localhost:8888/");
		sU.maximizeWindow(driver);
		sU.implicitWait(driver, 15);
		WebElement userNameTF=driver.findElement(By.xpath("//input[@name=\"user_name\"]"));
		userNameTF.sendKeys("admin");
		sU.refreshWebpage(driver);
		userNameTF.sendKeys("admin");
	}

}
