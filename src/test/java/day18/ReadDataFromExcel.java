package day18;

import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadDataFromExcel {

	public static void main(String[] args) throws Throwable {
		FileInputStream file = new FileInputStream("C:\\Users\\Supriya.Challa\\Documents\\Test Data Sample.xlsx");
		XSSFWorkbook workbook = new XSSFWorkbook(file);
		XSSFSheet sheet = workbook.getSheet("Sheet1");
		int totalrows = sheet.getLastRowNum();
		int totalcells = sheet.getRow(1).getLastCellNum();
		
	//	System.out.println("The total no of rows " +totalrows );
		//System.out.println("The total no of cells in a row " +totalcells );
		
		for(int r=0;r<=totalrows;r++) {
			 XSSFRow currentRow=sheet.getRow(r);
			 
			 for(int c=0;c<totalcells;c++) {
				String currentCell= currentRow.getCell(c).toString();
				System.out.print(currentCell+"\t");
			 }
			 System.out.println();
		}
		
		workbook.close();
		file.close();
		
	}

}
