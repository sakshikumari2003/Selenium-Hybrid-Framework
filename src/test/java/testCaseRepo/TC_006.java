package testCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import objectRepo.ContactPage;
import objectRepo.CreatingNewContactPage;
import objectRepo.HomePage;

public class TC_006 extends BaseClass{

	@Test(groups = {"Regression"})
	public void CON_003() throws EncryptedDocumentException, IOException {
		HomePage hp= new HomePage(driver);
		hp.clickOnContactsMenu();
		ContactPage cp=new ContactPage(driver);
		cp.clickOnCreateNewContactIcon();
		CreatingNewContactPage cncp=new CreatingNewContactPage(driver);
		String lName=eutil.getDataFromExcel("Contacts", 7, 1);
		String title=eutil.getDataFromExcel("Contacts", 7, 2);
		String email=eutil.getDataFromExcel("Contacts", 7, 3);
		String mCity=eutil.getDataFromExcel("Contacts", 7, 4);
		String mState=eutil.getDataFromExcel("Contacts", 7, 5);
		String mcountry=eutil.getDataFromExcel("Contacts", 7, 6);
		cncp.createNewContacts(lName, title, email, mCity, mState, mcountry);
	}
}
