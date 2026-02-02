package implementationOfPropertyFileAndExcel;

	
	import java.io.IOException;
	import java.util.HashMap;
	import java.util.Map;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.chrome.ChromeOptions;
	import org.openqa.selenium.firefox.FirefoxDriver;
	import genericUtility.ExcelUtility;
	import genericUtility.JavaUtility;
	import genericUtility.PropertyUtility;
	import genericUtility.WebdriverUtility;
    import pom.AddProductPage;
    import pom.HomePage;
    import pom.LoginPage;

	public class CreatingProductWithMandatoryDetailsPom 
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
			String PRODUCT = elib.toReadDataFromExcel("product", 1, 0);
			String CATEGORY = elib.toReadDataFromExcel("product", 1, 1);
			String QUANTITY = elib.toReadDataFromExcel("product", 1, 2);
			String PRICE = elib.toReadDataFromExcel("product", 1, 3);
			String VENDOR = elib.toReadDataFromExcel("product", 1, 4);
			
			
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

		     LoginPage lp = new LoginPage(driver);
		     lp.getUN().sendKeys(USERNAME);
		     lp.getPWD().sendKeys(PASSWORD);
		     lp.getLOGIN().click();
		     
			
			HomePage hp = new HomePage(driver);
			hp.getPRODUCTWE().click();
			AddProductPage app = new AddProductPage(driver);
			app.getADDPRODUCTWE().click();
			
			app.getPRODUCTNAMEWE().sendKeys(PRODUCT+ulib.randomalphabet());			
            WebElement dropdown = app.getPRODUCTCATEGORYWE();
			wlib.selectByVisibleText(CATEGORY, dropdown);
			WebElement quantity = app.getQUANTITYWE();
			quantity.clear();
			quantity.sendKeys(QUANTITY);
			WebElement price = app.getPRICEWE();
			price.clear();
			price.sendKeys(PRICE);
			WebElement vendor = app.getVENDORID();

			wlib.selectByVisibleText(VENDOR, vendor);
			app.getADDBUTTONWE().click();
			WebElement tosmsg = hp.getTOSTMSG();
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
			WebElement icon = hp.getUSERICON();

			wlib.clickOnElement(driver, icon);
			hp.getLOGOUTWE().click();
			driver.quit();
		}
		

	}


