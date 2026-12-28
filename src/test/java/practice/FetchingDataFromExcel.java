package practice;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import genericUtility.ExcelUtility;

public class FetchingDataFromExcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
//		FileInputStream fis=new FileInputStream("C:\\Users\\saksh\\OneDrive\\Documents\\testdata.xlsx");
//		Workbook wb=WorkbookFactory.create(fis);
//		Sheet sh=wb.getSheet("food");
//		Row r=sh.getRow(2);
//		Cell c=r.getCell(2);
//		String value=c.getStringCellValue();
//		System.out.println(value);
		
//		String sheetR="";
//		String sheetF="food";
//		String sheetA=;
//		String sheetAni="";
		ExcelUtility eUtil= new ExcelUtility();
//		String value1=eUtil.getDataFromExcel("animal", 3, 0);
//		System.out.println(value1);
		String val2=eUtil.getDataFromExcel("actor", 5, 1);
		System.out.println(val2);
		
	}

}
