package objectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * This is a Home webPage POM class
 * @author sakshi
 * @version 26.12.08
 */
public class LeadsPage {
	@FindBy(xpath = "//img[@alt='Create Lead...']")
	private WebElement createNewLeadIcon;
	public LeadsPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	public WebElement getCreateNewLeadIcon() {
		return createNewLeadIcon;
	}
	
	public void clickOnCreateNewLeadIcon() {
		getCreateNewLeadIcon().click();
	}
}
