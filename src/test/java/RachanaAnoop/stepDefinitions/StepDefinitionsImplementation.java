package RachanaAnoop.stepDefinitions;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;



import RachanaAnoop.TestComponents.BaseTest;
import RachanaAnoop.pageobjects.CartPage;
import RachanaAnoop.pageobjects.CheckoutPage;
import RachanaAnoop.pageobjects.ConfirmationPage;
import RachanaAnoop.pageobjects.LandingPage;
import RachanaAnoop.pageobjects.ProductCatalogue;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinitionsImplementation extends BaseTest {
	
	
	public LandingPage landingPage;
	public ProductCatalogue productCatalogue;
	public ConfirmationPage confirmationPage;
	
	
	 @Given ("I landed on Lets Shop page")
	 public void I_landed_on_Lets_Shop_page() throws IOException
	 {
		landingPage= launchApplication();
		 
	 }
	 
	 @Given ("^Logged in with username (.+) and password (.+)$")
	 public void Logged_in_with_username_and_password(String username, String password)
	 {
		  productCatalogue=landingPage.loginApplication(username,password);
	 }

	 @When  ("^I add product (.+) from Cart$")
	 public void I_add_product_from_Cart(String productName)
	 {
		 List<WebElement> products= productCatalogue.getProductList();
		 productCatalogue.addProductToCart(productName);
	 }
	 
	 @And ("^checkout (.+) by selecting the country (.+) and submit the order$") 
	 public void checkout_by_selecting_the_country_and_submit_the_order(String productName, String country)
	 {
		 CartPage cartPage=productCatalogue.goToCartPage();
		 Boolean matchFlag =cartPage.verifyProductDisplay(productName);	
	     Assert.assertTrue(matchFlag);  
		 CheckoutPage checkoutPage=cartPage.checkOut();
		 checkoutPage.selectCountry(country);
		 confirmationPage= checkoutPage.placeOrder();
		 
	 }
	 
	 @Then ("{string} message is displayed on confirmation page")
	 public void message_is_displayed_on_confirmation_page(String string) 
	 {
		 String confirmMessage = confirmationPage.getConfirmMessage();
		 Assert.assertTrue(confirmMessage.equalsIgnoreCase(string));
	 }
	 
	 
	 
}
