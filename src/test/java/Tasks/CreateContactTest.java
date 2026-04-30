package Tasks;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.generic.BaseUtility.BaseClassTest;
import com.generic.objectrepositoryUtiltiy.ContactPage;
import com.generic.objectrepositoryUtiltiy.HomePage;
import com.generic.webdriverUtility.UtilityClassObject;

@Listeners(com.generic.ListenerUtility.ListenerImpClass.class)
public class CreateContactTest extends BaseClassTest {
	
	@Test(groups = "smokeTest")
	public void create() throws Throwable {
		
		// Read TestScript Data from Excel File
		UtilityClassObject.getTest().log(Status.INFO, "Read Data From Excel");
		String oname = es.getDataFromExcel("Campaigns", 4, 0);
		String title = es.getDataFromExcel("Campaigns", 4, 1);
		String dept = es.getDataFromExcel("Campaigns", 4, 2);
		String ophone = es.getDataFromExcel("Campaigns", 4, 3);
		String ctname = es.getDataFromExcel("Campaigns", 4, 4);
		String mobile = es.getDataFromExcel("Campaigns", 4, 5);
		String email = es.getDataFromExcel("Campaigns", 4, 6);

		// Click on Contacts and create contact Btn
		UtilityClassObject.getTest().log(Status.INFO, "Navigate To HomePage");
		HomePage hp = new HomePage(driver, ws);
		hp.getContactLink().click();
		hp.getCreateContactBtn().click();
		
		UtilityClassObject.getTest().log(Status.INFO, "Navigate To ContactPage");
        ContactPage cp = new ContactPage(driver, ws);
        cp.contactToApp(oname, title, dept, ophone, ctname, mobile, email);
        
        UtilityClassObject.getTest().log(Status.INFO, "Getting Message");
        Thread.sleep(1000);
		WebElement msg = hp.getMsg();
		boolean message = msg.getText().contains("Successfully");
		
	//	Assert.assertTrue(message);
		Assert.assertEquals(message, true);
	}
	
	@Test(groups = "regressionTest")
	public void delete() throws Throwable {
		
		// click on contacts and click on delete Btn
		UtilityClassObject.getTest().log(Status.INFO, "Navigate To HomePage");
		HomePage hp = new HomePage(driver, ws);
		hp.getContactLink().click();
		hp.getDeleteBtn().click();
		hp.getDeletePopup().click();
		
		UtilityClassObject.getTest().log(Status.INFO, "Getting Message");
		Thread.sleep(1000);
		WebElement msg = hp.getMsg();
		boolean message = msg.getText().contains("Successfully Deleted");
		
	//	Assert.assertTrue(message);
		Assert.assertEquals(message, true);
				
	}

}