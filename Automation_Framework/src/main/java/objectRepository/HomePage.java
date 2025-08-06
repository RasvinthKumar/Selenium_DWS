package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	@FindBy(linkText = "Log out")
	private WebElement logout;
	
	@FindBy(partialLinkText = "BOOKS")
	private WebElement books;
	
	@FindBy(partialLinkText = "COMPUTERS")
	private WebElement computers;
	
	@FindBy(partialLinkText = "Desktops")
	private WebElement desktop;
	
	@FindBy(partialLinkText = "ELECTRONICS")
	private WebElement electronics;
	
	@FindBy(partialLinkText = "JEWELRY")
	private WebElement jewelry;
	
	@FindBy(id = "products-orderby")
	private WebElement sortby;
	
	
	 public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);	}

	public WebElement getLogout() {
		return logout;
	}

	public WebElement getBooks() {
		return books;
	}

	public WebElement getComputers() {
		return computers;
	}

	public WebElement getElectronics() {
		return electronics;
	}

	public WebElement getDesktop() {
		return desktop;
	}

	public WebElement getJewelry() {
		return jewelry;
	}

	public WebElement getSortby() {
		return sortby;
	}
	 
	 
}
