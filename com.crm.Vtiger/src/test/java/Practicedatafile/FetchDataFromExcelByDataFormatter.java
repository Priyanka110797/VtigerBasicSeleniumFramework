package Practicedatafile;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FetchDataFromExcelByDataFormatter {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		//connect to excel file
				FileInputStream fis=new FileInputStream("C:\\Users\\priya\\OneDrive\\Desktop\\ExcelDataFile.xlsx");
				
			//create empty object of WorkbookFactory class to load file by create() method
		      Workbook wb=WorkbookFactory.create(fis); 
		      
		      //locate the sheet by getSheet() method 
		      Sheet sh=wb.getSheet("cars");
		      
		      //locate row by rowIndex
		      Row r=sh.getRow(1);
		      
		      //locate cell by cellIndex
		      Cell c=r.getCell(1);
//		      String value=c.getStringCellValue();
//		      System.out.println("String value= "+value);
//		      //output String value= Fortuner
		      
		      DataFormatter df=new DataFormatter();
		      String value=df.formatCellValue(c);
		      System.out.println(value);
		      
	}

}
