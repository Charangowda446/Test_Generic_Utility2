package practice.SampleTest;

import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class SampleReportTestUsingExtentReport {

	@Test
	public void CreateCampaignTest() {
		
		// Spark Report Config
		ExtentSparkReporter spark = new ExtentSparkReporter(".\\AdvanceReport\\report.html");
		spark.config().setDocumentTitle("CRM Test Suite Results");
		spark.config().setReportName("CRM Report");
		spark.config().setTheme(Theme.DARK);
		
		// Add Env information & Create Test
		ExtentReports report = new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("Windows", "Windows-11");
		report.setSystemInfo("Browser", "Chrome-147.0.77");
		ExtentTest test = report.createTest("CreateCampaignTest");
		
		
		test.log(Status.INFO, "Login to App");
		test.log(Status.INFO, "Navigate To Create compaign page");
		test.log(Status.INFO, "Create Campaign");
		if ("HDFC".equals("HDFC")) {
			test.log(Status.PASS, "Campaign is Created");
			
		} else {
			test.log(Status.FAIL, "Campaign is not Created");

		}
		report.flush();
		
	}

}
