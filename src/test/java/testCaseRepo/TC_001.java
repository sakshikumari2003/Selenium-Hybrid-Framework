package testCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import objectRepo.CreatingNewLeadPage;
import objectRepo.HomePage;
import objectRepo.LeadsPage;
@Listeners(genericUtility.ListenersImplementation.class)
public class TC_001 extends BaseClass {

	@Test(groups = {"Smoke"}, retryAnalyzer = genericUtility.RetryAnalyzerImplementation.class)
	
	public void LE_001() throws EncryptedDocumentException, IOException {
		HomePage hp=new HomePage(driver);
		hp.clickOnLeadMenu();
//		Assert.fail();
		LeadsPage lp=new LeadsPage(driver);
		lp.clickOnCreateNewLeadIcon();
		CreatingNewLeadPage cnlp=new CreatingNewLeadPage(driver);
		String fName=eutil.getDataFromExcel("leads", 1, 1);
		String lName=eutil.getDataFromExcel("leads", 1, 2);
		String company=eutil.getDataFromExcel("leads", 1, 3);
		cnlp.createNewLead(fName, lName, company);
	}
}
