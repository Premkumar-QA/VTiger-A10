package ObjectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
/** This is a Organization page POM class
 * @author Prem 
 * @version 05-11-25
 * 
 */
public class OrganizationsPage {
	
	@FindBy(xpath="//img[@title='Create Organization...']")
	private WebElement createNewOrganizationIcon;
	
	public OrganizationsPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getCreateNewOrganizationIcon() {
		return createNewOrganizationIcon;
	}
	/**
	 * This is a Business library to click on create new Organization icon
	 */
	
	public void clickOncreateNewOrganizationIcon() {
		getCreateNewOrganizationIcon().click();
	}

}
