package testCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import ObjectRepo.CreatingNewOrganizationPage;
import ObjectRepo.HomePage;
import ObjectRepo.OrganizationsPage;
import genericUtility.BaseClass;

public class TC_006 extends BaseClass{
	@Test(groups= {"Smoke"})
	public void ORG_003() throws EncryptedDocumentException, IOException, InterruptedException {
		HomePage hp = new HomePage(driver);
		hp.clickOnOrganizationMenu();
		OrganizationsPage op= new OrganizationsPage(driver);
		op.clickOncreateNewOrganizationIcon();
		String orgName = eUtil.getSingleCellDateFromExcel("Organizations", 7, 1);
		String website = eUtil.getSingleCellDateFromExcel("Organizations", 7, 2);
		String phoneNumber = eUtil.getSingleCellDateFromExcel("Organizations", 7, 3);
		String email = eUtil.getSingleCellDateFromExcel("Organizations", 7, 4);
		String shippingCity = eUtil.getSingleCellDateFromExcel("Organizations", 7, 5);
		String shippingState = eUtil.getSingleCellDateFromExcel("Organizations", 7, 6);
		String shippingCountry = eUtil.getSingleCellDateFromExcel("Organizations", 7, 7);
		int randNum=jUtil.generateRandomNumber(1000);
		CreatingNewOrganizationPage cnop = new CreatingNewOrganizationPage(driver);
		cnop.createNewOrganization(orgName+randNum, website, phoneNumber, email, shippingCity, 
				shippingState, shippingCountry);
		Thread.sleep(2000);
	}
}
