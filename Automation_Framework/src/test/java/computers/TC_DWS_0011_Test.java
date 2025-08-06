package computers;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import genericUtility.Baseclass;
import genericUtility.ListenerUtility;
import objectRepository.HomePage;

@Listeners(ListenerUtility.class)
public class TC_DWS_0011_Test extends Baseclass{
	@Test
	public void clickdesktop() {

		HomePage hp=new HomePage(driver);
		WebElement comp = hp.getComputers();
		wutil.mousehover(driver, comp);
		hp.getDesktop().click();
		Assert.assertEquals(driver.getTitle(),"Demo Web Shop. Desktops","Desktop page is not displayed");
		test.log(Status.PASS, "Desktop page is displayed");
		
	}
}
