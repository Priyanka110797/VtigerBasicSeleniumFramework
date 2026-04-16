package Practicedatafile;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import genericUtility.PropertiesUtility;

public class FetchandWriteDataBymethods {

	public static void main(String[] args) throws IOException {
	//create object for properties utility class
		PropertiesUtility util=new PropertiesUtility();
		String URL=util.getDataFromProperties("url");
		String UN=util.getDataFromProperties("username");
		String PW=util.getDataFromProperties("password");
		
		System.out.println(URL+"\n"+UN+"\n"+PW);
		
		WebDriver driver=new ChromeDriver();
		driver.get(URL);
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys(UN);
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys(PW);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		util.writeDataToProperties("email","robin@gmail.com", "email updated");
		
		
		
		

	}

}
