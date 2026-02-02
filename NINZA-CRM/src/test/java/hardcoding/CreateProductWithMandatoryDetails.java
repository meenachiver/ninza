package hardcoding;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CreateProductWithMandatoryDetails {

	public static void main(String[] args)
	{
		Random random = new Random();
		int count = random.nextInt(10000);
		String chars = "ABCD";
		
		char ch = chars.charAt(random.nextInt(chars.length()));
		System.out.println(ch);
		
		//System.out.println(count);
		ChromeOptions settings = new ChromeOptions(); 
		Map<String, Object> prefs = new HashMap<>();
		prefs.put("profile.password_manager_leak_detection", false);
		settings.setExperimentalOption("prefs", prefs);
		WebDriver driver = new ChromeDriver(settings);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://49.249.28.218:8098/");
		driver.findElement(By.id("username")).sendKeys("rmgyantra");
		driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();
		driver.findElement(By.xpath("//a[text()='Products']")).click();
		driver.findElement(By.xpath("//span[text()='Add Product']")).click();
		driver.findElement(By.name("productName")).sendKeys("Dell" +count + " "+ch );
		WebElement dropdown = driver.findElement(By.name("productCategory"));
		Select select = new Select(dropdown);
		select.selectByVisibleText("Electronics");
		WebElement quantity = driver.findElement(By.name("quantity"));
		quantity.clear();
		quantity.sendKeys("2");
		WebElement price = driver.findElement(By.name("price"));
		price.clear();
		price.sendKeys("0.11");
		WebElement vendor = driver.findElement(By.name("vendorId"));
		Select select1 = new Select(vendor);
		select1.selectByVisibleText("Vendor_26354 - (Electronics)");
		driver.findElement(By.xpath("//button[text()='Add']")).click();
		WebElement tosmsg = driver.findElement(By.xpath("//div[@role='alert']"));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(tosmsg));
		String text = tosmsg.getText();
		if(text.contains("Dell"))
		{
		System.out.println("Products is created");
		}
		else
		{
			System.out.println("Product is not created");
		}
		WebElement icon = driver.findElement(By.xpath("//div[@class='user-icon']"));
		Actions action = new Actions(driver);
		action.moveToElement(icon).click().perform();
		driver.findElement(By.xpath("//div[text()='Logout ']")).click();
		driver.close();
	}
	

}
