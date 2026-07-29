package RachanaAnoop.tests;


	
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.interactions.Actions;
	import org.openqa.selenium.support.ui.ExpectedConditions;
	import org.openqa.selenium.support.ui.WebDriverWait;
	import org.testng.Assert;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;

	import RachanaAnoop.TestComponents.BaseTest;
import RachanaAnoop.TestComponents.Retry;
import RachanaAnoop.pageobjects.CartPage;
	import RachanaAnoop.pageobjects.CheckoutPage;
	import RachanaAnoop.pageobjects.ConfirmationPage;
	import RachanaAnoop.pageobjects.LandingPage;
	import RachanaAnoop.pageobjects.ProductCatalogue;

	import java.io.IOException;
	import java.time.Duration;
	import java.util.List;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;

	public class ErrorValidations extends BaseTest  {

		@Test(groups={"ErrorHandling"},retryAnalyzer=Retry.class)
		public void errorValidation() throws IOException, InterruptedException 
		{
		
		
		//div[@class='ng-tns-c4-12 ng-star-inserted ng-trigger ng-trigger-flyInOut ngx-toastr toast-error']
		//write the css in landing page
		//using Pagefactory
		
		landingPage.loginApplication("rachanams@gmail.com", "Google");
		Assert.assertEquals("Incorrect email or password." , landingPage.getErrorMessage());
		
		
		}		
		    
		    
		    
	}	    
		    
		    
		    
		    
		    
		    
		    
		    
		

	

