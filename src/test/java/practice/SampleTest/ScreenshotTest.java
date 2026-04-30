package practice.SampleTest;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.generic.BaseUtility.BaseClassTest;
import com.generic.objectrepositoryUtiltiy.CampaignsPage;
import com.generic.objectrepositoryUtiltiy.HomePage;

@Listeners(com.generic.ListenerUtility.ListenerImpClass.class)
public class ScreenshotTest extends BaseClassTest {

	@Test(retryAnalyzer = com.generic.ListenerUtility.RetryListenerImp.class)
	public void ninzaCRM_test() throws Throwable {

		// Read TestScript Data from Excel File
		String cname = es.getDataFromExcel("Campaigns", 1, 0);
		String cstatus = es.getDataFromExcel("Campaigns", 1, 1);
		String tsize = es.getDataFromExcel("Campaigns", 1, 2);
		String taud = es.getDataFromExcel("Campaigns", 1, 4);
		String des = es.getDataFromExcel("Campaigns", 1, 5);

		// Home Page
		HomePage hp = new HomePage(driver, ws);
		hp.getCreateBtn().click();

		// Campaigns Page
		CampaignsPage ph = new CampaignsPage(driver);
		ph.campaignsToApp(cname, cstatus, tsize, taud, des);

		Thread.sleep(1000);
		WebElement msg = hp.getMsg();
		boolean message = msg.getText().contains("Successfully");

		Assert.assertEquals(message, true);

	}

}
