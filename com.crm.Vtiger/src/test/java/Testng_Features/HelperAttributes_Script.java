package Testng_Features;

import org.testng.annotations.Test;


public class HelperAttributes_Script {

//===========================PRIORITY==============================================
//@Test(priority=2)
//public void LoginTest() {
//	System.out.println("Executing login test case");
//}

//@Test(priority=1)
//public void RegisterTest() {
//	System.out.println("Executing register test case");
//}
//@Test(priority=3)
//public void SearchTest() {
//	System.out.println("Executing search test case");
//}
//@Test(priority=4)
//public void SubscribeTest() {
//	System.out.println("Executing subscribe test case");
//}

//===========================DEPENDS ON METHODS====================================

  @Test(dependsOnMethods="RegisterTest")
 public void LoginTest() {
	System.out.println("Executing login test case");
}

@Test
public void RegisterTest() {
	System.out.println("Executing register test case");
}
@Test
public void SearchTest() {
	System.out.println("Executing search test case");
}


@Test(dependsOnMethods="SearchTest")
public void SubscribeTest() {
	System.out.println("Executing subscribe test case");
}

}

