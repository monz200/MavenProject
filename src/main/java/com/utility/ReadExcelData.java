package com.utility;

import java.io.File;
import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadExcelData {
	
	public static void readParticularData() {
		try {
			File file = new File("C:\\Users\\mohanapriya\\Downloads\\DataDriven_IPT.xlsx");
			FileInputStream fis = new FileInputStream(file);
			Workbook book = new XSSFWorkbook(fis);
			Sheet sheet = book.getSheet("Sheet1");
			Row row = sheet.getRow(3);
			Cell cell =row.getCell(0);
			
			//convert the cell data type to string 
			DataFormatter dataformat = new DataFormatter();
			String data= dataformat.formatCellValue(cell);
			
			System.out.println("Cell value: "+ data);
			
			book.close();
			fis.close();
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	
	public static void getAllData() {
		try {
			File file = new File("C:\\Users\\mohanapriya\\Downloads\\DataDriven_IPT.xlsx");
			Workbook book = new XSSFWorkbook(file); // upcasting
	        Sheet sheet = book.getSheet("Sheet1");
	
	int lastRowNum = sheet.getLastRowNum();
	System.out.println("No of Rows: "+lastRowNum);
	short lastCellNum = sheet.getRow(0).getLastCellNum();
	System.out.println("No of Cells: "+lastCellNum);
	
	
	for (int i = 1; i <=lastRowNum; i++) {//Row Iteration
		Row row = sheet.getRow(i);
		
		for (int j = 0; j < lastCellNum; j++) {//Column Iteration
			Cell cell = row.getCell(j);
			
			//Convert the cell value data type into string
			DataFormatter dataFormat = new DataFormatter();
			String data = dataFormat.formatCellValue(cell);
			System.out.println(data);
		} 
	}
	
} 
  catch (Exception e) {
	e.printStackTrace();
}

}
	public static void readMultipleCellDatas() {
		try {
			File file = new File("C:\\Users\\mohanapriya\\Downloads\\DataDriven_IPT.xlsx");
			Workbook book = new XSSFWorkbook(file); // upcasting			
			Sheet sheet = book.getSheet("Sheet1");			
			Row row = sheet.getRow(3);
						
			short noofColumns = row.getLastCellNum();
			System.out.println("No of Column: "+noofColumns);
			
			
				for (int i = 0; i < row.getLastCellNum(); i++) {
					Cell cell = row.getCell(i);
					//Convert the cell value datatype into string
					DataFormatter dataFormat = new DataFormatter();
					String data = dataFormat.formatCellValue(cell);
					System.out.println(data);
				}
			
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
	}
	public static void main(String[] args) {
		readParticularData();
		readMultipleCellDatas();
		getAllData();
	}
}
