package RachanaAnoop.TestComponents;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import RachanaAnoop.resources.ExtentReporterNG;

public class Listeners extends BaseTest implements ITestListener {

	
	ExtentReports extent= ExtentReporterNG.getReportObject();
	ExtentTest test;
	ThreadLocal<ExtentTest> extentTest =new ThreadLocal<ExtentTest>();
	
	/*Notebook = ExtentReports
	 One page for each subject = ExtentTest

			Each page contains notes like:

			Started
			Passed
			Failed
			Screenshot
			Error

			Similarly, each ExtentTest stores logs for one test*/
	
	@Override
	public void onTestStart(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestStart(result);
		
		test=extent.createTest(result.getMethod().getMethodName());
		extentTest.set(test);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestSuccess(result);
		//test.log(Status.PASS,"Great! Test has passed");
		extentTest.get().log(Status.PASS,"Great! Test has passed");
		}

	@Override
	/*test.fail(result.getThrowable());  //bcoz my result variable has all the info on this test
		
		String filePath =getScreenshot(result.getMethod().getMethodName());//in basetest this method was returning string of path. so i catch it herere wth string
		test.addScreenCaptureFromPath(filePath,result.getMethod().getMethodName());// HERE WE give result.getMe... coz in my report also it has to show a name
		
		driver= (WebDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());{refer driver named file in testcomponents}
		*/
	public void onTestFailure(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailure(result);
		//test.fail(result.getThrowable());  //bcoz my result variable has all the info on this test
		extentTest.get().fail(result.getThrowable());
		
		
		try {
			driver= (WebDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		String filePath = null;
		try {
			filePath = getScreenshot(result.getMethod().getMethodName(),driver);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}//in basetest this method was returning string of path. so i catch it herere wth string
		//test.addScreenCaptureFromPath(filePath,result.getMethod().getMethodName());// HERE WE give result.getMe... coz in my report also it has to show a name
		extentTest.get().addScreenCaptureFromPath(filePath,result.getMethod().getMethodName());
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestSkipped(result);
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedWithTimeout(result);
	}

	@Override
	public void onStart(ITestContext context) {
		// TODO Auto-generated method stub
		ITestListener.super.onStart(context);
	}

	@Override
	public void onFinish(ITestContext context) {
		// TODO Auto-generated method stub
		ITestListener.super.onFinish(context);
		extent.flush();
	}

}
