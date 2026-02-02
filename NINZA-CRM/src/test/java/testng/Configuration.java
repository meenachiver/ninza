package testng;

import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Configuration 
{
	@Test
public void testcase()
{
	Reporter.log("hello", true);
}
	@Test
	public void testcase1()
	{
		Reporter.log("hello11", true);
	}
	@Test
	public void testcase2()
	{
		Reporter.log("hello12", true);
	}
	@BeforeSuite
	public void beforesuite()
	{
		Reporter.log("database connectivity--beforesuite", true);
	}
	@AfterSuite
	public void aftersuite()
	{
		Reporter.log("database connectivity--aftersuite", true);
	}
	@BeforeTest
	public void beforetest()
	{
		Reporter.log("parallel database beforetest", true);
	}
	@AfterTest
	public void aftertest()
	{
		Reporter.log("parallel database aftertest", true);
	}
	@BeforeClass
	public void beforeclass()
	{
		Reporter.log("launching browser---beforeclass", true);
	}
	@AfterClass
	public void afterclass()
	{
		Reporter.log("closing browser---afterclass", true);
	}
	@BeforeMethod
	public void beforemethod()
	{
		Reporter.log("login---beforemethod", true);
	}
	@AfterMethod
	public void aftermethod()
	{
		Reporter.log("logout---aftermethod", true);
	}
	
	
	
}
