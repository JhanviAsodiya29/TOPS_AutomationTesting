package careercenter;

import java.io.IOException;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtil {

	    public static void main(String[] args) throws IOException {

	        String[][] data = readExcel(
	                "C:\\Users\\JHANVI\\Documents\\CareerCenterData.xlsx",
	                "Sheet1");

	        System.out.println(data[0][0]);
	        System.out.println(data[0][1]);
	    }

	    public static String[][] readExcel(String filepath, String sheetname) throws IOException {

	        Workbook book = new XSSFWorkbook(filepath);

	        Sheet sheet = book.getSheet(sheetname);

	        Row row = sheet.getRow(1);

	        Cell username = row.getCell(0);
	        Cell password = row.getCell(1);

	        String[][] data = new String[1][2];

	        data[0][0] = String.valueOf((long) username.getNumericCellValue());
	        data[0][1] = String.valueOf((long) password.getNumericCellValue());

	        book.close();

	        return data;
	    }
	}
