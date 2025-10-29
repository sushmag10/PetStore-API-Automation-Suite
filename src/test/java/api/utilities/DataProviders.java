package api.utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {

	String file_path = "C:\\Users\\sushm\\eclipse-workspace\\PetStoreAPIAutomation\\src\\test\\resources\\PetStore_Userdata.xlsx";
	
	@DataProvider(name="Data")
	public Object[][] getAllData() throws IOException{
		
	return ExcelUtility.getCellData(file_path, "Sheet1");
		
	}
	
	@DataProvider(name="UserNames")
	public String[] getUserNames() throws IOException {
		
	return ExcelUtility.getOneCellData(file_path, "Sheet1", 1);
	
	}
}
