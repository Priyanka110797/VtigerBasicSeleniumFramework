package genericUtility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
/**
 * This is a utility class deals with excel file data
 * @author priya
 * @version 26-02-04
 */
public class ExcelUtility {
	/**
	 * This method is used to fetch data from excel file
	 * @param sheetName
	 * @param rowIndex
	 * @param cellIndex
	 * @return String
	 * @throws EncryptedDocumentException
	 * @throws IOException
	 */
public String getSingleCellDataFromExcel(String sheetName,int rowIndex,int cellIndex) throws EncryptedDocumentException, IOException {
    	FileInputStream fis=new FileInputStream(IPathUtility.excelPath);
    	 Workbook wb=WorkbookFactory.create(fis);
    	 //method chaining
    	Cell c=wb.getSheet(sheetName).getRow(rowIndex).getCell(cellIndex);
    	DataFormatter df=new DataFormatter();
    	String value=df.formatCellValue(c);
    	return value;
}

/**
 * This method is used to fetch multiple data from excel file
 * @param sheetName
 * @param startRowIndex
 * @param startCellIndex
 * @return List<String>
 * @throws EncryptedDocumentException
 * @throws IOException
 */
public List<String> getMultipleDataFromExcel(String sheetName,int startRowIndex,int startCellIndex) throws EncryptedDocumentException, IOException {
	FileInputStream fis=new FileInputStream(IPathUtility.excelPath);
	 Workbook wb=WorkbookFactory.create(fis);
	 Sheet sh=wb.getSheet(sheetName);
	 DataFormatter df=new DataFormatter();
	 List <String>a1=new ArrayList<String>();
	 for(int i=startRowIndex;i<sh.getLastRowNum();i++) {
		 Row r=sh.getRow(i);
		 for(int j=startCellIndex;j<r.getLastCellNum();j++) {
			 Cell c=r.getCell(j);
			 String value=df.formatCellValue(c);
			 a1.add(value);
		 }
	 }
	 return a1; 	 
}
/**
 * This method is used to write data to excel file
 * @param sheetName
 * @param rowIndex
 * @param cellIndex
 * @param value
 * @throws EncryptedDocumentException
 * @throws IOException
 */
public void writeDataToExcel(String sheetName,int rowIndex,int cellIndex,String value) throws EncryptedDocumentException, IOException {
	FileInputStream fis=new FileInputStream(IPathUtility.excelPath);
	 Workbook wb=WorkbookFactory.create(fis);
	 Sheet sh=wb.createSheet(sheetName);
	 Row r=sh.createRow(rowIndex);
	 Cell c=r.createCell(cellIndex);
	 c.setCellValue(value);
		FileOutputStream fos=new FileOutputStream(IPathUtility.excelPath);
		wb.write(fos);
	 
}
}
