package genericUtility;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ListenersImplementation implements ITestListener{
	
	ExtentTest test;
	ExtentReports reports;
	JavaUtility jutil=new JavaUtility();
	String dateTimeStamp=jutil.getCalendarDetails("dd-MM-YYYY HH-mm-ss");

	@Override
	public void onTestStart(ITestResult result) {
		String methodName=result.getMethod().getMethodName();
		System.out.println(methodName+" --> on test start execute");
		
		// Adding test field in the report
		test=reports.createTest(methodName);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String methodName=result.getMethod().getMethodName();
		System.out.println(methodName+" --> on test Success execute");
		
		//log the status as pass
		test.log(Status.PASS, methodName+"-> has passed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String methodName=result.getMethod().getMethodName();
		System.out.println(methodName+" --> on test failure execute");
		
		//log the status as fail
		test.log(Status.FAIL, methodName+"-> has failed");
		test.log(Status.INFO, result.getThrowable());
		
//		capture ss
		
		String screenshotName=methodName+"-"+dateTimeStamp;
		SeleniumUtility sutil=new SeleniumUtility();
		try {
			String path=sutil.takeWebpageScreenshot(BaseClass.sdriver, screenshotName);
			test.addScreenCaptureFromPath(path);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		String methodName=result.getMethod().getMethodName();
		System.out.println(methodName+" --> on test Skipped execute");
		
		//log the status as skip
		test.log(Status.SKIP, methodName+"-> has skipped");
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
	
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
	
	}

	@Override
	public void onStart(ITestContext context) {
		System.out.println("On Start executed");
		
		//configuration of Extent report
		ExtentSparkReporter reporter=new ExtentSparkReporter(".\\Extent_Reports\\report-"+ dateTimeStamp+".html");
		reporter.config().setDocumentTitle("Extent Report");
		reporter.config().setReportName("VTiger report");
		reporter.config().setTheme(Theme.STANDARD);
		
		// Create an empty report
		 reports=new ExtentReports();
		 reports.attachReporter(reporter);
		 reports.setSystemInfo("Base OS", "Windows");
		 reports.setSystemInfo("Base URL", "http://localhost:8888");
		 reports.setSystemInfo("Base browser", "Chrome");
		 reports.setSystemInfo("Test Engineer", "Sakshi");
	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println(" On Finish executed");
		
		//Flush the report
		reports.flush();
	}

}
