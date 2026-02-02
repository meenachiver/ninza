package product;

import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import config.BaseClass;
import pom.AddProductPage;
import pom.HomePage;

public class CreateProductTest extends BaseClass
{
	@Test
	
public void createProductWithMandatoryDetails() throws EncryptedDocumentException, IOException
{
	
	String PRODUCT = elib.toReadDataFromExcel("product", 1, 0);
	String CATEGORY = elib.toReadDataFromExcel("product", 1, 1);
	String QUANTITY = elib.toReadDataFromExcel("product", 1, 2);
	String PRICE = elib.toReadDataFromExcel("product", 1, 3);
	String VENDOR = elib.toReadDataFromExcel("product", 1, 4);
	
	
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
}
}
