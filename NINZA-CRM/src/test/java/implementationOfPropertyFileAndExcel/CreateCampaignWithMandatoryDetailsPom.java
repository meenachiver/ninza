package implementationOfPropertyFileAndExcel;




import java.awt.Desktop.Action;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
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
import pom.CreateCampaignPage;
import pom.HomePage;
import pom.LoginPage;

 
public class CreateCampaignWithMandatoryDetailsPom 
{
	public static void main(String[] args) throws IOException 
	{

		JavaUtility ulib = new JavaUtility();
		WebdriverUtility wlib = new WebdriverUtility();
		
		PropertyUtility plib = new PropertyUtility();
		String BROWSER = plib.toReadDataFromPropertyFile("browser");
		String URL = plib.toReadDataFromPropertyFile("url");
		String USERNAME = plib.toReadDataFromPropertyFile("username");
		String PASSWORD = plib.toReadDataFromPropertyFile("password");
		
		ExcelUtility elib = new ExcelUtility();
		String CAMPAIGNNAME = elib.toReadDataFromExcel("campaign", 1, 0);
		String TARGETSIZE = elib.toReadDataFromExcel("campaign", 1, 1);
		
		
		
		ChromeOptions settings = new ChromeOptions(); 
		Map<String, Object> prefs = new HashMap<>();
		prefs.put("profile.password_manager_leak_detection", false);
		settings.setExperimentalOption("prefs", prefs);

		WebDriver driver = null;
		if(BROWSER.equals("chrome"))
		{
			driver = new ChromeDriver(settings);
		}
		else if(BROWSER.equals("firefox"))
		{
			driver = new FirefoxDriver();
		}

		wlib.maximize(driver);

		wlib.implicitwait(driver);
		driver.get(URL);
		//login
		LoginPage lp = new LoginPage(driver);
		lp.getUN().sendKeys(USERNAME);
		lp.getPWD().sendKeys(PASSWORD);
		lp.getLOGIN().click();
		//homepage
		HomePage hp = new HomePage(driver);
		hp.getCREATECAMPAIGNWE().click();
		
		//createcampaignpage
		CreateCampaignPage ccp = new CreateCampaignPage(driver);
		ccp.getCAMPAIGNNAMEWE().sendKeys(CAMPAIGNNAME+ulib.randomalphabet());
		WebElement ts = ccp.getTARGETSIZEWE();
		ts.clear();
		ts.sendKeys(TARGETSIZE);
		ccp.getCREATECAMPAIGNBUTTON().click();
		WebElement tosmsg = hp.getTOSTMSG();

		wlib.explicitwait(driver, tosmsg);
		
		String msg = tosmsg.getText();
		if(msg.contains(CAMPAIGNNAME))
		{
			System.out.println("Campaignssss prakash is created");
		}
		else
		{
			System.out.println("Campaignss name is not created");
		}
		WebElement icon = hp.getUSERICON();

		wlib.clickOnElement(driver, icon);
		hp.getLOGOUTWE().click();
		driver.close();
	
	}



}
