package testCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import objectRepo.CreatingNewLeadPage;
import objectRepo.HomePage;
import objectRepo.LeadsPage;

public class TC_002 extends BaseClass{

	@Test(groups = {"Sanity","Regression"})
	public void LE_002() throws EncryptedDocumentException, IOException {
		HomePage hp=new HomePage(driver);
		hp.clickOnLeadMenu();
		LeadsPage lp=new LeadsPage(driver);
		lp.clickOnCreateNewLeadIcon();
		CreatingNewLeadPage cnlp=new CreatingNewLeadPage(driver);
		String lname=eutil.getDataFromExcel("leads", 4, 1);
		String company=eutil.getDataFromExcel("leads", 4, 2);
		String title=eutil.getDataFromExcel("leads", 4, 3);
		String leadSource=eutil.getDataFromExcel("leads", 4, 4);
		String noOfEmp=eutil.getDataFromExcel("leads", 4, 5);
		cnlp.createNewLead(lname, company, title, leadSource, noOfEmp);
	}
}
