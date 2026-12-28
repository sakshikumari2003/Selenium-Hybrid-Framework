package genericUtility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

/**
 * This is an utility class which store the functionality form java library
 * @author sakshi
 * @version 26.12.05
 */
public class JavaUtility {
	/**
	 * This is a generic method to fetch calender details
	 * @param pattern
	 * @return
	 */
	public String getCalendarDetails(String pattern) {
		Calendar cal=Calendar.getInstance();
		Date d=cal.getTime();
		SimpleDateFormat sdf=new SimpleDateFormat(pattern);
		String value=sdf.format(d);
		return value;
	}
	
	public int generateRandomNumber(int bound) {
		Random r=new Random();
		int num=r.nextInt(bound);
		return num;
	}
}
