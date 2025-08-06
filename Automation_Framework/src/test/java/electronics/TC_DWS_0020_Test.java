package electronics;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import genericUtility.Baseclass;
import genericUtility.ListenerUtility;
import objectRepository.HomePage;

@Listeners(ListenerUtility.class)
public class TC_DWS_0020_Test extends Baseclass{
	@Test
	public void clickonElectronics() {
		HomePage hp=new HomePage(driver);
		hp.getElectronics().click();
		Assert.assertEquals(driver.getTitle(), "Demo Web Shop. Electronics","Electronics page is not displayed");
		test.log(Status.PASS, "Electronics page is displayed");
	}

}
