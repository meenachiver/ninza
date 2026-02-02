package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateCampaignPage 
{
public CreateCampaignPage(WebDriver driver)
{
	PageFactory.initElements(driver, this);
}
@FindBy(name = "campaignName")
private WebElement CAMPAIGNNAMEWE;

@FindBy(name = "campaignStatus")
private WebElement CAMPAIGNSTATUSWE;

@FindBy(name = "targetSize")
private WebElement TARGETSIZEWE;

@FindBy(name = "expectedCloseDate")
private WebElement EXPECTEDCLOSEDATE;

@FindBy(xpath = "//button[text()='Create Campaign']")
private WebElement CREATECAMPAIGNBUTTON;

public WebElement getCAMPAIGNNAMEWE() {
	return CAMPAIGNNAMEWE;
}

public WebElement getCAMPAIGNSTATUSWE() {
	return CAMPAIGNSTATUSWE;
}

public WebElement getTARGETSIZEWE() {
	return TARGETSIZEWE;
}

public WebElement getEXPECTEDCLOSEDATE() {
	return EXPECTEDCLOSEDATE;
}

public WebElement getCREATECAMPAIGNBUTTON() {
	return CREATECAMPAIGNBUTTON;
}
}

