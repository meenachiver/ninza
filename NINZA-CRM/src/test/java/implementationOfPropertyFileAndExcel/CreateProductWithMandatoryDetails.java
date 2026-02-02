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

import genericUtility.ExcelUtility;
import genericUtility.JavaUtility;
import genericUtility.PropertyUtility;
import genericUtility.WebdriverUtility;

public class CreateProductWithMandatoryDetails {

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
		
		ExcelUtility elib = new ExcelUtility();
		String PRODUCT = elib.toReadDataFromExcel("product", 1, 0);
		String CATEGORY = elib.toReadDataFromExcel("product", 1, 1);
		String QUANTITY = elib.toReadDataFromExcel("product", 1, 2);
		String PRICE = elib.toReadDataFromExcel("product", 1, 3);
		String VENDOR = elib.toReadDataFromExcel("product", 1, 4);
		
		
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
		driver.findElement(By.xpath("//a[text()='Products']")).click();
		driver.findElement(By.xpath("//span[text()='Add Product']")).click();
		driver.findElement(By.name("productName")).sendKeys(PRODUCT+ulib.randomalphabet());
		WebElement dropdown = driver.findElement(By.name("productCategory"));
//		Select select = new Select(dropdown);
//		select.selectByVisibleText(CATEGORY);
		wlib.selectByVisibleText(CATEGORY, dropdown);
		WebElement quantity = driver.findElement(By.name("quantity"));
		quantity.clear();
		quantity.sendKeys(QUANTITY);
		WebElement price = driver.findElement(By.name("price"));
		price.clear();
		price.sendKeys(PRICE);
		WebElement vendor = driver.findElement(By.name("vendorId"));
//		Select select1 = new Select(vendor);
//		select1.selectByVisibleText(VENDOR);
		wlib.selectByVisibleText(VENDOR, vendor);
		driver.findElement(By.xpath("//button[text()='Add']")).click();
		WebElement tosmsg = driver.findElement(By.xpath("//div[@role='alert']"));
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		wait.until(ExpectedConditions.visibilityOf(tosmsg));
		wlib.explicitwait(driver, tosmsg);
		String text = tosmsg.getText();
		if(text.contains(PRODUCT))
		{
		System.out.println("Product is created");
		}
		else
		{
			System.out.println("Product is not created");
		}
		WebElement icon = driver.findElement(By.xpath("//div[@class='user-icon']"));
//		Actions action = new Actions(driver);
//		action.moveToElement(icon).click().perform();
		wlib.clickOnElement(driver, icon);
		driver.findElement(By.xpath("//div[text()='Logout ']")).click();
		driver.close();
	}
	

}
