package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class EnterPayementDetails {
	WebDriver driver;
	
	
	public EnterPayementDetails(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//input[@id='card']")
	WebElement txtCardNumber;
	
	@FindBy(xpath="//input[@id='expiry']")
	WebElement txtExpiryDate;
	
	@FindBy(xpath="//input[@id='cvc']")
	WebElement txtCVCNo;
	
	@FindBy(xpath="//input[@id='name']")
	WebElement txtName;
	
	@FindBy(xpath = "//button[@id='submit-btn']")
	WebElement payButton;
	
	
	public void enterCardDetails(String cardNumber) {
		txtCardNumber.sendKeys(cardNumber);		
	}
	
	public void enterExpirydate(String expiryDate) {
		txtExpiryDate.sendKeys(expiryDate);		
	}
	
	public void enterCVC(String cvcNumber) {
		txtCVCNo.sendKeys(cvcNumber);		
	}
	
	public void enterName(String nameonCard) {
		txtName.sendKeys(nameonCard);		
	}
	
	
	
	public void clickPayment() {
		// TODO Auto-generated method stub
		payButton.click();
	}
	
}
