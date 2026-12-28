package practice;

import java.io.FileInputStream;
import java.io.IOException;
import java.lang.classfile.instruction.TableSwitchInstruction;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import genericUtility.ExcelUtility;

public class DemoAppFetchinDataExcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
//		FileInputStream fis=new FileInputStream("C:\\Users\\saksh\\OneDrive\\Documents\\testdata.xlsx");
//		Workbook wb=WorkbookFactory.create(fis);
//		Cell cU=wb.getSheet("registion").getRow(0).getCell(1);
//		DataFormatter df=new DataFormatter();
//		String url=df.formatCellValue(cU);
//		
//		Cell cN=wb.getSheet("registion").getRow(1).getCell(1);
//		String uN=df.formatCellValue(cN);
//		
//		Cell cE=wb.getSheet("registion").getRow(2).getCell(1);
//		String email=df.formatCellValue(cE);
//		
//		Cell cP=wb.getSheet("registion").getRow(3).getCell(1);
//		String pwd=df.formatCellValue(cP);
		
//		using Method fetching data
		String sheet="registion";
		ExcelUtility eUtility=new ExcelUtility();
		String url=eUtility.getDataFromExcel(sheet, 0, 1);
		String name=eUtility.getDataFromExcel(sheet, 1, 1);
		String email=eUtility.getDataFromExcel(sheet, 2, 1);
		String password=eUtility.getDataFromExcel(sheet, 3, 1);
		
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.manage().window().maximize();
		driver.get(url);
		
//		access one by one every element
		
//		driver.findElement(By.id("name")).sendKeys(uN);
//		driver.findElement(By.id("email")).sendKeys(email);
//		driver.findElement(By.id("password")).sendKeys(pwd);
//		driver.findElement(By.xpath("//button")).click();
		
//		access using keys enum;
		driver.findElement(By.id("name")).sendKeys(name,Keys.TAB,email,Keys.TAB,password,Keys.ENTER);
	}

}
