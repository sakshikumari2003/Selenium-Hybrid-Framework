package testCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import objectRepo.CreatingNewLeadPage;
import objectRepo.HomePage;
import objectRepo.LeadsPage;

public class TC_003 extends BaseClass{

	@Test(groups = {"Sanity"})
	public void LE_003() throws EncryptedDocumentException, IOException {
		HomePage hp=new HomePage(driver);
		hp.clickOnLeadMenu();
		LeadsPage lp=new LeadsPage(driver);
		lp.clickOnCreateNewLeadIcon();
		CreatingNewLeadPage cnlp=new CreatingNewLeadPage(driver);
		String lName=eutil.getDataFromExcel("leads", 7, 1);
		String company=eutil.getDataFromExcel("leads", 7, 2);
		String mobile=eutil.getDataFromExcel("leads", 7, 3);
		String email=eutil.getDataFromExcel("leads", 7, 4);
		String city=eutil.getDataFromExcel("leads", 7, 5);
		String state=eutil.getDataFromExcel("leads", 7, 6);
		String country=eutil.getDataFromExcel("leads", 7, 7);
		cnlp.createNewLead(lName, company, mobile, email, city, state, country);
	}
}
