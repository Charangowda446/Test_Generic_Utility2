package Tasks;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import com.generic.fileUtility.FileUtility;
import com.generic.objectrepositoryUtiltiy.HomePage;
import com.generic.objectrepositoryUtiltiy.LoginPage;
import com.generic.webdriverUtility.WebDriverUtility;

public class DeleteOrg {

	public static void main(String[] args) throws Throwable  {
		/* Create Objects */
		FileUtility fs = new FileUtility();
		WebDriverUtility ws = new WebDriverUtility();
		
		String BROWSER = fs.getDataFromPropertyFile("browser");
		String URL = fs.getDataFromPropertyFile("url");
		String UN = fs.getDataFromPropertyFile("un");
		String PWD = fs.getDataFromPropertyFile("pwd");
	
		
		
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
		lp.loginToApp(URL, UN, PWD);
		
		//Home Page
		HomePage hp = new HomePage(driver, ws);
		hp.getDeleteBtn().click();
		hp.getDeletePopup().click();
		WebElement msg = hp.getMsg();
		
		if(msg.getText().contains("Campaign Not Deleted "))
			System.out.println("Campaign is not deleted");
		
		else
			System.out.println("Campaigns is deleted");
			
			

		Thread.sleep(7000);
		
		// Logout
		hp.logoutToApp();

		Thread.sleep(500);
		driver.quit();

	}

}
