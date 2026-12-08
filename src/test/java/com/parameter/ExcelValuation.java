package com.parameter;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import org.apache.poi.ss.usermodel.Cell;

public class ExcelValuation {
	public static String getData(int row, int col) throws IOException {

        File file = new File("src/test/resource/Exceldata/allval.xlsx");
        FileInputStream fis = new FileInputStream(file);
        XSSFWorkbook wb = new XSSFWorkbook(fis);
        XSSFSheet sheet = wb.getSheet("Valuation");
        Cell cell = sheet.getRow(row).getCell(col);
        DataFormatter formatter = new DataFormatter();
        String value = formatter.formatCellValue(cell);
        wb.close();
        fis.close();

        return value;
    }
}
