//package utils;
//
//import org.apache.poi.xssf.usermodel.*;
//import java.io.FileInputStream;
//import java.io.InputStream;
//
//public class ExcelUtils {
//
//    public static Object[][] getExcelData(String sheetName){
//    	Object[][] data = null;
//    	
//    	try {
//    		InputStream input = 
//    				ExcelUtils.class
//    				          .getClassLoader()
//    				          .getResourceAsStream("testdata.xlsx");
//    		
//    		XSSFWorkbook workbook = new XSSFWorkbook(input);
//    		XSSFSheet sheet = workbook.getSheet(sheetName);
//    		
//    		int rows = sheet.getLastRowNum();
//    		int cols = sheet.getRow(0).getLastCellNum();
//    		
//    		data = new Object[rows][cols];
//    		
//    		for(int i =1;i<=rows;i++) {
//    			for(int j = 0;j<cols;j++) {
//    				data[i-1][j] = sheet.getRow(i).getCell(j).toString();
//    			}
//    		}
//    		workbook.close();
//    		
//    	}catch(Exception e) {
//    		e.printStackTrace();
//    		
//    	}
//    	
//    	return data;
//    }
//    		
//  }


// -----------------------------------------------------------

package utils;

import org.apache.poi.ss.usermodel.*;
import java.io.FileInputStream;

public class ExcelUtils {

    public static Object[][] getData(String sheetName) {

        Object[][] data = null;

        try {
            FileInputStream fis =
                new FileInputStream("test-data/testData.xlsx\"");

            Workbook wb = WorkbookFactory.create(fis);
            Sheet sheet = wb.getSheet(sheetName);

            int rows = sheet.getPhysicalNumberOfRows();
            int cols = sheet.getRow(0).getPhysicalNumberOfCells();

            data = new Object[rows - 1][cols];

            for (int i = 1; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    data[i - 1][j] =
                            sheet.getRow(i).getCell(j).toString();
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return data;
    }
}


