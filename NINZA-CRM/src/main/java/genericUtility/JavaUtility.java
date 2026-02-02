package genericUtility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtility 
{
public String expecteddate()
{
	Date date =  new Date();

	SimpleDateFormat sim = new SimpleDateFormat("dd-MM-yyyy");
	String currentdate = sim.format(date);
	System.out.println(currentdate);
	Calendar cal = sim.getCalendar();
	cal.add(cal.DAY_OF_MONTH, 15);
	String reqdate = sim.format(cal.getTime());
	return reqdate;
}
public String randomalphabet()
{
	Random random = new Random();
	char upper = (char)('A' +random.nextInt(26));
	char lower = (char)(upper+32);
	String alphabet = "" +upper+lower;
	return alphabet;
}
public int randomcount()
{
	Random rand = new Random();
	int count = rand.nextInt(1000);
	return count;
}
}

