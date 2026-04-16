package Practicedatafile;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;

import genericUtility.ExcelUtility;

public class FetchDataFromExcelBymethod {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
    
 //create object for ExcelUtility class
		ExcelUtility eutil=new ExcelUtility();
		String value=eutil.getSingleCellDataFromExcel("cars", 2, 2);
        System.out.println(value);
        //output is empty string 
        
        String value1=eutil.getSingleCellDataFromExcel("cars", 3, 2);
        System.out.println(value1);
        //output Thar
        
        String value2=eutil.getSingleCellDataFromExcel("Actors", 1, 0);
        System.out.println(value2);
        //output Anushka
	}

}
