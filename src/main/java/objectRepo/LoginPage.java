package objectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * This is a login webpage POM class
 * @author sakshi
 * @version 26.12.08
 */
public class LoginPage {

//	Declaration of WebElement
	@FindBy(name = "user_name")
	private WebElement usernameTextfield;
	
	@FindBy(xpath = "//input[@type='password']")
	private WebElement passwordTextfield;
	
	@FindBy(id = "submitButton")
	private WebElement loginButton;
	
//	Initializing the webElement
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
//	getter Method
	public WebElement getUsernameTextfield() {
		return usernameTextfield;
	}
	
	public WebElement getPasswordTextfield() {
		return passwordTextfield;
	}
	
	public WebElement getLoginButton() {
		return loginButton;
	}
	
//	Utilization of webElement
	/**
	 * This is a business method to login the application
	 * @param UN
	 * @param PWD
	 */
	public void loginToApplication(String UN,String PWD) {
		getUsernameTextfield().sendKeys(UN);
		getPasswordTextfield().sendKeys(PWD);
		getLoginButton().click();
	}
}
