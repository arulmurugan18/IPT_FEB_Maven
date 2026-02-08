package com.utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


public class ReadExcelData {

	public static String getParticularRowData(int rowValue,int columnValue) {	

		String data= null;
		try {

			File file = new File("D:\\Automation Testing\\IPT\\day11\\DataDriven_IPT.xlsx");
			Workbook book = new XSSFWorkbook(file); 
			Sheet sheet = book.getSheet("Youtube");
			Row row = sheet.getRow(rowValue);
			Cell cell = row.getCell(columnValue);
			
			
//			String data = cell.getStringCellValue()
//			System.out.println(data);
			
			//Format every cell into string
			DataFormatter dataFormat = new DataFormatter();
			data = dataFormat.formatCellValue(cell);
				
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return data;
	}


	public static String getAllData(){
		String data = null;
	
	try {
		File file = new File("D:\\\\Automation Testing\\\\IPT\\\\day11\\\\DataDriven_IPT.xlsx");
		Workbook book = new XSSFWorkbook(file);
		//Sheet sheet = book.getSheet("Sheet1");
		
		Sheet sheet = book.getSheet("Youtube");
		int lastRowCount = sheet.getLastRowNum();
		System.out.println("No of Rows: "+lastRowCount);
		
		short lastCellCount = sheet.getRow(0).getLastCellNum();
		System.out.println("No of Columns: "+lastCellCount);
		
		for (int i = 0; i <= lastRowCount; i++) {
			Row row = sheet.getRow(i);
			for (int j = 0; j < lastCellCount; j++) {
				Cell cell = row.getCell(j);
				DataFormatter dataFormat = new DataFormatter();
				data = dataFormat.formatCellValue(cell);
				System.out.println(data);
			} 
		}
		
	} catch (Exception e) {
		e.printStackTrace();
	}
	return data;
}
	
	public static void writeData() {
		
		try {
			
			File file = new File("D:\\\\Automation Testing\\\\IPT\\\\day11\\\\DataDriven_IPT.xlsx");
			FileInputStream fileInput = new FileInputStream(file);
		    Workbook book = new XSSFWorkbook(fileInput);
		 //   book.createSheet("Youtube").createRow(1).createCell(2).setCellValue("Java");
//    book.createSheet("Zerodefectsquad").createRow(0).createCell(0).setCellValue("Arulvk");
		 //   book.getSheet("Zerodefectsquad").createRow(1).createCell(0).setCellValue("Sandhosh");
		    FileOutputStream fileoutput = new FileOutputStream(file);
		    book.write(fileoutput);
		    System.out.println("--Created successfully--");
		} catch (Exception e) {
			
		}
	}
	public static void main(String[] args) {
		//getAllData();
		//writeData();
	}
	}

