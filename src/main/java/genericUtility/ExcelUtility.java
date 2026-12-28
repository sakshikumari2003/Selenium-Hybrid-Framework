package genericUtility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

/**
 * This is an utility class which store the functionality for Excel file 
 * @author sakshi
 * @version 26.12.03
 */
public class ExcelUtility {

	/**
	 * this is genric method to fetch data from excel file
	 * @param sheetName
	 * @param rowIndex
	 * @param cellIndex
	 * @return
	 * @throws EncryptedDocumentException
	 * @throws IOException
	 */
public String getDataFromExcel(String sheetName,int rowIndex,int cellIndex) throws EncryptedDocumentException, IOException {
	FileInputStream fis=new FileInputStream(IPathUtility.excelPath);
	Workbook wb=WorkbookFactory.create(fis);
	Cell c=wb.getSheet(sheetName).getRow(rowIndex).getCell(cellIndex);
	DataFormatter df=new DataFormatter();
	String value=df.formatCellValue(c);
	return value;
}

/**
 * This is a generic method to write data to excel file
 * @param sheetName
 * @param rowIndex
 * @param cellIndex
 * @param value
 * @return 
 * @throws EncryptedDocumentException
 * @throws IOException
 */
public void writeDataToExcel(String sheetName,int rowIndex,int cellIndex,String value) throws EncryptedDocumentException, IOException {
	FileInputStream fis=new FileInputStream(IPathUtility.excelPath);
	Workbook wb=WorkbookFactory.create(fis);
	Sheet sh=wb.getSheet(sheetName);
	Row r=sh.getRow(rowIndex);
	Cell c=r.createCell(cellIndex);
	c.setCellValue(value);
	FileOutputStream fos=new FileOutputStream(IPathUtility.excelPath);
	wb.write(fos);
	
}
}
