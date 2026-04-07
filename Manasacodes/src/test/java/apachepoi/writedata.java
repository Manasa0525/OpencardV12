package apachepoi;

import java.io.FileOutputStream;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class writedata {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
		FileOutputStream fo= new FileOutputStream("D:\\Automation_Practice\\Manasacodes\\Resource\\manu.xlsx");
		XSSFWorkbook wb = new XSSFWorkbook();
		XSSFSheet sheet = wb.createSheet("Test");
		XSSFRow row1 =sheet.createRow(0);
		row1.createCell(0).setCellValue("Manasa");
		row1.createCell(1).setCellValue("Test");
		XSSFRow row2 =sheet.createRow(1);
		row2.createCell(0).setCellValue("Manasa");
		row2.createCell(1).setCellValue("Test");
		wb.write(fo);
		wb.close();
		fo.close();
		System.out.println("file created");
	}

}
