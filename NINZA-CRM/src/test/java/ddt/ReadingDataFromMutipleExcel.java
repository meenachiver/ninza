package ddt;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadingDataFromMutipleExcel {

	public static void main(String[] args) throws IOException
	{
		FileInputStream fis = new FileInputStream("./src\\test\\resources\\ASE38.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		 Sheet sh = wb.getSheet("Sheet2");
		 int rowcount = sh.getLastRowNum();
		 for(int i=1; i<=rowcount;i++)
		 {
			String id = sh.getRow(i).getCell(0).getStringCellValue();
			String testcase = sh.getRow(i).getCell(1).getStringCellValue();
			String role = sh.getRow(i).getCell(2).getStringCellValue();
			System.out.println(id + " " +" " + testcase + " " +role);
		 }
	}

}
