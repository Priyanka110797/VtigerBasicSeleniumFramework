package VtigerPractice;



import java.io.IOException;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import ObjectRepo.ContactsPage;
import ObjectRepo.CreateContactsPage;
import ObjectRepo.HomePage;
import ObjectRepo.LoginPage;
import genericUtility.ExcelUtility;
import genericUtility.PropertiesUtility;
import genericUtility.SeleniumUtility;
public class CreateContactsPractice {

	public static void main(String[] args) throws EncryptedDocumentException,IOException {
		//launch browser
	WebDriver driver=new ChromeDriver();
	
	//fetch access details of vtiger application
	PropertiesUtility putil=new PropertiesUtility();
	String URL=putil.getDataFromProperties("url");
	String UN=putil.getDataFromProperties("username");
	String PW=putil.getDataFromProperties("password");
	
	//access operation
	SeleniumUtility sutil=new SeleniumUtility();
	sutil.accessApplication(driver, URL);
	sutil.maximizeWindow(driver);
	
	//login operation
	LoginPage login=new LoginPage(driver);
	login.loginToApplication(UN, PW);
	
	//click on contact 
	HomePage home=new HomePage(driver);
	home.clickOnContactsMenu();
	
	ContactsPage con=new ContactsPage(driver);
	con.clickOnCreateContactIcon();
	
	ExcelUtility eutil=new ExcelUtility();
	String firstName=eutil.getSingleCellDataFromExcel("Contacts", 1, 1);
	System.out.println(firstName);
	String lName=eutil.getSingleCellDataFromExcel("Contacts", 1, 2);
	System.out.println(firstName);
	String title=eutil.getSingleCellDataFromExcel("Contacts", 1, 3);
	System.out.println(firstName);
	
	System.out.println(firstName);
	System.out.println(lName);
	System.out.println(title);
	
	
	CreateContactsPage contact=new CreateContactsPage(driver);
	contact.createNewContact(firstName,lName, title);
	
	


	
	

	}

}
