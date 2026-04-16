package ObjectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
/**
 * This is Leads Page POM Class
 * @author priya
 * @version26-02-12
 */
public class LeadsPage {
	//locate web element to create lead
 @FindBy(xpath="//img[@alt='Create Lead...']")
 private WebElement createNewLeadicon;
 
 //constructor to intialize
 public LeadsPage(WebDriver driver) {
	 PageFactory.initElements( driver,this);
 }
//getter methods
 public WebElement getCreateNewLeadicon() {
	return createNewLeadicon;
 }
 
 //create user-defined method to create new lead
 /**
  * This is business library to click on Create New Lead iconL
  */
 public void clickOnCreateNewLeadIcon() {
	 getCreateNewLeadicon().click();
 }
 

}
