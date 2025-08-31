package com.tutorialsninja.qa.utils;

import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.text.SimpleDateFormat;

import java.util.Date;



public class Utilities {

    public static String getCurrentTimestamp() {
        SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMddHHmmss");
        Date date = new Date();
        return formatter.format(date);
    }

    public static String generateTimestampEmail() {
        return "Nithish54" + getCurrentTimestamp() + "@gmail.com";
    }
    

    // Single reusable method: reads and prints entire Excel data
    public static Object[][] readExcelData(String sheetname) {
        Object[][] data = null;

        // Excel file path is inside the method now
        String filePath = System.getProperty("user.dir") 
                + "\\src\\main\\java\\com\\tutorialsninja\\qa\\testdata\\TutorialsNinjaTestData.xlsx";

        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheet(sheetname);
            DataFormatter formatter = new DataFormatter();

            if (sheet == null) {
                throw new RuntimeException("Sheet '" + sheetname + "' not found in Excel file!");
            }

            int rows = sheet.getLastRowNum();               // last row index
            int cols = sheet.getRow(0).getLastCellNum();    // number of columns in first row

            data = new Object[rows][cols]; // skip header row

            for (int i = 1; i <= rows; i++) { // start from row 1
                Row row = sheet.getRow(i);
                for (int j = 0; j < cols; j++) {
                    String value = formatter.formatCellValue(row.getCell(j));
                    data[i - 1][j] = value;
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return data;
    }
}