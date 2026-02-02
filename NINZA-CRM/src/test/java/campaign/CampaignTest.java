package campaign;

import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import config.BaseClass;
import pom.CreateCampaignPage;
import pom.HomePage;

public class CampaignTest extends BaseClass
{
	@Test(groups = "smoke")
public void createCampaignWithMandatoryFieldTest() throws EncryptedDocumentException,IOException
{
		String CAMPAIGNNAME = elib.toReadDataFromExcel("campaign", 1, 0);
		String TARGETSIZE = elib.toReadDataFromExcel("campaign", 1, 1);
		HomePage hp = new HomePage(driver);
		hp.getCREATECAMPAIGNWE().click();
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
}
	@Test
	public void createCampaignWithStatusTest() throws EncryptedDocumentException, IOException
	{
		String CAMPAIGNNAME = elib.toReadDataFromExcel("campaign", 1, 0);
		String TARGETSIZE = elib.toReadDataFromExcel("campaign", 1, 1);
		String STATUS = elib.toReadDataFromExcel("campaign", 1, 2);
	    HomePage hp = new HomePage(driver);
	    hp.getCREATECAMPAIGNWE().click();
		CreateCampaignPage ccp = new CreateCampaignPage(driver);
		ccp.getCAMPAIGNNAMEWE().sendKeys(CAMPAIGNNAME+ulib.randomalphabet());
		ccp.getCAMPAIGNSTATUSWE();
		WebElement size = ccp.getTARGETSIZEWE();
		size.clear();
		size.sendKeys(TARGETSIZE);
		ccp.getCREATECAMPAIGNBUTTON().click();
		WebElement tosmsg = hp.getTOSTMSG();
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
	}
	@Test(groups = "smoke")
public void createCampaignWithExpectedDateTest() throws EncryptedDocumentException, IOException
{
	String CAMPAIGNNAME = elib.toReadDataFromExcel("campaign", 1, 0);
	String TARGETSIZE = elib.toReadDataFromExcel("campaign", 1, 1);
   HomePage hp = new HomePage(driver);
   hp.getCREATECAMPAIGNWE().click();
	CreateCampaignPage ccp = new CreateCampaignPage(driver);
	ccp.getCAMPAIGNNAMEWE().sendKeys(CAMPAIGNNAME+ulib.randomalphabet());
	WebElement ts = ccp.getTARGETSIZEWE();
	ts.clear();
	ts.sendKeys(TARGETSIZE);
    ccp.getEXPECTEDCLOSEDATE();
	ccp.getCREATECAMPAIGNBUTTON().click();
	WebElement tosmsg = hp.getTOSTMSG();
	wlib.explicitwait(driver, tosmsg);
	String msg = tosmsg.getText();
	if(msg.contains(TARGETSIZE))
	{
		System.out.println("Campaign is created with targetsize");
	}
	else
	{
		System.out.println("Campaign name is not created with targetsize");
	}
}


}

