package day18;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WriteDataIntoExcel {

	public static void main(String[] args) throws IOException {
		FileOutputStream file = new FileOutputStream(System.getProperty("user.dir")+"\\Test Data\\myfile.xlsx");
		
		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("Data");
		XSSFRow row1 = sheet.createRow(0);
		row1.createCell(0).setCellValue("Supriya");
		row1.createCell(1).setCellValue("Anitha");
		row1.createCell(2).setCellValue("Pavithra");
		row1.createCell(3).setCellValue("Manasa");
		
		
		XSSFRow row2 = sheet.createRow(1);
		row2.createCell(0).setCellValue("25");
		row2.createCell(1).setCellValue("25");
		row2.createCell(2).setCellValue("24");
		row2.createCell(3).setCellValue("24");
		
		workbook.write(file);
		workbook.close();
		file.close();
		
		

	}

}
