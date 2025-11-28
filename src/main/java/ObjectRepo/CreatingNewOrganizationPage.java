package ObjectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.SeleniumUtility;

public class CreatingNewOrganizationPage {

	@FindBy(name="accountname")
	private WebElement orgNameTextField;
	
	@FindBy(name="website")
	private WebElement websiteTextField;
	
	@FindBy(name="employees")
	private WebElement noOfEmpTextField;
	
	@FindBy(xpath="//select[@name='industry']")
	private WebElement industryDropdown;
	
	@FindBy(name="phone")
	private WebElement phoneTextField;
	
	@FindBy(name="email1")
	private WebElement emailTextField;
	
	@FindBy(name="ship_city")
	private WebElement shippingCityTextField;
	
	@FindBy(name="ship_state")
	private WebElement shippingStateTextField;
	
	@FindBy(name="ship_country")
	private WebElement shippingCountryTextField;
	
	@FindBy(xpath="//input[@title='Save [Alt+S]']")
	private WebElement saveButton;
	
	public CreatingNewOrganizationPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getOrgNameTextField() {
		return orgNameTextField;
	}

	public WebElement getWebsiteTextField() {
		return websiteTextField;
	}

	public WebElement getNoOfEmpTextField() {
		return noOfEmpTextField;
	}

	public WebElement getIndustryDropdown() {
		return industryDropdown;
	}

	public WebElement getPhoneTextField() {
		return phoneTextField;
	}

	public WebElement getEmailTextField() {
		return emailTextField;
	}

	public WebElement getShippingCityTextField() {
		return shippingCityTextField;
	}

	public WebElement getShippingStateTextField() {
		return shippingStateTextField;
	}

	public WebElement getShippingCountryTextField() {
		return shippingCountryTextField;
	}

	public WebElement getSaveButton() {
		return saveButton;
	}
	/**
	 * This is a Business Library in createNewOrganization
	 * @param orgName
	 * @param website
	 * @param phoneNumber
	 * @param email
	 */
	public void createNewOrganization(String orgName,String website,String noOfEmp) {
		getOrgNameTextField().sendKeys(orgName);
		getWebsiteTextField().sendKeys(website);
		getNoOfEmpTextField().sendKeys(noOfEmp);
		getSaveButton().click();
	}
	/**
	 *  This is a Business Library in createNewOrganization
	 * @param orgName
	 * @param website
	 * @param industry
	 * @param phoneNumber
	 */
	
	public void createNewOrganization(String orgName,String website,String industry,String phoneNumber) {
		getOrgNameTextField().sendKeys(orgName);
		getWebsiteTextField().sendKeys(website);
		new SeleniumUtility().selectoptionByValue(getIndustryDropdown(), industry);
		getPhoneTextField().sendKeys(phoneNumber);
		getSaveButton().click();
	}
	/**
	 *  This is a Business Library in createNewOrganization
	 * @param orgName
	 * @param website
	 * @param phoneNumber
	 * @param email
	 */
	
	public void createNewOrganization(String orgName,String website,String phoneNumber,String email
			,String shippingCity,String shippingState,String shippingCountry) {
		getOrgNameTextField().sendKeys(orgName);
		getWebsiteTextField().sendKeys(website);
		getPhoneTextField().sendKeys(phoneNumber);
		getEmailTextField().sendKeys(email);
		getShippingCityTextField().sendKeys(shippingCity);
		getShippingCountryTextField().sendKeys(shippingCountry);
		getShippingStateTextField().sendKeys(shippingState);
		getSaveButton().click();

	}
}
