package reportandlistner;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class Mylistener implements ITestListener{
	public void onStart(ITestContext context) {
	    System.out.println("Execution Started: " + context.getName());
	}


    public void onTestStart(ITestResult result) {
        System.out.println("Test Started: " + result.getName());
    }

    public void onTestSuccess(ITestResult result) {
        System.out.println("Test Passed: " + result.getName());
    }

    public void onTestFailure(ITestResult result) {
        System.out.println("Test Failed: " + result.getName());
        // You can add screenshot logic here
    }
 
    
    public void onTestSkipped(ITestResult result) {
        System.out.println("Test Skipped: " + result.getName());
    }
   
    public void onFinish(ITestContext context) {
        System.out.println("Execution Finished: " + context.getName());
    }

}
