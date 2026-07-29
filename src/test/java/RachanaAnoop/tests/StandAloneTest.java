package RachanaAnoop.tests;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import RachanaAnoop.TestComponents.BaseTest;
import RachanaAnoop.pageobjects.CartPage;
import RachanaAnoop.pageobjects.CheckoutPage;
import RachanaAnoop.pageobjects.ConfirmationPage;
import RachanaAnoop.pageobjects.LandingPage;
import RachanaAnoop.pageobjects.OrderPage;
import RachanaAnoop.pageobjects.ProductCatalogue;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import RachanaAnoop.TestComponents.Retry;
public class StandAloneTest extends BaseTest {

	
	//String productName= "IPHONE 13 PRO";
	//String countryName="india";
	
	@Test(dataProvider="getData", groups={"purchase"}, retryAnalyzer= Retry.class)
	public void StandAloneTest(HashMap<String, String> input) throws IOException, InterruptedException 
	{

	//no longer required.coz handled in base test .. i have @BeforeMethod. it will execute first.LandingPage landingPage = launchApplication();
		
		ProductCatalogue productCatalogue=landingPage.loginApplication(input.get("email"),input.get("password"));
		Thread.sleep(4000);
		
		//ProductCatalogue productCatalogue = new ProductCatalogue(driver);
		//i can write the above object creation in my page objects itself
		
		List<WebElement> products= productCatalogue.getProductList();
		productCatalogue.addProductToCart(input.get("productName"));
		CartPage cartPage=productCatalogue.goToCartPage(); //product catalogue instaed of  abstract components because child class has access to parent class
		
		//CartPage cartPage = new CartPage(driver);
		Boolean matchFlag =cartPage.verifyProductDisplay(input.get("productName"));	
		Assert.assertTrue(matchFlag);  //no assertions should be written in page object file
	    CheckoutPage checkoutPage=cartPage.checkOut();
	    
	    checkoutPage.selectCountry(input.get("country"));
	    ConfirmationPage confirmationPage= checkoutPage.placeOrder();
	    
	    String confirmMessage = confirmationPage.getConfirmMessage();
	    Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
	    
	    	
	}
	
	//to verify if IPHONE 13 PRO is displayed in the orders page
	//in previous test i place order
	//now i should run this test only after previous test i.e placing order
	
	
	@Test(dependsOnMethods= {"StandAloneTest"},dataProvider="getData")
	public void OrderHistory(HashMap<String,String> input) throws IOException, InterruptedException 
	{    
	    
		ProductCatalogue productCatalogue=landingPage.loginApplication(input.get("email"),input.get("password"));  
	    
	    //write orders click in abstract components because it is common and create a page object class for orders page
		
		OrderPage orderPage = productCatalogue.goToOrderPage(); //I CAN USE ANY PAGE OBJECT like product catalogue
		Assert.assertTrue(orderPage.verifyOrderDisplay(input.get("productName")));
	} 
	    
	
	/*@DataProvider
	public Object[][] getData()
	{
		return new Object[][] {{"rachanams60@gmail.com","*@*Google001","IPHONE 13 PRO", "india"},{"anaira@ggmail.com","Anaira1234","ZARA COAT 3", "india"}};	    
	    
	}*/
	//public void StandAloneTest(String email, String password, String productName, String country)
	//ProductCatalogue productCatalogue=landingPage.loginApplication(email,password);
	
	
	
	@DataProvider
	public Object[][] getData() throws IOException
	{
		
		List<HashMap<String, String>> hash = getJsonDataToMap(System.getProperty("user.dir")
                +"//src//test//java//RachanaAnoop//data//StandAlone.json");
		
		return new Object[][] {{hash.get(0)},{hash.get(1)}};	    
	    
	}

	

}
