package testCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import ObjectRepo.CreatingNewOrganizationPage;
import ObjectRepo.HomePage;
import ObjectRepo.OrganizationsPage;
import genericUtility.BaseClass;

public class TC_005 extends BaseClass{
	@Test(groups= {"Regression"})
	public void ORG_002() throws EncryptedDocumentException, IOException, InterruptedException {
		HomePage hp = new HomePage(driver);
		hp.clickOnOrganizationMenu();
		OrganizationsPage op = new OrganizationsPage(driver);
		op.clickOncreateNewOrganizationIcon();
		String orgName = eUtil.getSingleCellDateFromExcel("Organizations", 4, 1);
		String website = eUtil.getSingleCellDateFromExcel("Organizations", 4, 2);
		String industry= eUtil.getSingleCellDateFromExcel("Organizations", 4, 3);
		String phoneNumber = eUtil.getSingleCellDateFromExcel("Organizations", 4, 4);
		int randNum=jUtil.generateRandomNumber(1000);
		CreatingNewOrganizationPage cnop = new CreatingNewOrganizationPage(driver);
		cnop.createNewOrganization(orgName+randNum, website, industry, phoneNumber);
		Thread.sleep(2000);
	}

}
