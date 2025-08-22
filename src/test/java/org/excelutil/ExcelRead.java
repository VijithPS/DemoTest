package org.excelutil;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelRead {
	public static String[][] getExcelData() throws IOException {
		File f = new File("C:\\AutomationWorkspace\\com.adactinhotel.project\\src\\test\\resources\\TestData\\TestingData.xlsx");
		FileInputStream fis = new FileInputStream(f);
		Workbook book = new XSSFWorkbook(fis);
		Sheet sheet = book.getSheet("Login");
		int lastrownum = sheet.getLastRowNum();
		int physicalnumofrows = sheet.getPhysicalNumberOfRows();
		System.out.println(physicalnumofrows);
		int lastcellnumber = sheet.getRow(0).getLastCellNum();
		String data[][] = new String[lastrownum][lastcellnumber];
		for(int i=1;i<sheet.getPhysicalNumberOfRows();i++) {
			Row row = sheet.getRow(i);
			for(int j=0;j<row.getPhysicalNumberOfCells();j++) {
				Cell cell = row.getCell(j);
				DataFormatter dft =  new DataFormatter();
				String value = dft.formatCellValue(cell);
				//System.out.print(value+"  ");
				data[i-1][j] = value;
			}
			//System.out.println();
		}
		book.close();
		return data;
	}
}