package Practicedatafile;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FetchDataFromExcelFile {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
	//connect to excel file
		FileInputStream fis=new FileInputStream("C:\\Users\\priya\\OneDrive\\Desktop\\ExcelDataFile.xlsx");
		
	//create empty object of WorkbookFactory class to load file by create() method
      Workbook wb=WorkbookFactory.create(fis); 
      
      //locate the sheet by getSheet() method 
      Sheet sh=wb.getSheet("cars");
      
      //locate row by rowIndex
      Row r=sh.getRow(0);
      
      //locate cell by cellIndex
      Cell c=r.getCell(2);
      String value=c.getStringCellValue();
      System.out.println("String value= "+value);
      //output String value= Fortuner
      

      
      //access number value
     Row r1=sh.getRow(1);
     Cell c1=r1.getCell(1);
    double numvalue= c1.getNumericCellValue(); 
    System.out.println("numeric value= "+numvalue);
      //output numeric value= 200.0
    
    //accessing empty row 
	}

}
