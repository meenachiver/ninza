package testng;

import java.awt.RenderingHints.Key;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.concurrent.ConcurrentHashMap.KeySetView;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderFlipkart
{	
	@DataProvider
	public Object[][] dpf() throws EncryptedDocumentException,IOException 
	{
		FileInputStream fis = new FileInputStream("./src\\test\\resources\\ASE38.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Sheet4");
		int count = sh.getLastRowNum();
		Object[][] obj = new Object[count][2];
		for(int i=0;i<count;i++)
		{
			obj[i][0] = sh.getRow(i+1).getCell(0).getStringCellValue();
			obj[i][1] = sh.getRow(i+1).getCell(1).getStringCellValue();
			
			}
		return obj;
		
	}
	@Test(dataProvider = "dpf")
	public void demo(String mobilename, String iphoneversion)throws InterruptedException
	{
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://www.flipkart.com");
	driver.findElement(By.name("q")).sendKeys(mobilename+Keys.ENTER);
	String price = driver.findElement(By.xpath("//div[contains(text(), 'Apple iPhone 16')]/ancestor::div[contains(@class,'col')]//div[contains(text(),'₹')]")).getText();
	System.out.println(price);
	driver.findElement(By.name("q")).sendKeys(mobilename+Keys.ENTER);
	String text = driver.findElement(By.xpath("//div[contains(text(),'Apple iPhone 17')]")).getText();
    System.out.println(text);
	
	
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}