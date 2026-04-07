package reportandlistner;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class Extentreport implements ITestListener{
	public ExtentSparkReporter sparkreporter;
	public ExtentReports report;
	public ExtentTest test;//creating tstcases and update the method status
	
	public void onStart(ITestContext context) 
	{
		sparkreporter = new ExtentSparkReporter("D:\\Automation_Practice\\Manasacodes\\reports\\myreport.html");//UI part of the reporter
		//common thing infor on the report--like author,environment
		sparkreporter.config().setDocumentTitle("testtitle");
		sparkreporter.config().setReportName("Manasa");
		sparkreporter.config().setTheme(Theme.DARK);
		
		report=new ExtentReports();
		report.attachReporter(sparkreporter);
		report.setSystemInfo("computername", "dell");
		report.setSystemInfo("owner", "Manasa");
	 }
	public void onTestSuccess(ITestResult result) 
	{
		test=report.createTest(result.getName());
        test.log(Status.PASS, "testcase is pass:"+result.getName());
      }
	public void onTestFailure(ITestResult result) 
	{
		test=report.createTest(result.getName());
		test.log(Status.FAIL, "testcase failed:"+result.getThrowable());
        
	}
	public void onTestSkipped(ITestResult result)
	{
        test=report.createTest(result.getName());
        test.log(Status.SKIP, "testcase is skipped:"+result.getName());
    }
	public void onFinish(ITestContext context) 
	{
        report.flush();
    }
	

}