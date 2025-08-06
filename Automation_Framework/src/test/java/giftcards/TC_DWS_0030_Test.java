package giftcards;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import genericUtility.Baseclass;
import genericUtility.ListenerUtility;
import objectRepository.HomePage;

@Listeners(ListenerUtility.class)
public class TC_DWS_0030_Test extends Baseclass {
	@Test
	public void clickonJewelry() {

		HomePage hp=new HomePage(driver);
		hp.getJewelry().click();
		Assert.assertEquals(driver.getTitle(), "Demo Web Shop. Jewelry","Jewelry page is not displayed");
		test.log(Status.PASS, "Jewelry page is displayed");
	}
}
