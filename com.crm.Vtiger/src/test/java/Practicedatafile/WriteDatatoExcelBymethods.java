package Practicedatafile;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;

import genericUtility.ExcelUtility;

public class WriteDatatoExcelBymethods {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		ExcelUtility eutil=new ExcelUtility();
		eutil.writeDataToExcel("Testing", 0, 1,"Data Driven Testing");

	}

}
