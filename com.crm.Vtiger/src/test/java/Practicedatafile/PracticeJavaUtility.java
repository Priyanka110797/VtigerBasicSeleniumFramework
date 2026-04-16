package Practicedatafile;

import genericUtility.JavaUtility;

public class PracticeJavaUtility {

	public static void main(String[] args) {
		//create object of JavaUtility class
		JavaUtility jutil=new JavaUtility();
		String value=jutil.getCalendardetails("dd-MM-YYYY");
		System.out.println(value);
		//output 09-02-2026
		

		String value1=jutil.getCalendardetails("dd-MM-YYYY hh-mm-ss");
		System.out.println(value1);
	   //output	09-02-2026 11-59-08
 
		int num=jutil.generateRandomNumber(50);
		System.out.println(num);
		
		

	}

}
