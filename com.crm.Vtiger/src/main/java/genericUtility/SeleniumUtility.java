package genericUtility;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import com.google.common.io.Files;

/**
 * This class has functionalities of selenium library
 * @author priya
 * @version 09-02-26
 */
public class SeleniumUtility {
	/**
	 * This is a generic method to access application
	 * @param driver
	 * @param url
	 */
	public void accessApplication(WebDriver driver,String url){
		driver.get(url);
	}
	/**
	 * This is a generic method to maximize window
	 * @param driver
	 */
	public void maximizeWindow(WebDriver driver) {
		driver.manage().window().maximize();
	}
	/**
	 * This is a generic method to provide implicit wait
	 * @param driver
	 * @param maxTime
	 */
	public void implicitWait(WebDriver driver,int maxTime) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(maxTime));
		
	}
	/**
	 * This is a generic method to refresh webpage
	 * @param driver
	 */
		public void refreshWebpage(WebDriver driver) {
			driver.navigate().refresh();
		}
	
	
	////////********Handling Mouse Actions********////////
	/**
	 * This is generic method to perform mouse hovering action on an element
	 * @param driver
	 * @param element
	 */
	public void mouseHoveringAction(WebDriver driver,WebElement element) {
		Actions act=new Actions(driver);
		act.moveToElement(element).perform();
	}
	/**
	 * This is a generic method to perform right click action on a element
	 * @param driver
	 * @param element
	 */
	public void rightClickAction(WebDriver driver,WebElement element) {
		Actions act=new Actions(driver);
		act.contextClick(element).perform();
	}
	/**
	 * This is generic method to perform double click action on a element
	 * @param driver
	 * @param element
	 */
	public void doubleClickAction(WebDriver driver,WebElement element) {
		Actions act=new Actions(driver);
		act.doubleClick(element).perform();
	}
	/**
	 * This is generic method to select an option in dropdown by using index
	 * @param dropdownEle
	 * @param index
	 */
	
         ///////********Handling Dropdown Actions********////////
	
	public void selectOptionByIndex(WebElement dropdownEle,int index) {
		Select sel=new Select(dropdownEle);
		sel.selectByIndex(index);
	}
	
	/**
	 * This is generic method to select an option in dropdown by using value attribute
	 * @param dropdownEle
	 * @param value
	 */
	public void selectOptionByValue(WebElement dropdownEle,String value) {
		Select sel=new Select(dropdownEle);
		sel.selectByValue(value);
	}
	/**
	 * This is generic method to select an option in dropdown by using visible text
	 * @param dropdownEle
	 * @param visibleText
	 */
	public void selectOptionByVisibleText(WebElement dropdownEle,String visibleText) {
		Select sel=new Select(dropdownEle);
		sel.selectByVisibleText(visibleText);
	}
     ///////********Handling Alert Popup********////////

	/**
	 * This is a generic method to accept an alert popup
	 * @param driver
	 */
    public void acceptAlert(WebDriver driver) {
	driver.switchTo().alert().accept();
   }
   /**
  * This is a generic method to cancel alert popup
  * @param driver
  */
   public void cancelAlert(WebDriver driver) {
	driver.switchTo().alert().dismiss();
   }
   

             ///////********Taking Webpage Screeshot********////////
             /**
              * This is a generic method to capture screenshot of the webpage
              * @param driver
              * @param screenshotName
              * @return
              * @throws IOException
              */
	public String captureScreenshot(WebDriver driver,String screenshotName) throws IOException {
		TakesScreenshot ts=(TakesScreenshot)driver;
		File src=ts.getScreenshotAs(OutputType.FILE);
		File dest=new File(".\\Screenshots\\"+screenshotName+".png");
		Files.copy(src,dest);
		return dest.getAbsolutePath();  //used in listeners
		
		
	}
	
    

}
