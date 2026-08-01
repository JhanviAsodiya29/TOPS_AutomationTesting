package careercenter;

import java.io.IOException;

import org.apache.poi.ss.formula.functions.Rows;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtil_WholeFile {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		String[][] data = readExcel(
                "C:\\Users\\JHANVI\\Documents\\CareerCenterData.xlsx",
                "Sheet1");
	}
	    
	public static String[][] readExcel(String filepath, String sheetname) throws IOException {

	    Workbook book = new XSSFWorkbook(filepath);

	    Sheet sheet = book.getSheet(sheetname);

	    int noOfRows = sheet.getPhysicalNumberOfRows();
	    int noOfCols = sheet.getRow(0).getPhysicalNumberOfCells();

	    String[][] data = new String[noOfRows - 1][noOfCols];

	    for (int i = 1; i < noOfRows; i++) {

	        Row row = sheet.getRow(i);

	        for (int j = 0; j < noOfCols; j++) {

	            Cell cell = row.getCell(j);

	            data[i - 1][j] = String.valueOf(cell.getStringCellValue());
	        }
	    }

	    book.close();

	    return data;
	}
	

}
