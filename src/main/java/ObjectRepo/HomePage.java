package ObjectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

import genericUtility.SeleniumUtility;
/**
 * This is a HomePage POM class
 * @author Prem 
 * @version 05-11-25
 */

public class HomePage {

	@FindBy(xpath="//a[@href='index.php?module=Leads&action=index']")
	private WebElement leadsMenu;
	
	@FindBy(xpath="//a[@href='index.php?module=Accounts&action=index']")
	private WebElement organizationMenu;
	
	@FindBy(xpath="//img[@src='themes/softed/images/user.PNG']")
	private WebElement accountIcon;
	
	@FindBy(how =How.XPATH,using ="//a[text()='Sign Out']")
	private WebElement signOutOption;
	
	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getLeadsMenu() {
		return leadsMenu;
	}

	public WebElement getOrganizationMenu() {
		return organizationMenu;
	}

	public WebElement getAccountIcon() {
		return accountIcon;
	}

	public WebElement getSignOutOption() {
		return signOutOption;
	}
	/**
	 * This is a Business Library to Click on Leads Menu
	 */
	public void clickOnLeadsMenu() {
		getLeadsMenu().click();
	}
	/**
	 * This is a Business Library to click on Organization Menu
	 */
	
	public void clickOnOrganizationMenu() {
		getOrganizationMenu().click();
	}
	/**
	 * This is a Business library to perform Signout Opeartion
	 * @param driver
	 * @throws InterruptedException 
	 */
	public void signOutOperation(WebDriver driver) throws InterruptedException {
		SeleniumUtility sUtil=new SeleniumUtility();
		sUtil.mouseHovering(driver, getAccountIcon());
		Thread.sleep(1000);
		getSignOutOption().click();
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
