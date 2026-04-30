package Tasks;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import com.generic.fileUtility.ExcelUtility;
import com.generic.fileUtility.FileUtility;
import com.generic.objectrepositoryUtiltiy.CampaignsPage;
import com.generic.objectrepositoryUtiltiy.HomePage;
import com.generic.objectrepositoryUtiltiy.LoginPage;
import com.generic.webdriverUtility.WebDriverUtility;

public class CreateCampaignWithPom {

	public static void main(String[] args) throws Throwable  {
		/* Create Objects */
		FileUtility fs = new FileUtility();
		ExcelUtility es = new ExcelUtility();
		WebDriverUtility ws = new WebDriverUtility();
		
		String BROWSER = fs.getDataFromPropertyFile("browser");
		String URL = fs.getDataFromPropertyFile("url");
		String UN = fs.getDataFromPropertyFile("un");
		String PWD = fs.getDataFromPropertyFile("pwd");
		
		String cname = es.getDataFromExcel("Campaigns", 1, 0);
		String cstatus = es.getDataFromExcel("Campaigns", 1, 1);
		String tsize = es.getDataFromExcel("Campaigns", 1, 2);
		String taud = es.getDataFromExcel("Campaigns", 1, 4);
		String des = es.getDataFromExcel("Campaigns", 1, 5);
		
		
		WebDriver driver = null;
		if(BROWSER.equals("Chrome")) 
		{
			ChromeOptions option = new ChromeOptions();
			option.addArguments("--incognito");
			driver = new ChromeDriver(option);
		} 
		else if (BROWSER.equals("Edge")) 
		{
			driver = new EdgeDriver();
		} 
		else 
		{
			FirefoxOptions option = new FirefoxOptions();
			option.addArguments("--incognito");
			driver = new FirefoxDriver();
		}
		
		//Login to the application
		LoginPage lp = new LoginPage(driver);
		lp.loginToApp(URL , UN, PWD);
		
		//Home Page
		HomePage hp = new HomePage(driver, ws);
		hp.getCreateBtn().click();
		
		//Campaigns Page
		CampaignsPage ph = new CampaignsPage(driver);
		ph.campaignsToApp(cname, cstatus, tsize, taud , des);
		
		Thread.sleep(1000);
		WebElement msg = driver.findElement(By.xpath("//div[contains(@class,'Toastify__toast')]"));

		if(msg.getText().contains("Successfully")) {
			System.out.println("Campaign created successfully == PASS");
		}
		else {
			System.out.println("Campaign creation failed == FAIL");
		}

		Thread.sleep(7000);
		
		// Logout
		hp.logoutToApp();

		Thread.sleep(2000);
		driver.quit();

	}

}
