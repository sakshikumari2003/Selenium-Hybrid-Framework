package testCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import objectRepo.ContactPage;
import objectRepo.CreatingNewContactPage;
import objectRepo.HomePage;

public class TC_004 extends BaseClass {

	@Test(groups = {"Smoke"})
	public void COM_001() throws EncryptedDocumentException, IOException {
		HomePage hp=new HomePage(driver);
		hp.clickOnContactsMenu();
		ContactPage cp=new ContactPage(driver);
		cp.clickOnCreateNewContactIcon();
		CreatingNewContactPage cncp=new CreatingNewContactPage(driver);
		String fName=eutil.getDataFromExcel("Contacts", 1, 1);
		String lName=eutil.getDataFromExcel("Contacts", 1, 2);
		String title=eutil.getDataFromExcel("Contacts", 1, 3);
		cncp.createNewContact(fName, lName, title);
	}
}
