package implementationOfPropertyFileAndExcel;

import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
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

public class CreateCampaignWithExpectedCloseDate {

	public static void main(String[] args) throws IOException 
	{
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
		ExcelUtility elib = new ExcelUtility();
		String CAMPAIGNNAME = elib.toReadDataFromExcel("campaign", 1, 0);
		String TARGETSIZE = elib.toReadDataFromExcel("campaign", 1, 1);
		
		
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
		WebElement ts = driver.findElement(By.name("targetSize"));
		ts.clear();
		ts.sendKeys(TARGETSIZE);
//		Date date =  new Date();
//
//		SimpleDateFormat sim = new SimpleDateFormat("dd-MM-yyyy");
//		String currentdate = sim.format(date);
//		System.out.println(currentdate);
//		Calendar cal = sim.getCalendar();
//		cal.add(cal.DAY_OF_MONTH, 15);
//		String reqdate = sim.format(cal.getTime());
		driver.findElement(By.name("expectedCloseDate")).sendKeys(""+ulib.expecteddate());
		driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
		WebElement tosmsg = driver.findElement(By.xpath("//div[@role='alert']"));
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		wait.until(ExpectedConditions.visibilityOf(tosmsg));
		wlib.explicitwait(driver, tosmsg);
		String msg = tosmsg.getText();
		if(msg.contains(TARGETSIZE))
		{
			System.out.println("Campaignssss is created with targetsize");
		}
		else
		{
			System.out.println("Campaignsss name is not created");
		}
		WebElement icon = driver.findElement(By.xpath("//div[@class='user-icon']"));
//		Actions act = new Actions(driver);
//		act.moveToElement(icon).click().perform();
		wlib.clickOnElement(driver, icon);
		driver.findElement(By.xpath("//div[text()='Logout ']")).click();
		driver.close();
	}
	

}
