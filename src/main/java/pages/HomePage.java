package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

	WebDriver driver;
	
	public HomePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	// Locators
	@FindBy(xpath ="(//img[@alt='Samsung Galaxy S23 Ultra'])[1]")	
	@CacheLookup
	WebElement samsungGalaxy;
	
	// reusable methods
	public void clickOnsamsungGalaxy() {
		// driver.findElement(iPhone15ProMax).click();
		samsungGalaxy.click();
	}

	

	
}
