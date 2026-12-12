package utils;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public final class ExcelReader {

    private static final String FILE = "/testData.xlsx";

    private ExcelReader() {
    }

    /**
     * Sheet ka data TestNG DataProvider format me deta hai.
     * Row 1 header hoti hai (skip), baaki har row = ek test run. Khali rows skip hoti hain.
     */
    public static Object[][] getSheetData(String sheetName) {
        try (InputStream in = ExcelReader.class.getResourceAsStream(FILE)) {
            if (in == null) {
                throw new IllegalStateException("testData.xlsx not found in src/test/resources");
            }
            try (Workbook workbook = new XSSFWorkbook(in)) {
                Sheet sheet = workbook.getSheet(sheetName);
                if (sheet == null) {
                    throw new IllegalArgumentException("Sheet not found in testData.xlsx: " + sheetName);
                }
                DataFormatter formatter = new DataFormatter();
                int columns = sheet.getRow(0).getLastCellNum();
                List<Object[]> data = new ArrayList<>();

                for (int r = 1; r <= sheet.getLastRowNum(); r++) {
                    Row row = sheet.getRow(r);
                    if (row == null) {
                        continue;
                    }
                    Object[] values = new Object[columns];
                    boolean empty = true;
                    for (int c = 0; c < columns; c++) {
                        String value = formatter.formatCellValue(row.getCell(c)).trim();
                        values[c] = value;
                        if (!value.isEmpty()) {
                            empty = false;
                        }
                    }
                    if (!empty) {
                        data.add(values);
                    }
                }
                return data.toArray(new Object[0][]);
            }
        } catch (IOException e) {
            throw new IllegalStateException("Could not read testData.xlsx", e);
        }
    }
}

/*
 * ================= FILE INFO =================
 * FILE NAME      : ExcelReader.java
 * KIS KI HAI     : Utility / Helper file
 * KAHAN RAKHNI   : ecommerce-automation/src/test/java/utils/ExcelReader.java
 * KYA KARTI HAI  : testData.xlsx se test data padhti hai (sheet ka naam do, data mil jata hai)
 * NOTE           : Apache POI library pom.xml me already hai. Isme koi change nahi karna.
 */
