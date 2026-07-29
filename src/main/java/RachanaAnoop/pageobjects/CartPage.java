package RachanaAnoop.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
//import org.testng.Assert;

import RachanaAnoop.abstractComponents.AbstractComponents;

public class CartPage extends AbstractComponents {
	
	WebDriver driver;
	public CartPage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
     @FindBy(css=".cartSection h3")
     List<WebElement> cartProducts;
     
     @FindBy(css=".subtotal button")
     WebElement checkOut_Button;
    
     
     public Boolean verifyProductDisplay(String productName)
     {
    	 Boolean matchFlag = cartProducts.stream().anyMatch(cartProduct->cartProduct.getText().equalsIgnoreCase(productName));
         return matchFlag;
     }
     
     public CheckoutPage checkOut()
     {
    	 checkOut_Button.click();
    	 CheckoutPage checkout= new CheckoutPage(driver);
    	 return checkout;
     }

}
