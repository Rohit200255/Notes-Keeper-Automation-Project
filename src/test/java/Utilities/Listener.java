package Utilities;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import testBase.BaseClass;

public class Listener implements ITestListener{

	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("Test Started");

	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("Test Success");
		BaseClass.CaptureScreenshot("Rohitisthere");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println("Test Failed");
		BaseClass.CaptureScreenshot("RohitIsthere");
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println("Test Skipped");
	}


	@Override
	public void onStart(ITestContext context) {
		System.out.println("Test Started Initially");
	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("Test Ended");
	}
	
}

