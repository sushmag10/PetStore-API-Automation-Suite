package api.utilities;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportManager implements ITestListener {

public static ExtentSparkReporter extentSparkReporter;
	public static ExtentReports extentReports;
	   public static ExtentTest extentTest;
	  
	    public void onStart(ITestContext context)
	   {
	    	String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
	    	String reportname = "ExtentReport"+timeStamp+".html";
		   extentSparkReporter  = new ExtentSparkReporter(".\\reports\\"+reportname);
	//       extentReports = new ExtentReports();
	     
	       //configuration items to change the look and feel
	       //add content, manage tests etc
	       extentSparkReporter.config().setDocumentTitle("Pet Store API Automation");
	       extentSparkReporter.config().setReportName("Pet Store API Automation Report");
	       extentSparkReporter.config().setTheme(Theme.STANDARD);
	       extentSparkReporter.config().setTimeStampFormat("EEEE, MMMM dd, yyyy, hh:mm a '('zzz')'");
	       extentReports = new ExtentReports();
	       extentReports.attachReporter(extentSparkReporter);
	     
	   }
	   
	   
	   public void onTestSuccess(ITestResult result) {
		   extentTest = extentReports.createTest(result.getName());
		   
		   extentTest.assignCategory(result.getMethod().getGroups());
		   extentTest.createNode(result.getName());
		   extentTest.log(Status.PASS, "Test Passed");
   
	   }
	   
	  
	   public void onTestFailure(ITestResult result) {
		   extentTest = extentReports.createTest(result.getName());
		   
		   extentTest.assignCategory(result.getMethod().getGroups());
		   extentTest.createNode(result.getName());
		   extentTest.log(Status.FAIL, "Test Failed");
		   extentTest.log(Status.FAIL, result.getThrowable().getMessage());
   
	   }
	   
	   
	   public void onTestSkipped(ITestResult result) {
		   extentTest = extentReports.createTest(result.getName());
		   
		   extentTest.assignCategory(result.getMethod().getGroups());
		   extentTest.createNode(result.getName());
		   extentTest.log(Status.SKIP, "Test Skipped");
		   extentTest.log(Status.SKIP, result.getThrowable().getMessage());
   
	   }
	   
	   
	   public void onFinish(ITestContext context) {
		   
		   extentReports.flush();  
	 
	   }
	}
	
