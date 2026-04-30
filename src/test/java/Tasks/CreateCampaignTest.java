package Tasks;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.generic.BaseUtility.BaseClassTest;
import com.generic.objectrepositoryUtiltiy.CampaignsPage;
import com.generic.objectrepositoryUtiltiy.HomePage;
import com.generic.webdriverUtility.UtilityClassObject;

@Listeners(com.generic.ListenerUtility.ListenerImpClass.class)
public class CreateCampaignTest extends BaseClassTest {

	@Test(groups = "smokeTest")
	public void create() throws Throwable {

		UtilityClassObject.getTest().log(Status.INFO, "Read Data From Excel");
		String cname = es.getDataFromExcel("Campaigns", 1, 0);
		String cstatus = es.getDataFromExcel("Campaigns", 1, 1);
		String tsize = es.getDataFromExcel("Campaigns", 1, 2);
		String taud = es.getDataFromExcel("Campaigns", 1, 4);
		String des = es.getDataFromExcel("Campaigns", 1, 5);

		// Home Page
		UtilityClassObject.getTest().log(Status.INFO, "Navigate To HomePage");
		HomePage hp = new HomePage(driver, ws);
		hp.getCreateBtn().click();

		// Campaigns Page
		UtilityClassObject.getTest().log(Status.INFO, "Navigate To CampaignPage");
		CampaignsPage ph = new CampaignsPage(driver);
		ph.campaignsToApp(cname, cstatus, tsize, taud, des);

		UtilityClassObject.getTest().log(Status.INFO, "Getting Message");
		Thread.sleep(1000);
		WebElement msg = hp.getMsg();
		boolean message = msg.getText().contains("Successfully");

		// Assert.assertTrue(message);
		Assert.assertEquals(message, true);
	}

	@Test(groups = "regressionTest")
	public void deleteTest() throws Throwable {

		// Home Page
		UtilityClassObject.getTest().log(Status.INFO, "Navigate To HomePage");
		HomePage hp = new HomePage(driver, ws);
		hp.getDeleteBtn().click();
		hp.getDeletePopup().click();

		UtilityClassObject.getTest().log(Status.INFO, "Getting Message");
		Thread.sleep(1000);
		WebElement msg = hp.getMsg();
		boolean message = msg.getText().contains("Successfully Deleted");

		// Assert.assertTrue(message);
		Assert.assertEquals(message, true);
	}
}