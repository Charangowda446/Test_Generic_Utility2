package com.generic.BaseUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.generic.databaseUtility.DataBaseUtility;
import com.generic.fileUtility.ExcelUtility;
import com.generic.fileUtility.FileUtility;
import com.generic.objectrepositoryUtiltiy.HomePage;
import com.generic.objectrepositoryUtiltiy.LoginPage;
import com.generic.webdriverUtility.UtilityClassObject;
import com.generic.webdriverUtility.WebDriverUtility;

public class BaseClassTest {
	/* Create Objects */
	public FileUtility fs = new FileUtility();
	public ExcelUtility es = new ExcelUtility();
	public WebDriverUtility ws = new WebDriverUtility();
	public DataBaseUtility ds = new DataBaseUtility();
	public WebDriver driver = null;
	public static WebDriver sdriver = null;
	
	@BeforeSuite(groups = {"smokeTest" , "regressionTest"})
	public void configBS() throws Throwable {
		System.out.println("===Connect to DB , Report Config===");
		ds.getDbconnection();
		
	}

	@BeforeClass(groups = {"smokeTest" , "regressionTest"})
	public void configBC() throws Throwable {
		System.out.println("==Launch the Browser==");
		String BROWSER = fs.getDataFromPropertyFile("browser");

		if (BROWSER.equals("Chrome")) {
			ChromeOptions option = new ChromeOptions();
			option.addArguments("--incognito");
			driver = new ChromeDriver(option);
		} else if (BROWSER.equals("Edge")) {
			driver = new EdgeDriver();
		} else {
			FirefoxOptions option = new FirefoxOptions();
			option.addArguments("--incognito");
			driver = new FirefoxDriver();
		}
		sdriver = driver;
		UtilityClassObject.setDriver(driver);
	}

	@BeforeMethod(groups = {"smokeTest" , "regressionTest"})
	public void configBM() throws Throwable {
		System.out.println("=Login=");
		String URL = fs.getDataFromPropertyFile("url");
		String UN = fs.getDataFromPropertyFile("un");
		String PWD = fs.getDataFromPropertyFile("pwd");
		LoginPage lp = new LoginPage(driver);
		lp.loginToApp(URL, UN, PWD);

	}

	@AfterMethod(groups = {"smokeTest" , "regressionTest"})
	public void configAM() throws Throwable {
		System.out.println("=Logout=");
		HomePage hp = new HomePage(driver, ws);
		hp.logoutToApp();
	}

	@AfterClass(groups = {"smokeTest" , "regressionTest"})
	public void configAC() throws InterruptedException {
		System.out.println("==Close the Browser==");
		Thread.sleep(2000);
		driver.quit();
	}

	@AfterSuite(groups = {"smokeTest" , "regressionTest"})
	public void configAS() {
		System.out.println("===Close DB , Report Backup===");
		ds.closeDbconnection();
		
	}
	
}
