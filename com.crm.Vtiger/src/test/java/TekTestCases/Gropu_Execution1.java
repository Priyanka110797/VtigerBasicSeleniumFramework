package TekTestCases;

import org.testng.annotations.Test;

public class Gropu_Execution1 {

	@Test(groups="SmokeTest")
	public void addtocarttest() {
		System.out.println("Executing AddToCart Test");
	}
	
	@Test(groups="SmokeTest")
	public void subscribetest() {
		System.out.println("Executing Subscribe Test");
	}
	
	@Test
	public void votetest() {
		System.out.println("Executing Vote Test");
	}
}
