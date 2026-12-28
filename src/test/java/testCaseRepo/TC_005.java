package testCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import objectRepo.ContactPage;
import objectRepo.CreatingNewContactPage;
import objectRepo.HomePage;

public class TC_005 extends BaseClass{
	@Test(groups = {"Smoke","Sanity"})
	public void CON_002() throws EncryptedDocumentException, IOException {
		HomePage hp=new HomePage(driver);
		hp.clickOnContactsMenu();
		ContactPage cp=new ContactPage(driver);
		cp.clickOnCreateNewContactIcon();
		CreatingNewContactPage cncp=new CreatingNewContactPage(driver);
		String lName=eutil.getDataFromExcel("Contacts", 4, 1);
		String dept=eutil.getDataFromExcel("Contacts", 4, 2);
		String email=eutil.getDataFromExcel("Contacts", 4, 3);
		String mobile=eutil.getDataFromExcel("Contacts", 4, 4);
		cncp.createNewContact(lName, dept, email, mobile);
	}
}
