package api.utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility {

	public static Object[][] getCellData(String filepath, String sheetName) throws IOException {
		
		File file =    new File(filepath);
		FileInputStream inputStream = new FileInputStream(file);
		XSSFWorkbook wb=new XSSFWorkbook(inputStream);
		XSSFSheet sheet=wb.getSheet(sheetName);
		int rowCount=sheet.getPhysicalNumberOfRows();
		int cellcount=sheet.getRow(1).getLastCellNum();
		Object[][] data = new Object[rowCount-1][cellcount]; // To ignore the header row
        
        for (int i = 1; i < rowCount; i++) { // Start from 1 to skip the header row
            for (int j = 0; j < cellcount; j++) {
                data[i-1][j] = sheet.getRow(i).getCell(j).toString();
            }
        }
        wb.close();
        return data;
	}
	
	public static String[] getOneCellData(String filepath, String sheetName, int cellNum) throws IOException {
		File file =    new File(filepath);
		FileInputStream inputStream = new FileInputStream(file);
		XSSFWorkbook wb=new XSSFWorkbook(inputStream);
		XSSFSheet sheet=wb.getSheet(sheetName);
		int rowCount=sheet.getPhysicalNumberOfRows();
		String[] data = new String[rowCount-1];
		for(int i =1; i< rowCount;i++) {
			data[i-1]=sheet.getRow(i).getCell(cellNum).toString();
		}
		wb.close();
		return data;
	
	}

}
