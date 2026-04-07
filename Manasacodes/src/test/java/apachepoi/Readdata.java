package apachepoi;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Readdata {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
		FileInputStream fi= new FileInputStream("D:\\Automation_Practice\\Manasacodes\\Resource\\books_data.xlsx");
		XSSFWorkbook workbook = new XSSFWorkbook(fi);
		XSSFSheet sheet=workbook.getSheet("sheet1");
		int totalrows=sheet.getLastRowNum();
		int totalcells= sheet.getRow(0).getLastCellNum();
		System.out.println("number of row:"+totalrows);
		System.out.println("Number of cells:"+totalcells);
		for(int r=0;r<=totalrows;r++)
		{
			XSSFRow row=sheet.getRow(r);
			for(int c=0;c<totalcells;c++)
			{
				XSSFCell cell=sheet.getRow(r).getCell(c);
				System.out.println(cell.toString()+"\t");
			}
			System.out.println();
		}
		
		workbook.close();
		fi.close();
		
	}
	
}
