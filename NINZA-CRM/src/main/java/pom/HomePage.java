package pom;

import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage
{
	public HomePage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
@FindBy(linkText = "Products")
private WebElement PRODUCTWE;

@FindBy(xpath = "//span[text()='Create Campaign']")
private WebElement CREATECAMPAIGNWE;

@FindBy(xpath = "//div[@class='user-icon']")
private WebElement USERICON;

@FindBy(xpath = "//div[text()='Logout ']")
private WebElement LOGOUTWE;

@FindBy(xpath = "//div[@role='alert']")
private WebElement TOSTMSG;

public WebElement getPRODUCTWE() {
	return PRODUCTWE;
}

public WebElement getCREATECAMPAIGNWE() {
	return CREATECAMPAIGNWE;
}

public WebElement getUSERICON() {
	return USERICON;
}

public WebElement getLOGOUTWE() {
	return LOGOUTWE;
}

public WebElement getTOSTMSG() {
	return TOSTMSG;
}

}
