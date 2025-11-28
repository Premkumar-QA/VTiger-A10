package genericUtility;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ListenersImplementation implements ITestListener{
	
	JavaUtitlity jUtil = new JavaUtitlity();
	String dateTimeStamp=jUtil.getCalendarDetails("dd-MM-YYYY hh-mm-ss");
	ExtentReports reports;
	ExtentTest test;

	@Override
	public void onTestStart(ITestResult result) {
		String methodName =result.getMethod().getMethodName();
		System.out.println(methodName+" Test Method Started");
		
		Reporter.log(methodName+" Test Method Started");
		// Logging Every test methods in the extent report
		test=reports.createTest(methodName);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String methodName =result.getMethod().getMethodName();
		System.out.println(methodName+" Test Method Successfully Executed");
		
		Reporter.log(methodName+" Test Method Successfully Executed");
		// Logging the status as pass for test method passed
		test.log(Status.PASS,methodName+"Test Method Sucessfully executed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String methodName =result.getMethod().getMethodName();
		System.out.println(methodName+" Test Method Failed");
		
		Reporter.log(methodName+" Test Method Failed");
		// Logging the status as fail for test method Failed
		test.log(Status.FAIL,methodName+"Test Method Failed");
		
		//Logging the INFO for test method failed  about its throwable message
		test.log(Status.INFO,result.getThrowable());
		
		//Taking WebPage Screenshot
		JavaUtitlity jUtil = new JavaUtitlity();
		String dateTimeStamp=jUtil.getCalendarDetails("dd-MM-YYYY hh-mm-ss");
		String screenshotName=methodName+"-"+dateTimeStamp;
		SeleniumUtility sUtil = new SeleniumUtility();
		try {
			sUtil.getWebpageScreenshot(BaseClass.sDriver, screenshotName);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		String methodName =result.getMethod().getMethodName();
		System.out.println(methodName+" Test Method Skipped");
		
		Reporter.log(methodName+" Test Method Skipped");
		// Logging the status as Skip for test method Skipped
		test.log(Status.SKIP,methodName+"Test Method Skipped");
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
	
	}

	@Override
	public void onStart(ITestContext context) {
		System.out.println(" Suite execution started");
		
		// Configuration of Extent Reports
		ExtentSparkReporter reporter = new ExtentSparkReporter(".\\Extent Reports\\report-"+dateTimeStamp+".html");
		reporter.config().setDocumentTitle("QA Report");
		reporter.config().setReportName("VTiger Report");
		reporter.config().setTheme(Theme.STANDARD);
		
		// Generate an empty report and add system info
		reports=new ExtentReports();
		reports.attachReporter(reporter);
		reports.setSystemInfo("Base URL","http://localhost:8888");
		reports.setSystemInfo("Base OS","windows");
		reports.setSystemInfo("Base browser","chrome");
		reports.setSystemInfo("Test Engineer","Premkumar");
	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println(" Suite execution Finished");
		// Flushing the Generated Report
		reports.flush();
		
		
	}

}
