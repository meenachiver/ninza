package genericUtility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebdriverUtility
{
public void  maximize(WebDriver driver)
{
	driver.manage().window().maximize();
}
public void implicitwait(WebDriver driver)
{
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
}
public void explicitwait(WebDriver driver, WebElement tosmsg)
{
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	wait.until(ExpectedConditions.visibilityOf(tosmsg));
//	wait.until(ExpectedConditions.visibilityOf(element));
}
public void selectByIndex(int index, WebElement element)
{
	Select sel= new Select(element);
	sel.selectByIndex(index);
}
public void selectByValue(String value, WebElement element)
{
	Select sel= new Select(element);
	sel.selectByValue(value);
}
public void selectByVisibleText(String Text, WebElement element)
{
	Select sel= new Select(element);
	sel.selectByContainsVisibleText(Text);
}
public void switchToFrame(int index,WebDriver driver)
{
	driver.switchTo().frame(index);
}
public void switchToFrame(String idORname,WebDriver driver)
{
	driver.switchTo().frame(idORname);
}
public void switchToFrame(WebElement element,WebDriver driver)
{
	driver.switchTo().frame(element);
}
public void alertAccept(WebDriver driver)
{
	driver.switchTo().alert().accept();
}
public void alertDismiss(WebDriver driver)
{
	driver.switchTo().alert().dismiss();
}
public void alertSendKeys(WebDriver driver, String text)
{
	driver.switchTo().alert().sendKeys(text);
}
public String alertGetText(WebDriver driver)
{
	driver.switchTo().alert().getText();
	return alertGetText(driver);
}
public void mouseHover(WebDriver driver,WebElement element)
{
	Actions act = new Actions(driver);
	act.moveToElement(element).perform();
}
public void clickOnElement(WebDriver driver,WebElement element)
{
	Actions act = new Actions(driver);
	act.moveToElement(element).click().perform();
}
public void doubleClickOnElement(WebDriver driver,WebElement element)
{
	Actions act = new Actions(driver);
	act.doubleClick(element).perform();
}
public void rightClickOnElement(WebDriver driver,WebElement element)
{
	Actions act = new Actions(driver);
	act.contextClick(element).perform();
}


}
