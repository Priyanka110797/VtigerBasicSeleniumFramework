package TekTestCases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TC1 {

	public WebDriver driver;
	@BeforeTest
	public void launchapplication() {
		//Launch Application code
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/");
		System.out.println("Execution of beforetest is completed");
	}
	
	@Test
	public void searchtestcase() {
    //search code
		driver.findElement(By.id("small-searchterms")).sendKeys("computers");
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		System.out.println("Execution of search test case is completed");
	}
	
	
	@Test
	public void subscribetestcase() {
		driver.findElement(By.id("newsletter-email")).sendKeys("priya1230@gmail.com");
		driver.findElement(By.id("newsletter-subscribe-button")).click();
		System.out.println("Execution of subscribe testcase is completed");
	}
	
	
	@AfterTest
	public void closeapplication() {
		//code to close application
		driver.close();
		System.out.println("Execution of after test is completed");
		
	}
	
	
	
	
}

