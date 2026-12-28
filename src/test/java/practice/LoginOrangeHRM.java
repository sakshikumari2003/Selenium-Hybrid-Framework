package practice;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import genericUtility.PropertiesUtility;

public class LoginOrangeHRM {

	public static void main(String[] args) throws IOException {
		PropertiesUtility putil=new PropertiesUtility();
		String url= putil.getFromProperties("url");
		String uN=putil.getFromProperties("username");
		String paw=putil.getFromProperties("password");
		WebDriver driver=new ChromeDriver(); 
		
//		waiting for 15 seconds each findElement 
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().window().maximize();
		driver.get(url);
		driver.findElement(By.name("username")).sendKeys(uN);
		driver.findElement(By.name("password")).sendKeys(paw);
		driver.findElement(By.xpath("//button")).click();
	}

}
