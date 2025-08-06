package computers;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import genericUtility.Baseclass;
import genericUtility.ListenerUtility;
import objectRepository.HomePage;

@Listeners(ListenerUtility.class)
public class TC_DWS_0010_Test extends Baseclass{
	@Test
	public void clickonComputers()
	{
		HomePage hp=new HomePage(driver);
		hp.getComputers().click();
		Assert.assertEquals(driver.getTitle(), "Demo Web Shop. Computers","Computers page is displayed");
		test.log(Status.PASS, "Computers page is displayed");
	}
}
