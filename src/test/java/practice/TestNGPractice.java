package practice;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(genericUtility.ListenersImplementation.class)
public class TestNGPractice {

//	@Ignore
	@Test(priority = 2)
	public void abcChat() {
		Assert.fail();
		System.out.println("hello ");
	}
	
	@Test(priority = 3)
	public void abcSleep() {
		System.out.println("Good Night ");
	}
	
	@Test(priority = 1,dependsOnMethods = {"abcChat"})
	public void abcEat() {
		System.out.println("golgappe");
	}
}
