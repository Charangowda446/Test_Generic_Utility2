package com.generic.ListenerUtility;

import java.util.Date;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.generic.BaseUtility.BaseClassTest;
import com.generic.webdriverUtility.UtilityClassObject;

public class ListenerImpClass extends BaseClassTest implements ITestListener, ISuiteListener {
	public ExtentReports report;
	public static ExtentTest test;
	
	@Override
	public void onStart(ISuite suite) {
		System.out.println("Report Configuration");
		
		String time = new Date().toString().replace(" ", "_").replace(":", "_");
		ExtentSparkReporter spark = new ExtentSparkReporter(".\\AdvanceReport\\report_"+time+".html");
		spark.config().setDocumentTitle("CRM Test Suite Results");
		spark.config().setReportName("CRM Report");
		spark.config().setTheme(Theme.DARK);
		
		report = new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("Windows", "Windows-11");
		report.setSystemInfo("Browser", "Chrome-147.0.77");
		
	}

	@Override
	public void onFinish(ISuite suite) {
		System.out.println("Report BackUp");
		report.flush();

	}
	
	@Override
	public void onTestStart(ITestResult result) {
		System.out.println(result.getMethod().getMethodName()+"===> START <===");
		test = report.createTest(result.getMethod().getMethodName());
		UtilityClassObject.setTest(test);
		test.log(Status.INFO, result.getMethod().getMethodName()+"==> STARTED <==");
		
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println(result.getMethod().getMethodName()+"===> END <===");
		test.log(Status.PASS, result.getMethod().getMethodName()+"==> COMPLETED <==");
		
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String testName = result.getMethod().getMethodName();
		
		TakesScreenshot ts = (TakesScreenshot) BaseClassTest.sdriver;
		String src = ts.getScreenshotAs(OutputType.BASE64);
		
		String timestamp = new Date().toString().replace(" ", "_").replace(":", "_");
		test.addScreenCaptureFromBase64String(src, testName + "_" + timestamp);
		test.log(Status.FAIL, result.getMethod().getMethodName()+"==> FAILED <==");

	}
}



