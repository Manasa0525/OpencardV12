package extentreports;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.model.Log;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class day2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ExtentReports extentreports = new ExtentReports();
		File file = new File("D:\\Automation_Practice\\Manasacodes\\manu.html");
		ExtentSparkReporter sparkreporter = new ExtentSparkReporter(file);
		extentreports.attachReporter(sparkreporter);
		extentreports
		.createTest("Test 1")
		.log(Status.INFO,"info1")
		.log(Status.PASS,"Pass");
		
		extentreports.flush();
		try {
		    Desktop.getDesktop().browse(new File("D:\\Automation_Practice\\Manasacodes\\manu.html").toURI());
		} catch (IOException e) {
		    e.printStackTrace();
		}
		

	}

}
