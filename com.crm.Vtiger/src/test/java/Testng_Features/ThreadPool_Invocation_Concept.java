package Testng_Features;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class ThreadPool_Invocation_Concept {

//	 @Test(invocationCount = 3)
//	 public void TC1() {
//		 System.out.println("Invocation");
//	 }
	//output->>>>>>Total tests run: 3, Passes: 3, Failures: 0, Skips: 0
	
	@Test(invocationCount=10,threadPoolSize = 6)
	public void TC1() {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.id("small-searchterms")).sendKeys("computers");
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		
		driver.close();
	}
	
}
