package config;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import genericUtility.ExcelUtility;
import genericUtility.JavaUtility;
import genericUtility.PropertyUtility;
import genericUtility.WebdriverUtility;
import pom.HomePage;
import pom.LoginPage;

public class BaseClass 
{
	public WebDriver driver = null;
	public JavaUtility ulib = new JavaUtility();
	public WebdriverUtility wlib = new WebdriverUtility();
	
	public PropertyUtility plib = new PropertyUtility();
	public ExcelUtility elib = new ExcelUtility();
	@BeforeSuite(groups = "smoke")
	public void beforesuite()
	{
		Reporter.log("database connectivity--beforesuite", true);
	}
	@AfterSuite(groups = "smoke")
	public void aftersuite()
	{
		Reporter.log("database connectivity--aftersuite", true);
	}
	@BeforeTest(groups = "smoke")
	public void beforetest()
	{
		Reporter.log("parallel database beforetest", true);
	}
	@AfterTest(groups = "smoke")
	public void aftertest()
	{
		Reporter.log("parallel database aftertest", true);
	}
	
	@BeforeClass(groups = "smoke")
	public void beforeclass() throws IOException
	{
		String BROWSER = plib.toReadDataFromPropertyFile("browser");
		if(BROWSER.equals("chrome"))
		{
			ChromeOptions settings = new ChromeOptions(); 
			Map<String, Object> prefs = new HashMap<>();
			prefs.put("profile.password_manager_leak_detection", false);
			settings.setExperimentalOption("prefs", prefs);
			driver = new ChromeDriver(settings);
			}
		else if(BROWSER.equals("firefox"))
		{
			driver = new FirefoxDriver();
		}

		wlib.maximize(driver);

		wlib.implicitwait(driver);
		
	}
	@AfterClass(groups = "smoke")
	public void afterclass()
	{
		driver.quit();
	}
	@BeforeMethod(groups = "smoke")
	public void beforemethod() throws IOException
	{
		String URL = plib.toReadDataFromPropertyFile("url");
		String USERNAME = plib.toReadDataFromPropertyFile("username");
		String PASSWORD = plib.toReadDataFromPropertyFile("password");
		driver.get(URL);
		//login
		LoginPage lp = new LoginPage(driver);
		lp.getUN().sendKeys(USERNAME);
		lp.getPWD().sendKeys(PASSWORD);
		lp.getLOGIN().click();
	}
	@AfterMethod(groups = "smoke")
	public void aftermethod()
	{
		HomePage hp = new HomePage(driver);
		WebElement usericon = hp.getUSERICON();
		wlib.clickOnElement(driver, usericon);
		hp.getLOGOUTWE().click();
	}
	
}
