package genericUtility;

import java.io.File;
import java.io.IOException;
import java.util.Set;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.Alert;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;
/**
 * @author Rasvinth
 */
public class WebDriverUtility 
	/**
	 * This method will maximize the window
	 * @param driver
	 */
	{
	public void maximize(WebDriver driver) {
		driver.manage().window().maximize();
	}
	/**
	 * This will minimize the window
	 * @param driver
	 */
	public void minimize(WebDriver driver) {
		driver.manage().window().minimize();
	}
	/**
	 * This will MoveToElement
	 * @param driver
	 * @param element
	 */
	public void mousehover(WebDriver driver,WebElement element) {
		Actions act=new Actions(driver);
		act.moveToElement(element).perform();
	}
	/**
	 * This will scroll to webelement
	 * @param driver
	 * @param element
	 */
	public void scrolltoelement(WebDriver driver,WebElement element) {
		Actions act=new Actions(driver);
		act.scrollToElement(element).perform();
	}
	/**
	 * This will scroll the bar based on x and y value
	 * @param driver
	 * @param x
	 * @param y
	 */
	public void scrollbyoffset(WebDriver driver,int x,int y)
	{
		Actions act=new Actions(driver);
		act.scrollByAmount(x, y).perform();
	}
	/**
	 * This will select the drop down by index value
	 * @param element
	 * @param index
	 */
	public void selectDropDown(WebElement element,int index) {
		Select sel=new Select(element);
		sel.selectByIndex(index);
	}
	/**
	 * This will select the drop down by  value
	 * @param element
	 * @param value
	 */
	public void selectDropDown(WebElement element,String value) {
		Select sel=new Select(element);
		sel.selectByValue(value);
		
	}
	/**
	 * This will select the drop down by visible text
	 * @param text
	 * @param element
	 */
	public void selectDropDown(String text,WebElement element) {
		Select sel=new Select(element);
		sel.selectByVisibleText(text);
	}
	/**
	 * This will switch to iframe by index value present inside <iframe> tag
	 * @param driver
	 * @param index
	 */
	public void switchToFrame(WebDriver driver,int index) {
		driver.switchTo().frame(index);
	}
	/**
	 * This will switch to iframe by name or id's value present inside <iframe> tag
	 * @param driver
	 * @param nameORid
	 */
	public void switchToFrame(WebDriver driver,String nameORid) {
		driver.switchTo().frame(nameORid);
	}
	/**
	 * This will switch to iframe by webelemnt present inside <iframe> tag
	 * @param driver
	 * @param element
	 */
	public void switchToFrame(WebDriver driver,WebElement element) {
		driver.switchTo().frame(element);
	}
	/**
	 * This will switch to Alert to manage popups
	 * @param driver
	 * @return
	 */
	public Alert switchToAlert(WebDriver driver) {
		return	driver.switchTo().alert();
	}
	/**
	 * This will take screenshot and also we called javautility for time stamp
	 * @param driver
	 * @throws IOException
	 */
	public void getPhoto(WebDriver driver) throws IOException {
		
		JavaUtility ju= new JavaUtility();//here we creating object for javautility class for time stamp
		
		TakesScreenshot ts=(TakesScreenshot) driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("./screenshots/"+ju.getSystemTime()+"image.png");
		FileHandler.copy(temp, dest);
	}/**
	 * This will switch to window if URL matches the if condition
	 * @param driver
	 * @param expTitle
	 */
	public void switchToWindow(String expUrl,WebDriver driver) {
		Set<String> allWindowIds = driver.getWindowHandles();
		for(String ids:allWindowIds) {
			driver.switchTo().window(ids);
			String actTitles = driver.getTitle();
			if(actTitles.contains(expUrl)) {
				break;
			}
		}
	}
	/**
	 * This will switch to window if title matches the if condition
	 * @param driver
	 * @param expTitle
	 */
	public void switchToWindow(WebDriver driver,String expTitle) {
		Set<String> allWindowIds = driver.getWindowHandles();
		for(String ids:allWindowIds) {
			driver.switchTo().window(ids);
			String actTitles = driver.getTitle();
			if(actTitles.contains(expTitle)) {
				break;
			}
		}
	}
}
