package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import pages.AddtoCart;
import pages.EnterPayementDetails;
import pages.HomePage;
import pages.ProceedToPayment;

public class TC01OrderIPhone {

	private WebDriver driver;

	@BeforeClass
	public void setUp() {

		// set the chrome driver
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();

		driver.manage().window().maximize();
		driver.get("https://vinothqaacademy.com/ecommerce-demo/home.html");

	}

	@Test
	public void verifyUserCanPlaceAndriodphoneOrderSuccessfully() {

		// Home Page
		HomePage homePage = new HomePage(driver);
		homePage.clickOnsamsungGalaxy();

		// SamsungGalaxy Page
		AddtoCart samsungGalaxy = new AddtoCart(driver);
		samsungGalaxy.addQty();
		samsungGalaxy.clickAddtoCart();

		//Proceed to Payment
		ProceedToPayment totalAmount = new ProceedToPayment(driver);
		totalAmount.clickProceedPayment();
		
		//Proceed to enterPayementDetails
		EnterPayementDetails payment = new EnterPayementDetails(driver);
		payment.enterCardDetails("1111222233334444");
		payment.enterExpirydate("08/26");
		payment.enterCVC("232");
		payment.enterName("Automate Testing");
		payment.clickPayment();
		

	}

	String abc = "wert";
	
	
	 @AfterClass 
	 public void tearDown() {
		 driver.quit();
		 }
	 

}
