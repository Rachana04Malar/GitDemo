package RachanaAnoop.resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporterNG {

	public static ExtentReports getReportObject()
	{
		String path= System.getProperty("user.dir")+"//reports//index.html";
		ExtentSparkReporter reporter= new ExtentSparkReporter(path);
		reporter.config().setReportName("My_Web_Automation");
		reporter.config().setDocumentTitle("Rachana's Automation");
		
		ExtentReports extent = new ExtentReports();
		extent.attachReporter(reporter); //attach the complete report to this main ExtentReports class
		extent.setSystemInfo("Tester", "Rachana Malar");
		return extent;
	}
	
	
}
