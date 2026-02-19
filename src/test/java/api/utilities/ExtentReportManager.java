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
//Note : Report Generation will happen through only .xml file so that test() and extentrepots will integrate in xml file
//XML executes test() and parallel the methods in extentReportManager will trigger then report will created
//we will add Listeners tag in xml
public class ExtentReportManager implements ITestListener
{

	public ExtentSparkReporter sparkReporter; //for ui
	public ExtentReports extent; //common details like os,projectname,modulename
	public ExtentTest test; //entries of test methods that are passed,failed,skipped etc
	
	String repName;
	
	//onStart method will execute only once before starting all tests
	public void onStart(ITestContext testContext) {
		String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date()); //time Stamp
		repName="Test-Report-"+timeStamp+".html";
		
		sparkReporter = new ExtentSparkReporter(System.getProperty("user.dir") + "/reports/" + repName);//specify location of the report
		sparkReporter.config().setDocumentTitle("RestAssuredAutomationProject"); // Title of report
		sparkReporter.config().setReportName("Reqres Users API"); // name of the report
		sparkReporter.config().setTheme(Theme.DARK);
		
		extent=new ExtentReports ();
		extent.attachReporter(sparkReporter);
		extent.setSystemInfo("Application", "Reqres Users API");
		extent.setSystemInfo("Operating System", System.getProperty("os.name")) ;
		extent.setSystemInfo("User Name", System.getProperty("user.name")) ;
		extent.setSystemInfo("Environment", "QA");
		extent.setSystemInfo("User", "Venkatesh");
		
	}
	
	public void onTestSuccess (ITestResult result)
	{
		test=extent.createTest(result.getName());
		test.assignCategory(result.getMethod().getGroups());
		test.createNode(result.getName());
		test.log(Status.PASS, "Test Passed") ;
	}
	
	public void onTestFailure(ITestResult result)
	{
	    test=extent.createTest(result.getName());
	    test.createNode(result.getName());
	    test.assignCategory(result.getMethod().getGroups());
	    test.log(Status.FAIL, "Test Failed");
	    test.log(Status.FAIL, result.getThrowable().getMessage());
	}
	
	public void onTestSkipped(ITestResult result)
	{
		test=extent.createTest(result.getName());
		test.createNode(result.getName());
		test. assignCategory(result.getMethod().getGroups()) ;
		test.log(Status.SKIP,"Test Skipped");
		test.log(Status.SKIP, result.getThrowable().getMessage());
	}
	public void onFinish(ITestContext testContext)
	{
	    extent.flush();
	}	
	
}
