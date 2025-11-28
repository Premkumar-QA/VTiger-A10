package ObjectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.SeleniumUtility;
/**
 * This is CreatingNewLeadsPage in POM class
 * @author Prem 
 * @version 05-11-25
 */
public class CreatingNewLeadsPage {
	
	@FindBy(xpath="//input[@name='firstname']")
	private WebElement firstNameTextField;
	
	@FindBy(xpath="//input[@name='lastname']")
	private WebElement lastNameTextField;
	
	@FindBy(xpath="//input[@name='company']")
	private WebElement companyTextField;
	
	@FindBy(xpath="//input[@name='designation']")
	private WebElement titleTextField;
	
	@FindBy(xpath="//select[@name='leadsource']")
	private WebElement leadSourceDropDown;
	
	@FindBy(xpath="//input[@id='mobile']")
	private WebElement mobileNumberTextField;
	
	@FindBy(xpath="//input[@id='noofemployees']")
	private WebElement noOfEmployeesTextField;
	
	@FindBy(xpath="//input[@id='city']")
	private WebElement cityTextField;
	
	@FindBy(xpath="//input[@id='state']")
	private WebElement stateTextField;
	
	@FindBy(xpath="//input[@id='country']")
	private WebElement countryTextField;
	
	@FindBy(xpath="//input[@title='Save [Alt+S]']")
	private WebElement saveButton;
	
	public CreatingNewLeadsPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getFirstNameTextField() {
		return firstNameTextField;
	}

	public WebElement getLastNameTextField() {
		return lastNameTextField;
	}

	public WebElement getCompanyTextField() {
		return companyTextField;
	}

	public WebElement getTitleTextField() {
		return titleTextField;
	}

	public WebElement getLeadSourceDropDown() {
		return leadSourceDropDown;
	}

	public WebElement getMobileNumberTextField() {
		return mobileNumberTextField;
	}

	public WebElement getNoOfEmployeesTextField() {
		return noOfEmployeesTextField;
	}

	public WebElement getCityTextField() {
		return cityTextField;
	}

	public WebElement getStateTextField() {
		return stateTextField;
	}

	public WebElement getCountryTextField() {
		return countryTextField;
	}

	public WebElement getSaveButton() {
		return saveButton;
	}
	/**
	 * This is a Business Library in createNewLead
	 * @param fName
	 * @param lName
	 * @param company
	 */
	
	public void createNewLead(String fName,String lName,String company) {
		getFirstNameTextField().sendKeys(fName);
		getLastNameTextField().sendKeys(lName);
		getCompanyTextField().sendKeys(company);
		getSaveButton().click();
	}
	/**
	 *  This is a Business Library in createNewLead
	 * @param lName
	 * @param company
	 * @param title
	 * @param leadSource
	 * @param mobile
	 */
	public void createNewLead(String lName,String company,String title,
			String leadSource,String mobile) {
		getLastNameTextField().sendKeys(lName);
		getCompanyTextField().sendKeys(company);
		getTitleTextField().sendKeys(title);
		SeleniumUtility sUtil=new SeleniumUtility();
		sUtil.selectoptionByValue(getLeadSourceDropDown(), leadSource);
		getMobileNumberTextField().sendKeys(mobile);
		getSaveButton().click();
	}
	/**
	 *  This is a Business Library in createNewLead
	 * @param lName
	 * @param company
	 * @param title
	 * @param noOfEmp
	 * @param mobile
	 * @param city
	 * @param state
	 * @param country
	 */
	
	public void createNewLead(String lName,String company,String title,String noOfEmp,
			String mobile,String city,String state,String country) {
		getLastNameTextField().sendKeys(lName);
		getCompanyTextField().sendKeys(company);
		getTitleTextField().sendKeys(title);
		getNoOfEmployeesTextField().sendKeys(noOfEmp);
		getMobileNumberTextField().sendKeys(mobile);
		getCityTextField().sendKeys(city);
		getStateTextField().sendKeys(state);
		getCountryTextField().sendKeys(country);
		getSaveButton().click();
	}
}
