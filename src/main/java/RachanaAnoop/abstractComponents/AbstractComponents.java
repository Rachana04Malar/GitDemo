package RachanaAnoop.abstractComponents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import RachanaAnoop.pageobjects.CartPage;
import RachanaAnoop.pageobjects.OrderPage;

public class AbstractComponents {

	WebDriver driver;
	 
	public AbstractComponents(WebDriver driver)
	{
		this.driver=driver;
        PageFactory.initElements(driver,this);
	} 
	
	@FindBy(css="button[routerlink='/dashboard/cart']")
	WebElement cartHeader;
	
	@FindBy(css="button[routerlink='/dashboard/myorders']")
	WebElement orderheader;

	public void waitForElementToAppear(By findBy)
	{
	WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(8));  //uses locator as input
	wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
	}
	
	public void waitForWebElementToAppear(WebElement findBy)
	{
	WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(8)); //uses webelemnt as input
	wait.until(ExpectedConditions.visibilityOf(findBy));
	}
	
	public CartPage goToCartPage()
	{ 
		//cart page is here in abstract because if we observe in the webpage home, orders, cart and webpage are seen in all pages . so its common. 
		cartHeader.click();
        CartPage cartPage = new CartPage(driver);
        return cartPage;
	}
	
	public OrderPage goToOrderPage()
	{ 
		//cart page is here in abstract because if we observe in the webpage home, orders, cart and webpage are seen in all pages . so its common. 
		orderheader.click();
		OrderPage orderPage = new OrderPage(driver);
        return orderPage;
	}
	
}
