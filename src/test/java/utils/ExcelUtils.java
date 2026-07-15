package utils;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {
	static String filePath = "C:\\Users\\abhay\\eclipse-workspace\\HexaClothes\\src\\main\\resources\\TestData1.xlsx";

	
	public static String getCellData(int row, int col) throws IOException {
		FileInputStream fis = new FileInputStream(filePath);
	XSSFWorkbook wb = new XSSFWorkbook(fis);
	XSSFSheet sheet =wb.getSheet("LoginPage");//read data from excel 
	
    if(sheet == null) {
		throw new RuntimeException("Sheet not found");
		
	}
		
	if(sheet.getRow(row)== null) {
		throw new RuntimeException("Row not found");
	}
	String data = sheet.getRow(row).getCell(col).getStringCellValue();
	wb.close();
	return data;
	}
	//code written to excel
	public static void setCellData(int row,int clo,String value) throws Exception {
		FileInputStream fis= new FileInputStream(filePath);
		XSSFWorkbook wb = new XSSFWorkbook(fis);
		XSSFSheet sheet =wb.getSheet("LoginPage");
		sheet.getRow(row).createCell(clo).setCellValue(value);
		FileOutputStream fos = new FileOutputStream(filePath);
		wb.write(fos);
		wb.close();
		fos.close();
	}
}
