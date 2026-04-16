package TekTestCases;

import org.testng.annotations.Test;

public class Group_Execution {

	@Test(groups="SmokeTest")
	public void logintest() {
		System.out.println("Executing LoginTest");
	}
	
	@Test(groups="SmokeTest")
	public void registertest() {
		System.out.println("Executing RegisterTest");
	}
	
	@Test
	public void searchtest() {
		System.out.println("Executing SearchTest");
	}
	
	
}
