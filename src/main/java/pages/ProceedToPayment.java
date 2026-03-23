package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProceedToPayment {

	WebDriver driver;
	int qty=3;

	public ProceedToPayment(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//a[@id='checkout-link']")
	WebElement btnproceedPayment;

	
	public void clickProceedPayment() {
		btnproceedPayment.click();
	}
	

}
