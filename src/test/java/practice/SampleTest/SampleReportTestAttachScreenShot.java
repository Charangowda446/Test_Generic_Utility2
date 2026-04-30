package practice.SampleTest;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class SampleReportTestAttachScreenShot {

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
		
		WebDriver driver = new ChromeDriver();
		driver.get("http://49.249.28.218:8098/");
		driver.manage().window().maximize();
		
		TakesScreenshot ts = (TakesScreenshot) driver;
		String tempFile = ts.getScreenshotAs(OutputType.BASE64);
				
		test.log(Status.INFO, "Login to App");
		test.log(Status.INFO, "Navigate To Create compaign page");
		test.log(Status.INFO, "Create Campaign");
		if ("HDFC2".equals("HDFC")) {
			test.log(Status.PASS, "Campaign is Created");
			
		} else {
			test.addScreenCaptureFromBase64String(tempFile, "ErrorFile");

		}
		report.flush();
		
		driver.quit();
		
	}

}
