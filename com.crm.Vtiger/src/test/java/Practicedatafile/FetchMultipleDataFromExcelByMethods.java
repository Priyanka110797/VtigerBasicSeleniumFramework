package Practicedatafile;

import java.io.IOException;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;

import genericUtility.ExcelUtility;

public class FetchMultipleDataFromExcelByMethods {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		
	ExcelUtility eutil=new ExcelUtility();
	List<String>a1=eutil.getMultipleDataFromExcel("city", 1, 0);
	System.out.println(a1);

	}

}
