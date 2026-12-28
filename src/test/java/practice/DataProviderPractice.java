package practice;

import java.io.IOException;
import java.util.HashMap;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import genericUtility.PropertiesUtility;
import genericUtility.SeleniumUtility;
import objectRepo.LoginPage;

public class DataProviderPractice {

	@Test(dataProvider = "login",dataProviderClass = genericUtility.DataProviderUtility.class)
	// for 1st way
//	public void loginCheck(String UN,String PWD) throws IOException, InterruptedException {
	
	// for 2nd way
//	public void loginCheck(HashMap<String, String>h) throws IOException, InterruptedException {
	public void loginCheck(String UN,String PWD) throws IOException, InterruptedException {
		PropertiesUtility putil=new PropertiesUtility();
		SeleniumUtility sutil=new SeleniumUtility();
		WebDriver driver=new ChromeDriver();
		sutil.maximizeWindow(driver);
		sutil.implicitWait(driver, 15);
		String URL= putil.getFromProperties("url");
		sutil.accessApplication(driver, URL);
		LoginPage lp=new LoginPage(driver);
		lp.loginToApplication(UN, PWD);
//		lp.loginToApplication(h.get("username"), h.get("password"));
		Thread.sleep(2000);
		Assert.assertTrue(driver.getTitle().contains("Home"));
		driver.quit();
	}
	
//	@DataProvider(name="login")
//	public Object[][] getData() {
//		//1st way
////		Object obj[][]= {{"admin","admin"},{"admin123","admin111"},{"abc","robin"}};
//		
//		// 2nd way
//		
//		HashMap<String, String> h1=new HashMap<String, String>();
//		h1.put("username", "admin");
//		h1.put("password", "admin");
//		
//		HashMap<String, String> h2=new HashMap<String, String>();
//		h2.put("username", "admin12");
//		h2.put("password", "admin12");
//		
//		HashMap<String, String> h3=new HashMap<String, String>();
//		h3.put("username", "abc");
//		h3.put("password", "admin");
//		
//		Object obj[][]= {{h1},{h2},{h3}};
//		return obj;
//	}
}
