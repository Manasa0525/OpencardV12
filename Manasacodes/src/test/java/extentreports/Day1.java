package extentreports;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class Day1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ExtentReports extentreports = new ExtentReports();
		File file = new File("D:\\Automation_Practice\\Manasacodes\\manu.html");
		ExtentSparkReporter sparkreporter = new ExtentSparkReporter(file);
		extentreports.attachReporter(sparkreporter);
		ExtentTest Test1 = extentreports.createTest("Test 1");
		Test1.pass("This is pass");
		extentreports.flush();
		try {
		    Desktop.getDesktop().browse(new File("D:\\Automation_Practice\\Manasacodes\\manu.html").toURI());
		} catch (IOException e) {
		    e.printStackTrace();
		}

	}

}
