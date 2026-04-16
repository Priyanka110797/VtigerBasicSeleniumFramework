package ObjectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.SeleniumUtility;
/**
 * This is a Home Page POM Class
 * @author priya
 * @version 26-02-12
 */
public class HomePage {

	@FindBy(xpath="//td[@class='tabUnSelected']/a[text()='Leads']")
	private WebElement leadsMenu;
	
	@FindBy(xpath="//a[text()='Contacts']")
	private WebElement contactsMenu;
	
	@FindBy(xpath="//img[@src='themes/softed/images/user.PNG']")
	private WebElement accountsIcon;
	
	@FindBy(xpath="//a[text()='Sign Out']")
	private WebElement signoutOption;
	
	//constructor
	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}

	//getter methods
	public WebElement getLeadsMenu() {
		return leadsMenu;
	}

	public WebElement getContactsMenu() {
		return contactsMenu;
	}

	public WebElement getAccountsIcon() {
		return accountsIcon;
	}

	public WebElement getSignoutOption() {
		return signoutOption;
	}
	
	//user-defined methods
	/**
	 * This is business library to click on Leads Menu
	 * 
	 */
	public void clickOnLeadsMenu() {
		getLeadsMenu().click();
	}
	/**
	 * This is business library to click on Contacts Menu 
	 */
	public void clickOnContactsMenu() {
		getContactsMenu().click();
	}
	/**
	 * This is business library to perform logout operation
	 * @param driver
	 */
	public void LogoutOperations(WebDriver driver) {
		SeleniumUtility sutil=new SeleniumUtility();
		sutil.mouseHoveringAction(driver,getAccountsIcon());
		getSignoutOption().click();
		
	}
	
	
	
	
	
	
	
}
