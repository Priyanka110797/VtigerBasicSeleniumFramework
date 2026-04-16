package Practicedatafile;

import java.io.IOException;

import genericUtility.PropertiesUtility;

public class WriteDataToPropertyFile {

	public static void main(String[] args) throws IOException {
		//connect to propertyfile present in system
//		FileInputStream fis=new FileInputStream("C:\\Users\\priya\\OneDrive\\Desktop\\Data.properties");
//		//access data from property file
//		Properties prop=new Properties();
//		prop.load(fis);
//		//writing data to property file
//		prop.setProperty("email","robin@gmail.com");
//		//accessing file
//		FileOutputStream fos=new FileOutputStream("C:\\Users\\priya\\OneDrive\\Desktop\\Data.properties");
//		//storing data in property file
//		prop.store(fos,"email updated");
//		
		
		PropertiesUtility util=new PropertiesUtility();
		util.writeDataToProperties("email", "robin@gmail.com", "email updated");
	}

}
