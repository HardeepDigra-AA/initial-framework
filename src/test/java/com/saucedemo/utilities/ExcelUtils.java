package com.saucedemo.utilities;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ExcelUtils {
    private static final Logger logger = LogManager.getLogger(ExcelUtils.class);

    /**
     * Reads and returns all data from a specified Excel sheet as a List of Maps.
     * Each Map represents a row with the column headers as keys.
     */
    public static List<Map<String, String>> getSheetData(String filePath, String sheetName) {
        logger.info("Reading Excel sheet '" + sheetName + "' from file: " + filePath);
        List<Map<String, String>> dataList = new ArrayList<>();

        try (FileInputStream fileInputStream = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fileInputStream)) {

            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                logger.error("Sheet '" + sheetName + "' not found in workbook!");
                return dataList;
            }

            Row headerRow = sheet.getRow(0);
            if (headerRow == null) {
                logger.warn("Sheet '" + sheetName + "' has no header row.");
                return dataList;
            }

            int colCount = headerRow.getLastCellNum();
            int rowCount = sheet.getLastRowNum();

            for (int i = 1; i <= rowCount; i++) {
                Row row = sheet.getRow(i);
                if (row == null) continue;

                Map<String, String> rowData = new HashMap<>();
                for (int j = 0; j < colCount; j++) {
                    Cell headerCell = headerRow.getCell(j);
                    Cell valueCell = row.getCell(j);

                    String headerName = (headerCell != null) ? getCellValue(headerCell) : "Header_" + j;
                    String value = (valueCell != null) ? getCellValue(valueCell) : "";

                    rowData.put(headerName, value);
                }
                dataList.add(rowData);
            }
            logger.info("Successfully read " + dataList.size() + " data rows from Excel.");
        } catch (IOException e) {
            logger.error("Error reading Excel file: " + filePath, e);
        }

        return dataList;
    }

    private static String getCellValue(Cell cell) {
        DataFormatter formatter = new DataFormatter();
        return formatter.formatCellValue(cell);
    }
}
