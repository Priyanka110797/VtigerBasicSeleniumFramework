package ObjectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
/**
 * This is Create New Contact Page POM Class
 * @author priya
 * @version 26-02-13
 */
public class CreateContactsPage {
//locate webelements
	

	@FindBy(name="firstname")
	private WebElement firstNameTextfield;
	
	@FindBy(name="lastname")
	private WebElement lastNameTextfield;
	
	@FindBy(name="title")
	private WebElement titleTextfield;
	
	@FindBy(xpath="//input[@name='department']")
	private WebElement departmentTextfield;
	
	@FindBy(xpath="//input[@name='email']")
	private WebElement emailTextfield;
	
	@FindBy(xpath="//input[@id='mobile']")
	private WebElement mobileTextfield;
	
	@FindBy(xpath="//input[@name='mailingcity']")
	private WebElement mailingCityTextfield;
	
	@FindBy(xpath="//input[@name='mailingstate']")
	private WebElement mailingStateTextfield;
	
	@FindBy(xpath="//input[@name='mailingcountry']")
	private WebElement mailingCountryTextfield;
	
	@FindBy(xpath="//input[@title='Save [Alt+S]']")
	private WebElement saveButton;
	
	

	//constructor to intialize
	public CreateContactsPage(WebDriver driver) {
		PageFactory.initElements( driver,this);
	}

	//public getter methods
	public WebElement getFirstNameTextfield() {
		return firstNameTextfield;
	}

	public WebElement getLastNameTextfield() {
		return lastNameTextfield;
	}

	public WebElement getTitleTextfield() {
		return titleTextfield;
	}

	public WebElement getDepartmentTextfield() {
		return departmentTextfield;
	}

	public WebElement getEmailTextfield() {
		return emailTextfield;
	}

	public WebElement getMobileTextfield() {
		return mobileTextfield;
	}

	public WebElement getMailingCityTextfield() {
		return mailingCityTextfield;
	}

	public WebElement getMailingStateTextfield() {
		return mailingStateTextfield;
	}

	public WebElement getMailingCountryTextfield() {
		return mailingCountryTextfield;
	}
	
	public WebElement getSaveButton() {
		return saveButton;
	}
	
	
	//user-defined methods
	
	//first set of data
	/**
	 * This is business library to create new contact
	 * @param firstName
	 * @param lName
	 * @param title
	 */
	public void createNewContact(String firstName,String lName,String title) {
		getFirstNameTextfield().sendKeys(firstName);
		getLastNameTextfield().sendKeys(lName);
		getTitleTextfield().sendKeys(title);
		getSaveButton() .click();
		
	}
	//2nd set of data
	/**
	 * This is busness library to create new contact
	 * 
	 * @param lName
	 * @param department
	 * @param email
	 * @param mobile
	 */
	public void createNewContact(String lName,String department,String email,String mobile) {
		getLastNameTextfield().sendKeys(lName);
		getDepartmentTextfield().sendKeys(department);
		getEmailTextfield().sendKeys(email);
		getMobileTextfield().sendKeys(mobile);
		getSaveButton() .click();
	}
	//3rd set of data
	/**
	 * This is business library to create new contactS
	 * @param lName
	 * @param department
	 * @param email
	 * @param city
	 * @param state
	 * @param country
	 */
	public void createNewContact(String lName,String department,String email,String city,String state,String country) {
		getLastNameTextfield().sendKeys(lName);
		getDepartmentTextfield().sendKeys(department);
		getEmailTextfield().sendKeys(email);
		getMailingCityTextfield().sendKeys(city);
		 getMailingStateTextfield().sendKeys(state);
		 getMailingCountryTextfield().sendKeys(country);
		 getSaveButton() .click();
		 
		 
		
	}
	
	
	
}
