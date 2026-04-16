package VtigerPractice;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class VtigerStale {

	public static void main(String[] args) throws IOException, InterruptedException {
		//SeleniumUtility sutil=new SeleniumUtility();
		WebDriver driver=new ChromeDriver();
		Thread.sleep(10);
		driver.manage().window().maximize();
		Thread.sleep(10);
		driver.navigate().to("https://www.facebook.com/");
		Thread.sleep(10);
		driver.findElement(By.name("email")).sendKeys("robin@123");
		Thread.sleep(10);
		driver.findElement(By.name("pass")).sendKeys("robin@123");
		Thread.sleep(10);
		
		
		//Thread.sleep(10);
		WebElement lgn=driver.findElement(By.xpath("//span[text()='Log in']"));
		driver.navigate().refresh();
		lgn.click();
		driver.close();
	}

}
