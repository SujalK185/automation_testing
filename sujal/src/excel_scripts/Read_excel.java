package excel_scripts;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Read_excel {

	public static void main(String[] args) throws IOException {
		FileInputStream io=new FileInputStream("C:\\Users\\admin\\OneDrive\\Documents\\sujal\\information.xlsx");
		XSSFWorkbook book=new XSSFWorkbook(io);
		XSSFSheet sheet=book.getSheet("data_1");
		int rowcount=sheet.getLastRowNum()-sheet.getFirstRowNum();
		for(int i=0;i<=rowcount;i++)
		{
			int cellcount=sheet.getRow(i).getLastCellNum();
			for(int j=0;j<cellcount;j++)
			{
				XSSFRow row=sheet.getRow(i);
				XSSFCell cell=row.getCell(j);
				switch (cell.getCellType())
				{
				case STRING:System.out.println(sheet.getRow(i).getCell(j).getStringCellValue()+" ");
				break;
				case NUMERIC:System.out.println(sheet.getRow(i).getCell(j).getNumericCellValue()+" ");
				default:
					break;
				}
				
			}
			System.out.println();
		}
		book.close();

	}

}
