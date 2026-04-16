package Testng_Features;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Assertions_Demo {

	@Test
	public void assertiondemo() {

//==============================HARD ASSERT====================================
//		WebDriver driver =new ChromeDriver();
//		driver.manage().window().maximize();
//		driver.get("https://demowebshop.tricentis.com/");
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//		
//		//Assert for the application launch 
//		String title=driver.getTitle();
//		//Assert tool class
//		//Asserting for the homepage
//		Assert.assertEquals(title,"Demo Web Shop");
//		//Search
//		driver.findElement(By.id("small-searchterms")).sendKeys("computers");
//		driver.findElement(By.xpath("//input[@type='submit']")).click();
//		//Search page
//		String value=driver.findElement(By.xpath("//h1[text()='Search']")).getText();
//		//Assert for the given search condition
//		Assert.assertEquals(value,"Search","Computers search page was not displayed");
		
//=============================SOFT ASSERT========================================
		
		//object for Soft Assert
		SoftAssert asrt=new SoftAssert();
		
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//Assert for the application launch 
		String title=driver.getTitle();
		//Assert tool class
		//Asserting for the homepage
		asrt.assertEquals(title, "Demo Web Shop");
		
		//Search
		driver.findElement(By.id("small-searchterms")).sendKeys("computers");
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		//Search page
		String value=driver.findElement(By.xpath("//h1[text()='Search']")).getText();
		//Assert for the given search condition
		 asrt.assertEquals(value, "Searchhh");
		 
		 //assertAll method is mandatory 
		 //asrt.assertAll();
		 
		 driver.close();
	}
}
