package testng;


import org.testng.Reporter;
import org.testng.annotations.Test;

public class priority 
{
	@Test(priority =-1)
public void createAccount()
{
	Reporter.log("account is created", true);;
}
	@Test(priority =0)
public void updateAccount()
{
	Reporter.log("account is update", true);
}
	@Test(priority =1)
public void deleteAccount()
{
	Reporter.log("account is delete", true);
}

}
