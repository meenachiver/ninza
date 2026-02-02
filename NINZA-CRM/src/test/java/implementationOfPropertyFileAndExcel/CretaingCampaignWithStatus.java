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
import org.openqa.selenium.support.ui.WebDriverWait;

import genericUtility.ExcelUtility;
import genericUtility.JavaUtility;
import genericUtility.PropertyUtility;
import genericUtility.WebdriverUtility;

public class CretaingCampaignWithStatus {

	public static void main(String[] args) throws IOException
	{
		//random
//		Random random = new Random();
//		char upper = (char)('A' +random.nextInt(26));
//		char lower = (char)(upper+32);
//		String alphabet = "" +upper+lower;
		JavaUtility ulib = new JavaUtility();
		WebdriverUtility wlib = new WebdriverUtility();
		//property file
		PropertyUtility plib = new PropertyUtility();
		String BROWSER = plib.toReadDataFromPropertyFile("browser");
		String URL = plib.toReadDataFromPropertyFile("url");
		String USERNAME = plib.toReadDataFromPropertyFile("username");
		String PASSWORD = plib.toReadDataFromPropertyFile("password");
		
//		FileInputStream fis1 = new FileInputStream("./src\\test\\resources\\ASE38.xlsx");
//		Workbook wb = WorkbookFactory.create(fis1);
//		Sheet sh = wb.getSheet("campaign");
//		String CAMPAIGNNAME = sh.getRow(1).getCell(0).getStringCellValue();		
//		String TARGETSIZE = sh.getRow(1).getCell(1).getStringCellValue();
//		String STATUS = sh.getRow(1).getCell(2).getStringCellValue();
		ExcelUtility elib = new ExcelUtility();
		String CAMPAIGNNAME = elib.toReadDataFromExcel("campaign", 1, 0);
		String TARGETSIZE = elib.toReadDataFromExcel("campaign", 1, 1);
		String STATUS = elib.toReadDataFromExcel("campaign", 1, 2);
		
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
	
		
//		driver.manage().window().maximize();
		wlib.maximize(driver);
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		wlib.implicitwait(driver);
		driver.get(URL);
		driver.findElement(By.id("username")).sendKeys(USERNAME);
		driver.findElement(By.id("inputPassword")).sendKeys(PASSWORD);
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
		driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
		driver.findElement(By.name("campaignName")).sendKeys(CAMPAIGNNAME+ulib.randomalphabet());
		driver.findElement(By.name("campaignStatus")).sendKeys(STATUS);
		WebElement size = driver.findElement(By.name("targetSize"));
		size.clear();
		size.sendKeys(TARGETSIZE);
		driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
		WebElement tosmsg = driver.findElement(By.xpath("//div[@role='alert']"));
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		wait.until(ExpectedConditions.visibilityOf(tosmsg));
		wlib.explicitwait(driver, tosmsg);
		String text = tosmsg.getText();
		if(text.contains(CAMPAIGNNAME))
		{
			System.out.println("Campaign status is created");
		}
		else
		{
			System.out.println("Campaign not created");
		}
		WebElement icon = driver.findElement(By.xpath("//div[@class='user-icon']"));
//		Actions act = new Actions(driver);
//		act.moveToElement(icon).click().perform();
		wlib.clickOnElement(driver, icon);
		driver.findElement(By.xpath("//div[text()='Logout ']")).click();
		driver.close();

		}

}
