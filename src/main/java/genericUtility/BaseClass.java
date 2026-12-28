package genericUtility;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import objectRepo.HomePage;
import objectRepo.LoginPage;

public class BaseClass {

	public WebDriver driver;
	public static WebDriver sdriver; //used for listener
	public SeleniumUtility sutil = new SeleniumUtility();
	public PropertiesUtility putil = new PropertiesUtility();
	public ExcelUtility eutil = new ExcelUtility();
//	public 
	
	@BeforeSuite(alwaysRun = true)
	public void bsConfig() {
		System.out.println("create DBconnection ");
	}
	
	@Parameters("browser")
	@BeforeClass(alwaysRun = true)
	public void bcConfig(@Optional("chrome") String BROWSER) throws IOException {
		if(BROWSER.equals("chrome"))
			driver=new ChromeDriver();
		else if(BROWSER.equals("edge"))
			driver=new EdgeDriver();
		else if(BROWSER.equals("firefox"))
			driver=new FirefoxDriver();
		else if(BROWSER.equals("Safari"))
			driver=new SafariDriver();
		else
			driver=new ChromeDriver();
		
		
		sdriver=driver;   //used for listener
		
		
		sutil.maximizeWindow(driver);
		sutil.implicitWait(driver, 15);
//		String URL=putil.getFromProperties("url");
		String URL=putil.getFromProperties("webUrl");
		sutil.accessApplication(driver, URL);
		System.out.println("Browser launch");
	}
	@BeforeMethod(alwaysRun = true)
	public void bmConfig() throws IOException {
		String UN=putil.getFromProperties("username");
		String PWD=putil.getFromProperties("password");
		LoginPage lp=new LoginPage(driver);
		lp.loginToApplication(UN, PWD);
		System.out.println("login done");
	}
	@AfterMethod(alwaysRun = true)
	public void amConfig() {
		HomePage hp=new HomePage(driver);
		hp.logoutOperation(driver);
		System.out.println("logout done");
	}
	
	@AfterClass(alwaysRun = true)
	public void acConfig() {
		sutil.closeBrowser(driver);
		System.out.println("browser closed");
	}
	
	@AfterSuite(alwaysRun = true)
	public void asConfig() {
		System.out.println("DB connection closed");
	}
}
