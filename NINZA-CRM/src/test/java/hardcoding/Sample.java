package hardcoding;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class Sample {

	public static void main(String[] args) 
	{
//		Date d =  new Date();
//		System.out.println(d);
//		SimpleDateFormat sim = new SimpleDateFormat("dd-MM-yyyy");
//		String currentdate = sim.format(d);
//		System.out.println(currentdate);
//		Calendar cal = sim.getCalendar();
//		cal.add(cal.DAY_OF_MONTH, 15);
//		String reqdate = sim.format(cal.getTime());
//		System.out.println(reqdate);
//		Random random = new Random();
//		int num = random.nextInt(100);
//		System.out.println(num);
		String chars = "ABCD";
		Random random = new Random();
		char ch = chars.charAt(random.nextInt(chars.length()));
		System.out.println(ch);
		
		
		
		
		
		
		
		

	}

}
