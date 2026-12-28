package practice;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import genericUtility.ExcelUtility;

public class WritingDataToExcelFile {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
//		FileInputStream fis=new FileInputStream("C:\\Users\\saksh\\OneDrive\\Documents\\testdata.xlsx");
//		Workbook wb=WorkbookFactory.create(fis);
//		Sheet s=wb.getSheet("food");
//		Row r=s.getRow(6);
//		Cell c=r.createCell(0);
//		c.setCellValue("burger");
//		FileOutputStream fos=new FileOutputStream("C:\\Users\\saksh\\OneDrive\\Documents\\testdata.xlsx");
//		wb.write(fos);
		
		ExcelUtility eUtili=new ExcelUtility();
		eUtili.writeDataToExcel("food", 1, 3, "pizza");
	}

}
