package objectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.SeleniumUtility;

/**
 * This is a Home webPage POM class
 * @author sakshi
 * @version 26.12.08
 */
public class HomePage {

	@FindBy(xpath = "//td[@class='tabUnSelected']/a[text()='Leads']")
	private WebElement leadMenu;
	
	@FindBy(linkText = "Contacts")
	private WebElement contactMenu;
	
	@FindBy(xpath = "//img[@src='themes/softed/images/user.PNG']")
	private WebElement accountIcon;
	
	@FindBy(linkText = "Sign Out")
	private WebElement singoutOption;
	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getLeadMenu() {
		return leadMenu;
	}

	public WebElement getContactMenu() {
		return contactMenu;
	}

	public WebElement getAccountIcon() {
		return accountIcon;
	}

	public WebElement getSingoutOption() {
		return singoutOption;
	}
	
	/**
	 * This is a business method to click on lead menu
	 */
	public void clickOnLeadMenu() {
		getLeadMenu().click();
	}
	
	/**
	 * This is a business method to click on contact menu
	 */
	public void clickOnContactsMenu() {
		getContactMenu().click();
	}
	
	/**
	 * This is business method to perform logout operation
	 * @param driver
	 */
	public void logoutOperation(WebDriver driver) {
		new SeleniumUtility().mouseHovering(driver, getAccountIcon());
		getSingoutOption().click();
	}
}
