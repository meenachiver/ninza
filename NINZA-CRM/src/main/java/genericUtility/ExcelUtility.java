package genericUtility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility
{
public String toReadDataFromExcel(String sheetname,int rownum, int cellnum) throws IOException
{
	FileInputStream fis = new FileInputStream("./src\\test\\resources\\ASE38.xlsx");
	Workbook wb = WorkbookFactory.create(fis);
	String value = wb.getSheet(sheetname).getRow(rownum).getCell(cellnum).getStringCellValue();	
	return value;
}
}
