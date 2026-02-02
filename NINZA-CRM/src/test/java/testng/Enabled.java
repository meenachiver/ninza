package testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Enabled 
{
	@Test(enabled = false)
public void meena()
{
	Reporter.log("hello meena", true);
}
public void ruksar()
{
	Reporter.log("hello ruksar", true);
}
public void abi()
{
	Reporter.log("hello abi", true);
}
public void seshu()
{
	Reporter.log("hello seshu", true);
}
public void afrin()
{
	Reporter.log("hello afrin", true);
}
}
