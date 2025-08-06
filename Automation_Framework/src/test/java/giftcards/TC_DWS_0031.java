package giftcards;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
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
public class TC_DWS_0031 extends Baseclass{
	@Test
	public void sortBy() throws InterruptedException, EncryptedDocumentException, IOException {

		String price= eutil.getDataFromExcel("Sheet1", 1,3 );
		HomePage hp=new HomePage(driver);
		hp.getJewelry().click();
		WebElement sortby = hp.getSortby();
		wutil.selectDropDown(price, sortby);
		boolean status = driver.findElement(By.xpath("//option[text()='Price: Low to High']")).isSelected();
		Assert.assertEquals(status,true,"not selected");
	    test.log(Status.PASS, "Low to High is selected");
	    
		
	}
}
