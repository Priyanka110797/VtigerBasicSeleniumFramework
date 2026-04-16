package ObjectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.SeleniumUtility;
/**
 * This is a Create Lead Page POM Class
 * @author priya
 * @version 26-02-12
 */
public class CreateLeadPage {
	
    
	//locate first name 
	@FindBy(xpath="//input[@name='firstname']")
	private WebElement firstNameTextField;
	
	//locate Last name
	@FindBy(xpath="//input[@name='lastname']")
	private WebElement lastNameTextfield;
	
	//locate company
	@FindBy(xpath="//input[@name='company']")
	private WebElement companyTextfield;
	
	//locate title
	@FindBy(xpath="//input[@name='designation']")
	private WebElement titleTextfield;
	
	//locate lead source
	@FindBy(xpath="//select[@name='leadsource']")
	private WebElement leadSourceDropdown;
	
	//locate number of employees tf
	@FindBy(xpath="//input[@name='noofemployees']")
	private WebElement numberOfEmployeesTextField;
	
	//locate phone
	@FindBy(xpath="//input[@name='phone']")
	private WebElement phoneTextField;
	
	//locate email 
	@FindBy(xpath="//input[@name='email']")
	private WebElement emailTextfield;
	
	//locate state
	@FindBy(xpath="//input[@id='state']")
	private WebElement stateTextfield;
	
	//locate country
	@FindBy(xpath="//input[@id='country']")
	private WebElement countryTextfield;
	
	//click on save button
	@FindBy(xpath="//input[@title='Save [Alt+S]']")
	private WebElement saveButton;
	
	

	//constructor to intialize
	public CreateLeadPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
		}

	//public getter methods
	public WebElement getFirstNameTextField() {
		return firstNameTextField;
	}

	public WebElement getLastNameTextfield() {
		return lastNameTextfield;
	}

	public WebElement getCompanyTextfield() {
		return companyTextfield;
	}

	public WebElement getTitleTextfield() {
		return titleTextfield;
	}

	public WebElement getLeadSourceDropdown() {
		return leadSourceDropdown;
	}

	public WebElement getNumberOfEmployeesTextField() {
		return numberOfEmployeesTextField;
	}

	public WebElement getPhoneTextField() {
		return phoneTextField;
	}

	public WebElement getEmailTextfield() {
		return emailTextfield;
	}

	public WebElement getStateTextfield() {
		return stateTextfield;
	}

	public WebElement getCountryTextfield() {
		return countryTextfield;
	}
	
	public WebElement getSaveButton() {
		return saveButton;
	}
	
	
	//create user-defined methods
	
	//create method according to set of data:first set of data
	/**
	 * This is a business library to create new lead
	 * @param firstName
	 * @param lName
	 * @param company
	 */
	public void createNewLead(String firstName,String lName,String company) {
		getFirstNameTextField().sendKeys(firstName);
		getLastNameTextfield().sendKeys(lName);
		getCompanyTextfield().sendKeys(company);
		getSaveButton().click();
		
	}
	//overriding the method for 2nd set of data
	/**
	 * This is Business library to create a new lead
	 * @param lastName
	 * @param company
	 * @param title
	 * @param leadSource
	 * @param noOfEmp
	 */
	
	
	public void createNewLead(String lastName,String company,String title,String leadSource,String noOfEmp) {
		getLastNameTextfield().sendKeys(lastName);
		getCompanyTextfield().sendKeys(company);
		getTitleTextfield().sendKeys(title);
		SeleniumUtility sutil=new SeleniumUtility();
		sutil.selectOptionByValue(getLeadSourceDropdown(),leadSource);
		getNumberOfEmployeesTextField().sendKeys(noOfEmp);
		getSaveButton().click();
		
	}
	//3rg set of data
	/**
	 * This is business library to create new lead
	 * @param lastName
	 * @param company
	 * @param noOfEmp
	 * @param phone
	 * @param email
	 * @param state
	 * @param country
	 */
	public void createNewLead(String lastName,String company,String noOfEmp,String phone,String email,String state,String country) {
		getLastNameTextfield().sendKeys(lastName);
		getCompanyTextfield().sendKeys(company);
		getNumberOfEmployeesTextField().sendKeys(noOfEmp);
		getPhoneTextField().sendKeys(phone);
		getEmailTextfield().sendKeys(email);
		getStateTextfield().sendKeys(state);
		getCountryTextfield().sendKeys(country);
		getSaveButton().click();
	}
	
	
	}

