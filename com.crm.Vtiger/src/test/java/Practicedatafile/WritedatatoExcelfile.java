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

public class WritedatatoExcelfile {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("C:\\Users\\priya\\OneDrive\\Desktop\\ExcelDataFile.xlsx");
		 Workbook wb=WorkbookFactory.create(fis);
		 Sheet sh=wb.getSheet("place");
		 Row r=sh.createRow(4);
		 Cell c=r.createCell(2);
		 c.setCellValue("bengal");
			FileOutputStream fos=new FileOutputStream("C:\\Users\\priya\\OneDrive\\Desktop\\ExcelDataFile.xlsx");
			wb.write(fos);
	}

}
//java.lang.IllegalArgumentException: The workbook already contains a sheet named 'city'
