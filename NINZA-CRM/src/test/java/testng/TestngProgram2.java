package testng;


import org.testng.Reporter;
import org.testng.annotations.Test;

public class TestngProgram2 
{
	@Test
public void a1()
{
	Reporter.log("a1 executed", true);
}
	@Test
public void A1()
{
	Reporter.log("A1 executed", true);
}
	@Test
public void aa1()
{
	Reporter.log("aa1 executed", true);
}
	@Test
public void AA1()
{
	Reporter.log("AA1 executed", true);
}
	@Test
public void ab()
{
	Reporter.log("ab executed", true);
}
	@Test
public void AB()
{
	Reporter.log("AB executed", true);
}
	@Test
public void a11()
{
	Reporter.log("a11 executed", true);
}
}
