package implementationOfPropertyFileAndExcel;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MultipleData {

	public static void main(String[] args) throws IOException 
	{
		Random random = new Random();
		char upper = (char)('A' +random.nextInt(26));
		char lower = (char)(upper+32);
		String alphabet = "" +upper+lower;
		//property file
		FileInputStream fis = new FileInputStream("./src\\test\\resources\\Commondata.properties");
		Properties prop = new Properties();
		prop.load(fis);
		String BROWSER = prop.getProperty("browser");
		String URL = prop.getProperty("url");
		String USERNAME = prop.getProperty("username");
		String PASSWORD = prop.getProperty("password");
		
		FileInputStream fis1 = new FileInputStream("./src\\test\\resources\\ASE38.xlsx");
		Workbook wb = WorkbookFactory.create(fis1);
		Sheet sh = wb.getSheet("data");
		String PRODUCT = sh.getRow(1).getCell(0).getStringCellValue();		
		String CATEGORY = sh.getRow(1).getCell(1).getStringCellValue();
		String QUANTITY = sh.getRow(1).getCell(2).getStringCellValue();
		String PRICE = sh.getRow(1).getCell(3).getStringCellValue();
		String VENDOR = sh.getRow(1).getCell(4).getStringCellValue();
		
//		String PRODUCT = sh.getRow(2).getCell(0).getStringCellValue();		
//		String CATEGORY = sh.getRow(1).getCell(1).getStringCellValue();
//		String QUANTITY = sh.getRow(1).getCell(2).getStringCellValue();
//		String PRICE = sh.getRow(1).getCell(3).getStringCellValue();
//		String VENDOR = sh.getRow(1).getCell(4).getStringCellValue();
//		
		
		ChromeOptions settings = new ChromeOptions(); 
		Map<String, Object> prefs = new HashMap<>();
		prefs.put("profile.password_manager_leak_detection", false);
		settings.setExperimentalOption("prefs", prefs);
//		WebDriver driver = new ChromeDriver(settings);
		WebDriver driver = null;
		if(BROWSER.equals("chrome"))
		{
			driver = new ChromeDriver(settings);
		}
		else if(BROWSER.equals("firefox"))
		{
			driver = new FirefoxDriver();
		}

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(URL);
		driver.findElement(By.id("username")).sendKeys(USERNAME);
		driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
		driver.findElement(By.xpath("//a[text()='Products']")).click();
		driver.findElement(By.xpath("//span[text()='Add Product']")).click();
		driver.findElement(By.name("productName")).sendKeys(PRODUCT+alphabet);
		WebElement dropdown = driver.findElement(By.name("productCategory"));
		Select select = new Select(dropdown);
		select.selectByVisibleText(CATEGORY);
		WebElement quantity = driver.findElement(By.name("quantity"));
		quantity.clear();
		quantity.sendKeys(QUANTITY);
		WebElement price = driver.findElement(By.name("price"));
		price.clear();
		price.sendKeys(PRICE);
		WebElement vendor = driver.findElement(By.name("vendorId"));
		Select select1 = new Select(vendor);
		select1.selectByVisibleText(VENDOR);
		driver.findElement(By.xpath("//button[text()='Add']")).click();
		WebElement tosmsg = driver.findElement(By.xpath("//div[@role='alert']"));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(tosmsg));
		String text = tosmsg.getText();
		if(text.contains(PRODUCT))
		{
		System.out.println("data is created");
		}
		else
		{
			System.out.println("data is not created");
		}
		WebElement icon = driver.findElement(By.xpath("//div[@class='user-icon']"));
		Actions action = new Actions(driver);
		action.moveToElement(icon).click().perform();
		driver.findElement(By.xpath("//div[text()='Logout ']")).click();
		driver.close();
	}

}
