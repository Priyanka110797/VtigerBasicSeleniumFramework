package TekTestCases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class SubscribeTest {

	@Test
	public void subscribetest() {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		System.out.println("Application Launched Successfully");
		
		driver.findElement(By.id("newsletter-email")).sendKeys("priya1230@gmail.com");
		driver.findElement(By.id("newsletter-subscribe-button")).click();
		System.out.println("Subscribe Test Case Completed");
		driver.close();
		
	}
}
