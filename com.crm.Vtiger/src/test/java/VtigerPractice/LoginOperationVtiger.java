package VtigerPractice;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import ObjectRepo.HomePage;
import ObjectRepo.LoginPage;
import genericUtility.PropertiesUtility;
import genericUtility.SeleniumUtility;

public class LoginOperationVtiger {

	public static void main(String[] args) throws IOException {
    WebDriver driver=new ChromeDriver();
    
    //fetch data of textfields and url
    PropertiesUtility putil=new PropertiesUtility();
    String URL=putil.getDataFromProperties("url");
    String UN=putil.getDataFromProperties("username");
    String PW=putil.getDataFromProperties("password");
    
    //access the webpage of application
    SeleniumUtility sutil=new SeleniumUtility();
    sutil.accessApplication(driver, URL);
    sutil.maximizeWindow(driver);
    //login to application
    LoginPage lp=new LoginPage(driver);
    lp.loginToApplication(UN, PW);
    
    HomePage hp=new HomePage(driver);
    //click on leads
    hp.clickOnLeadsMenu();
    
    
    hp.clickOnContactsMenu();
    
    //logout operation
    
    hp.LogoutOperations(driver);
	}

}
