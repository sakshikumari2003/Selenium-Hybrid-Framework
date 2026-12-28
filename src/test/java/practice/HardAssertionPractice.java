package practice;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertionPractice {

	@Test
	public void HardAssertion() {
		String exName="siddharth";
		String actName="sid";
		System.out.println("Hard Assertion Start");
		Assert.assertTrue(exName.contains(actName) );
		System.out.println("Hard assertion middle");
		Assert. assertEquals(exName, actName);
		System.out.println("hard assertion end");
		Assert.assertTrue(actName.contains(exName) );
		System.out.println("hard assertion");
	}
}
