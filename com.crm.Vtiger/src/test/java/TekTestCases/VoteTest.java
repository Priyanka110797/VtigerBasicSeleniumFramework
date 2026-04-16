package TekTestCases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class VoteTest {
@Test
public static void votetest() {
	WebDriver driver =new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demowebshop.tricentis.com/");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	System.out.println("Application Launched Successfully");
	
	driver.findElement(By.id("pollanswers-1")).click();
	driver.findElement(By.id("vote-poll-1")).click();
	driver.close();
	//System.out.println("Vote Test case Completed",true);
	
}
}
