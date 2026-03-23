package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddtoCart {
	
	WebDriver driver;
	String qty = "3";
	
	public AddtoCart(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	
	@FindBy(id="qty")
	WebElement qtyInput;
	
	public void addQty() {
		qtyInput.clear();
		qtyInput.sendKeys(qty);
	}
	
	
	@FindBy(xpath="//button[normalize-space()='Add to Cart']")
	WebElement addCart;
	
	public void clickAddtoCart() {
		// TODO Auto-generated method stub
		addCart.click();
	}
	
	
	
	
}
