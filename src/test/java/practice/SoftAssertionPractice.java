package practice;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertionPractice {

	@Test
	public void softAssertion() {
		String exName="siddharth";
		String actName="sid";
		
		SoftAssert s=new SoftAssert();
		System.out.println("soft Assertion Start");
		s.assertTrue(exName.contains(actName) );
		System.out.println("soft assertion middle");
		s. assertEquals(exName, actName);
		System.out.println("soft assertion end");
		s.assertAll();
		s.assertTrue(actName.contains(exName) );
		System.out.println("soft assertion");
//		s.assertAll();
	}
	
}
