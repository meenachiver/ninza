package testng;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ThreadPoolSize 
{
	@Test(invocationCount = 6,threadPoolSize=2)
public void sample()
{
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://www.instagram.com");
	driver.findElement(By.name("email")).sendKeys("meena");
	driver.findElement(By.name("pass")).sendKeys("123456");
	driver.quit();
}
}
