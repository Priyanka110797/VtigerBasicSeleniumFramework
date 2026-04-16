package ObjectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactsPage {
//locate create contact icon
	@FindBy(xpath="//img[@src='themes/softed/images/btnL3Add.gif']")
	private WebElement createContactIcon;
	
	//constructor
	public ContactsPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}

	//getter methods
	public WebElement getCreateContactIcon() {
		return createContactIcon;
	}
	
	public void clickOnCreateContactIcon() {
		getCreateContactIcon().click();
		
	}
	
	
}
