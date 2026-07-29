package RachanaAnoop.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import RachanaAnoop.abstractComponents.AbstractComponents;

public class CheckoutPage extends AbstractComponents {
	
	WebDriver driver;
	
	public CheckoutPage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	  
    @FindBy(xpath="//input[@placeholder='Select Country']")
    WebElement country;
    
    By results= By.cssSelector(".ta-results");
    
    @FindBy(xpath="(//button[contains(@class,'ta-item')])[2]")
    WebElement selectCountry;
    
    @FindBy(css=".action__submit")
    WebElement placeOrder;
    
    

    public void selectCountry(String countryName)
    {
    	Actions a= new Actions(driver);
    	a.sendKeys(country, countryName).build().perform();//country name should come from test case
    	
    	waitForElementToAppear(results);
    	
    	selectCountry.click();
    	a.scrollToElement(placeOrder).build().perform();
    	}
    
    public ConfirmationPage placeOrder()
    {
    	waitForWebElementToAppear(placeOrder);
    	placeOrder.click();//im sure that it will land on confirmation page . so next ill create the object
    	ConfirmationPage confirmationPage= new ConfirmationPage(driver);
   	    return confirmationPage;
    }
}
