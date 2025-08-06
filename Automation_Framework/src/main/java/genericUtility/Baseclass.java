package genericUtility;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import objectRepository.HomePage;
import objectRepository.LoginPage;
import objectRepository.WelcomePage;

public class Baseclass {
	
	public static ExtentReports ereport;
	public static WebDriver driver;
	public static ExtentTest test;
	
	public Excelutility eutil=new Excelutility();
	public FileUtility futil=new FileUtility();
	public WebDriverUtility wutil=new WebDriverUtility();
	public JavaUtility jutil=new JavaUtility();// Here we are creating object for jvautility class to use timestamp
	
	@BeforeSuite
	public void reportConfiguration() {
		ExtentSparkReporter spark=new ExtentSparkReporter("./HTLM_reports/ExtentReport_"+jutil.getSystemTime()+".html");
		ereport=new ExtentReports();
		ereport.attachReporter(spark);
	}
	@BeforeClass
	public void openBrowser() throws IOException {
		driver=new ChromeDriver();
		wutil.maximize(driver);
		driver.get(futil.getDataFromProperty("URL"));
	}
	@AfterClass
	public void closeBrowser() {
		driver.quit();
		
	}
	@BeforeMethod
	public void login() throws IOException {
		WelcomePage wp=new WelcomePage(driver);
		wp.getLogin().click();
		
		LoginPage lp=new LoginPage(driver);
		lp.getEmailTextField().sendKeys(futil.getDataFromProperty("Email"));
		lp.getPasswordTextField().sendKeys(futil.getDataFromProperty("Password"));
		lp.getLoginButton().click();
	}
	@AfterMethod
	public void logout() {
		HomePage hp=new HomePage(driver);
		hp.getLogout().click();
	}
	
	@AfterSuite
	public void reportBackup() {
		ereport.flush();
		
	}
}
