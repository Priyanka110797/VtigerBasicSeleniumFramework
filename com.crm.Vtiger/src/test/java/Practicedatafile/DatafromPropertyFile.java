package Practicedatafile;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import genericUtility.PropertiesUtility;

public class DatafromPropertyFile {

	public static void main(String[] args) throws IOException {
	
		//to connect with the file create object for FileInputStream
		//FileInputStream fis=new FileInputStream("C:\\Users\\priya\\OneDrive\\Desktop\\Data.properties");
		
		//to access the file properties
//		Properties prop=new Properties();
//		prop.load(fis);
		
//		internal operation of prop.load(fis);
//		prop.put("url","https://www.facebook.com");
//		prop.put("username","Robin");
//		prop.put("password","Robin@123");
		
		//to fetch the data of property file
//		String URL=prop.getProperty("url");
//		System.out.println(URL);
//		String UN=prop.getProperty("username");
//		System.out.println(UN);
//		String PW=prop.getProperty("password");
//		System.out.println(PW);
		
		
		PropertiesUtility util=new PropertiesUtility();
		String URL=util.getDataFromProperties("url");
		String UN=util.getDataFromProperties("username");
		String PW=util.getDataFromProperties("password");
		
		//launch the browser
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		//accessing the browser
		driver.get(URL);
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys(UN);
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys(PW);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		

	}

}
