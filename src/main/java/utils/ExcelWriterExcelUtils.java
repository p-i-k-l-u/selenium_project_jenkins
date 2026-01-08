//package utils;
//import org.apache.poi.ss.usermodel.*;
//import org.apache.poi.xssf.usermodel.XSSFWorkbook;
//
//import java.io.*;
//
//public class ExcelWriterExcelUtils {
//
//    private static final String FILE_PATH = "testData.xlsx";
//    private static final String SHEET_NAME = "Results";
//
//    public static synchronized void writeResult(String testName, String status) {
//
//        File file = new File(FILE_PATH);
//        Workbook workbook;
//        Sheet sheet;
//
//        try {
//            if (file.exists()) {
//                FileInputStream fis = new FileInputStream(file);
//                workbook = new XSSFWorkbook(fis);
//                fis.close();
//            } else {
//                workbook = new XSSFWorkbook();
//            }
//
//            sheet = workbook.getSheet(SHEET_NAME);
//            if (sheet == null) {
//                sheet = workbook.createSheet(SHEET_NAME);
//                Row header = sheet.createRow(0);
//                header.createCell(0).setCellValue("Test Name");
//                header.createCell(1).setCellValue("Status");
//            }
//
//            int lastRow = sheet.getLastRowNum();
//            Row row = sheet.createRow(lastRow + 1);
//            row.createCell(0).setCellValue(testName);
//            row.createCell(1).setCellValue(status);
//
//            FileOutputStream fos = new FileOutputStream(FILE_PATH);
//            workbook.write(fos);
//            fos.close();
//            workbook.close();
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//}

// -------------------------------------  NEW -----------------
//
//package utils;
//import org.apache.poi.ss.usermodel.*;
//import org.apache.poi.xssf.usermodel.XSSFWorkbook;
//
//import java.io.*;
//import java.nio.file.Files;
//import java.nio.file.Paths;
//
//public class ExcelWriterExcelUtils {
//
//    private static final String FILE_PATH =
//            System.getProperty("user.dir") + "/test-output/testResults.xlsx";
//    private static final String SHEET_NAME = "Results";
//
//    public static synchronized void writeResult(String testName, String status) {
//
//        Workbook workbook = null;
//        FileInputStream fis = null;
//        FileOutputStream fos = null;
//
//        try {
//            File file = new File(FILE_PATH);
//
//            if (file.exists()) {
//                fis = new FileInputStream(file);
//                workbook = new XSSFWorkbook(fis);
//            } else {
//                workbook = new XSSFWorkbook();
//            }
//
//            Sheet sheet = workbook.getSheet(SHEET_NAME);
//            if (sheet == null) {
//                sheet = workbook.createSheet(SHEET_NAME);
//                Row header = sheet.createRow(0);
//                header.createCell(0).setCellValue("Test Name");
//                header.createCell(1).setCellValue("Status");
//            }
//
//            int rowCount = sheet.getLastRowNum();
//            Row row = sheet.createRow(rowCount + 1);
//            row.createCell(0).setCellValue(testName);
//            row.createCell(1).setCellValue(status);
//
//            // Close input stream BEFORE writing
//            if (fis != null) {
//                fis.close();
//            }
//
//            fos = new FileOutputStream(file);
//            workbook.write(fos);
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        } finally {
//
//            try {
//                if (fos != null) fos.close();
//                if (workbook != null) workbook.close();
//            } catch (IOException e) {
//                e.printStackTrace();
//            }
//        }
//    }
//}
//



package utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.*;

public class ExcelWriterExcelUtils {

    private static final String FILE_PATH =
            System.getProperty("user.dir") + "/test-output/testdata.xlsx";

    private static final String SHEET_NAME = "TestData";

    public static synchronized void writeResult(String testName, String status) {

        Workbook workbook = null;
        Sheet sheet;
        File file = new File(FILE_PATH);

        try {

            file.getParentFile().mkdirs();

            if (!file.exists()) {
                workbook = new XSSFWorkbook();
                sheet = workbook.createSheet(SHEET_NAME);

                Row header = sheet.createRow(0);
                header.createCell(0).setCellValue("Test Name");
                header.createCell(1).setCellValue("Status");

            } else {
                try (FileInputStream fis = new FileInputStream(file)) {
                    workbook = new XSSFWorkbook(fis);
                }
                sheet = workbook.getSheet(SHEET_NAME);
            }

            int rowCount = sheet.getLastRowNum();
            Row row = sheet.createRow(rowCount + 1);
            row.createCell(0).setCellValue(testName);
            row.createCell(1).setCellValue(status);

            try (FileOutputStream fos = new FileOutputStream(file)) {
                workbook.write(fos);
            }

        } catch (Exception e) {
            System.err.println("❌ Could not save testdata.xlsx → " + e.getMessage());
        } finally {
            try {
                if (workbook != null) workbook.close();
            } catch (IOException ignored) {}
        }
    }
}
