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
import org.junit.Assert;


public class ReadExcelData {
	
public static String readParticularData(int rowNum, int colNum ) {
		String data = null;
		try {
			
			File file = new File("E:\\automation course\\DataDriven_IPT.xlsx");
			Workbook book = new XSSFWorkbook(file);
			Sheet sheet = book.getSheet("Sheet1");
			Row row = sheet.getRow(rowNum);
			Cell cell = row.getCell(colNum);
			
			DataFormatter dataformat = new DataFormatter();
			data = dataformat.formatCellValue(cell);
			
			
		    }catch(Exception e)
			{
			Assert.fail();
			}
		System.out.println("read done");
		return data;
	}
		
//	public static void readParticularData()
//	{
//		try {
//			
//		File file = new File("E:\\automation course\\DataDriven_IPT.xlsx");
//		Workbook book = new XSSFWorkbook(file);
//		Sheet sheet = book.getSheet("Sheet1");
//		Row row = sheet.getRow(3);
//		Cell cell = row.getCell(1);
//		
//		
//		//String data = cell.getStringCellValue();
//		DataFormatter dataformat = new DataFormatter();
//		String data = dataformat.formatCellValue(cell);
//		System.out.print(data);
//		
//	    }catch(Exception e)
//		{
//		Assert.fail();
//		}
//	}
//	
//	public static void writeData() {
//		
//		try {
//			
//		File file = new File("E:\\automation course\\DataDriven_IPT.xlsx");
//		FileInputStream fileInput = new FileInputStream(file);
//		Workbook book = new XSSFWorkbook(fileInput);
//		//book.createSheet("IPT2025DEC").createRow(1).createCell(0).setCellValue("Names");
//		book.getSheet("IPT2025DEC").createRow(0).createCell(0).setCellValue("Rollno");
//		book.getSheet("IPT2025DEC").createRow(0).createCell(1).setCellValue("Names");
//		book.getSheet("IPT2025DEC").createRow(0).createCell(1).setCellValue("Class");
//		FileOutputStream fileOutput = new FileOutputStream(file);
//		book.write(fileOutput);
//		book.close();
//		System.out.print("done import");
//		
//		} 
//		
//		catch (Exception e) {
//			e.printStackTrace();
//		}
//	}

	
}