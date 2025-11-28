package genericUtility;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtitlity {
	/**
	 * This is a generic method to get Calendar Details
	 * @param pattern
	 * @return
	 */
	public String getCalendarDetails(String pattern) {
		Calendar cal = Calendar.getInstance();
		Date d=cal.getTime();
		SimpleDateFormat sdf= new SimpleDateFormat(pattern);
		String value=sdf.format(d);
		return value;
	}
	/**
	 * This is a generic method to generate random number
	 * @param bound
	 * @return
	 */
	public int generateRandomNumber(int bound) {
		Random r = new Random();
		int num=r.nextInt();
		return num;
	}
}
