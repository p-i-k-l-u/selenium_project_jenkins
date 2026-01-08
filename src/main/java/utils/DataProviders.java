package utils;

import org.testng.annotations.DataProvider;

public class DataProviders {
	
//	@DataProvider(name = "loginData")
//	public static Object[][] loginData(){
//		return ExcelUtils.getExcelData("LoginData");
//	}
	
	@DataProvider
	public Object[][] loginData() {
	    return ExcelUtils.getData("Login");
	}


}
