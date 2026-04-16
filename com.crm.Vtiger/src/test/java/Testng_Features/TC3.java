package Testng_Features;

import org.testng.annotations.Test;

public class TC3 {

	@Test(dataProvider="TestData",dataProviderClass = DataProvider_Annotation.class)
	public void TC3(String Firstname,String Lastname) {
		System.out.println(Firstname);
		System.out.println(Lastname);
		
	}
}
