package Practicedatafile;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import genericUtility.PropertiesUtility;

public class Practice {

	public static void main(String[] args) throws IOException {
		PropertiesUtility putil=new PropertiesUtility();
		String URL=putil.getDataFromProperties("url");
		System.out.println(URL);
		WebDriver driver=new ChromeDriver();
		driver.get(URL);
		

	}

}
