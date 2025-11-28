package testCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import ObjectRepo.CreatingNewLeadsPage;
import ObjectRepo.HomePage;
import ObjectRepo.LeadsPage;
import genericUtility.BaseClass;

public class TC_003 extends BaseClass{
	@Test(groups= {"Smoke"})
	public void LE_003() throws EncryptedDocumentException, IOException {
		HomePage hp=new HomePage(driver);
		hp.clickOnLeadsMenu();
		LeadsPage lep=new LeadsPage(driver);
		lep.clickOnCreateNewLeadIcon();
		String lName=eUtil.getSingleCellDateFromExcel("Leads", 7, 1);
		String company=eUtil.getSingleCellDateFromExcel("Leads", 7, 2);
		String title=eUtil.getSingleCellDateFromExcel("Leads", 7, 3);
		String noOfEmployees=eUtil.getSingleCellDateFromExcel("Leads", 7, 4);
		String mobile=eUtil.getSingleCellDateFromExcel("Leads", 7, 5);
		String city=eUtil.getSingleCellDateFromExcel("Leads", 7, 6);
		String state=eUtil.getSingleCellDateFromExcel("Leads", 7, 7);
		String country=eUtil.getSingleCellDateFromExcel("Leads", 7, 8);
		CreatingNewLeadsPage cnlp=new CreatingNewLeadsPage(driver);
		cnlp.createNewLead(lName, company, title, noOfEmployees, mobile, city, state, country);
		
	}
	
}
