package VtigerPractice;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import genericUtility.PropertiesUtility;
import genericUtility.SeleniumUtility;

public class VtigerAppAccess {

	public static void main(String[] args) throws IOException, InterruptedException {
	SeleniumUtility sutil=new SeleniumUtility();
	WebDriver driver=new ChromeDriver();
	PropertiesUtility putil=new PropertiesUtility();
	String url=putil.getDataFromProperties("url");
	String UN=putil.getDataFromProperties("username");
	
	sutil.accessApplication(driver,url);
    sutil.maximizeWindow(driver);
    sutil.implicitWait(driver, 20);
//    WebElement un=driver.findElement(By.xpath("//input[@name='user_name']"));
//    un.sendKeys(UN);
//    Thread.sleep(10);
//    driver.navigate().refresh();
//    Thread.sleep(10);
//    un.sendKeys(UN);
    //this code throws StaleElementReferenceException
    
    driver.findElement(By.xpath("//input[@name='user_name']")).sendKeys(UN);
    sutil.refreshWebpage(driver);
    driver.findElement(By.xpath("//input[@name='user_name']")).sendKeys(UN);
    
        
	}

}
