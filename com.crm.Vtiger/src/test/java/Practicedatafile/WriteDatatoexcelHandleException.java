package Practicedatafile;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class WriteDatatoexcelHandleException {
	public void writeDataToExcell(String sheetName,int rowIndex,int cellIndex,String value) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("C:\\Users\\priya\\OneDrive\\Desktop\\ExcelDataFile.xlsx");
		 Workbook wb=WorkbookFactory.create(fis);
		 Sheet sh=wb.getSheet(sheetName);
		 Row r;
		 try
		 {
			r=sh.getRow(rowIndex); 
			 
		 }
		 catch(NullPointerException e){
			 sh=wb.createSheet(sheetName);
			 r=sh.createRow(rowIndex);
		 }
		 
		 Cell c=r.createCell(cellIndex);
		 c.setCellValue(value);
			FileOutputStream fos=new FileOutputStream("C:\\Users\\priya\\OneDrive\\Desktop\\ExcelDataFile.xlsx");
			wb.write(fos);
		 
	}
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		WriteDatatoexcelHandleException ref=new WriteDatatoexcelHandleException();
		ref.writeDataToExcell("Java", 0, 0, "Exception");
	}

}
