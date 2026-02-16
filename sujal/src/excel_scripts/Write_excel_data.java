package excel_scripts;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Write_excel_data {

	public static void main(String[] args) throws IOException  {
		XSSFWorkbook book=new XSSFWorkbook();
		XSSFSheet sheet=book.createSheet("data_1");
		XSSFRow rowhead=sheet.createRow(0);
		rowhead.createCell(0).setCellValue("sr no");
		rowhead.createCell(1).setCellValue("name");
		rowhead.createCell(2).setCellValue("course");
		rowhead.createCell(3).setCellValue("contact");
		
		XSSFRow row1=sheet.createRow(1);
		row1.createCell(0).setCellValue("1");
		row1.createCell(1).setCellValue("raj");
		row1.createCell(2).setCellValue("cyber");
		row1.createCell(3).setCellValue("989898");
		
		XSSFRow row2=sheet.createRow(2);
		row2.createCell(0).setCellValue("2");
		row2.createCell(1).setCellValue("om");
		row2.createCell(2).setCellValue("hacking");
		row2.createCell(3).setCellValue("121212");
		
		FileOutputStream io= new FileOutputStream("C:\\Users\\admin\\OneDrive\\Documents\\sujal\\information.xlsx");
		book.write(io);
		book.close();
		System.out.println("done");

	}

}
