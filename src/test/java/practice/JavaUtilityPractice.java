package practice;

import genericUtility.JavaUtility;

public class JavaUtilityPractice {

	public static void main(String[] args) {
		JavaUtility jutil=new JavaUtility();
		String value=jutil.getCalendarDetails("dd-mm-YYYY HH-mm-ss");
		System.out.println(value);
		String value2=jutil.getCalendarDetails("dd-mm-YYYY");
		System.out.println(value2);
		int num=jutil.generateRandomNumber(15);
		System.out.println(num);

	}

}
