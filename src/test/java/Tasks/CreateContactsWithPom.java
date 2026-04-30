package Tasks;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import com.generic.fileUtility.ExcelUtility;
import com.generic.fileUtility.FileUtility;
import com.generic.objectrepositoryUtiltiy.ContactPage;
import com.generic.objectrepositoryUtiltiy.HomePage;
import com.generic.objectrepositoryUtiltiy.LoginPage;
import com.generic.webdriverUtility.WebDriverUtility;

public class CreateContactsWithPom {

	public static void main(String[] args) throws Throwable {
		
		FileUtility fs = new FileUtility();
		ExcelUtility es = new ExcelUtility();
		WebDriverUtility ws = new WebDriverUtility();
		
		String BROWSER = fs.getDataFromPropertyFile("browser");
		String URL = fs.getDataFromPropertyFile("url");
		String UN = fs.getDataFromPropertyFile("un");
		String PWD = fs.getDataFromPropertyFile("pwd");
		
		String oname = es.getDataFromExcel("Campaigns", 4, 0);
		String title = es.getDataFromExcel("Campaigns", 4, 1);
		String dept = es.getDataFromExcel("Campaigns", 4, 2);
		String ophone = es.getDataFromExcel("Campaigns", 4, 3);
		String ctname = es.getDataFromExcel("Campaigns", 4, 4);
		String mobile = es.getDataFromExcel("Campaigns", 4, 5);
		String email = es.getDataFromExcel("Campaigns", 4, 6);

		//launch the browser with browser specific Options class (Notification Popup)
		WebDriver driver ;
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
		
		LoginPage lp = new LoginPage(driver);
		lp.loginToApp(URL, UN, PWD);

		//Click on Contacts
		
		HomePage hp = new HomePage(driver, ws);
		hp.getContactLink().click();
		//Click on Create Contacts
		hp.getCreateContactBtn().click();


        ContactPage cp = new ContactPage(driver, ws);
        cp.contactToApp(oname, title, dept, ophone, ctname, mobile, email);
        
		Thread.sleep(7000);
        hp.logoutToApp();
        
		Thread.sleep(2000);
		driver.quit();
	}

}