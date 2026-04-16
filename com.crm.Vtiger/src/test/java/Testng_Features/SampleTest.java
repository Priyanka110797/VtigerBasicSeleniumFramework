package Testng_Features;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class SampleTest {

	@Test
	//Test Case 1
	public void Demo() {
		System.out.println("Welcome to TestNG");//Test Steps
	}
	
	//Test case for register link in demowebApp
	@Test
	public void RegisterTest() {
		System.out.println("Executing Register Test Case");
	}
	
	//Test Case for Log in link demo webapp
	@Test
	public void LoginTest() {
		System.out.println("Executing Login Test Case");
	}
	
	//TestCase for searchTextFiled
	@Test
	public void SearchTest() {
		System.out.println("Executing search Test Case");
	}
	
//	@Test
//	public void TC1() {
//		System.out.println("Test Case 1");
//	}
}
