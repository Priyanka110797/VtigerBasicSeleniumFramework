package Testng_Features;

import org.testng.annotations.Test;

public class Include_Tag {

	@Test
	public void logintest() {
		System.out.println("Executing Login Test");
	}
	
	@Test
	public void registertest() {
		System.out.println("Executing Register Test");
	}
	
	@Test
	public void searchtest() {
		System.out.println("Executing Search Test");
	}
	
	@Test
	public void subscribetest() {
		System.out.println("Executing Subscribe Test");
	}
}
