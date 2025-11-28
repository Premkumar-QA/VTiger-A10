package ObjectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
/**
 * This is a LeadsPage in POM class
 * @author Prem
 * @version 05-11-2025
 */
public class LeadsPage {
	
	@FindBy(xpath ="//img[@title='Create Lead...']")
	private WebElement createNewLeadIcon;
	
	public LeadsPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getCreateNewLeadIcon() {
		return createNewLeadIcon;
	}
	/**
	 * This is a business library to click on create new Lead icon
	 */
	public void clickOnCreateNewLeadIcon() {
		getCreateNewLeadIcon().click();
	}
	
}
