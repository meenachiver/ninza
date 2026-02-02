package testng;


import org.testng.Reporter;
import org.testng.annotations.Test;

public class TestngProgram1 
{
	@Test
   	public void blinkit()
	{
		Reporter.log("hello blinkit", true);
	}
	@Test
	public void amazon()
	{
		Reporter.log("hello amazon", true);
	}
	@Test
	public void insta()
	{
		Reporter.log("hello insta", true);
	}
	@Test
	public void zepto()
	{
		Reporter.log("hello zepto", true);
	}

}
