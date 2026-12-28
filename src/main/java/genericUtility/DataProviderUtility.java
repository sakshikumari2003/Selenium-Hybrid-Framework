package genericUtility;

import org.testng.annotations.DataProvider;

public class DataProviderUtility {

	@DataProvider(name="login")
	public Object[][] getData() {
		//1st way
		Object obj[][]= {{"admin","admin"},{"admin123","admin111"},{"abc","robin"}};
		return obj;
	}
	@DataProvider(name = "product")
	public Object[][] searchProduct() {
		//1st way
		Object obj[][]= {{"mobile"},{"dress"},{"car"}};
		return obj;
	}
}
