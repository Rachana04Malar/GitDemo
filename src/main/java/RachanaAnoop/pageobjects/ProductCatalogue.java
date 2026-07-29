package RachanaAnoop.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import RachanaAnoop.abstractComponents.AbstractComponents;

public class ProductCatalogue extends AbstractComponents {
	
	WebDriver driver;
	
	public ProductCatalogue(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	
	//List<WebElement> allProducts=driver.findElements(By.cssSelector(".col-lg-4"));
    @FindBy(css=".col-lg-4")
    List<WebElement> allProducts;  //if i need a webelement in my action classes then i use page factory
                                   //if i want locator in my action class then i use By.... 
    By productsBy= By.cssSelector(".mb-3");
    By toastMessage= By.cssSelector("#toast-container");
    
    public List<WebElement> getProductList()
    {
    	waitForElementToAppear(productsBy); //wait
    	return allProducts;
    }
    
    public WebElement getProductByName(String productName)
    {
    	 WebElement prod= allProducts.stream().filter(product->product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElse(null);
         return prod;
    }
    
    public void addProductToCart(String productName)
    {
    	WebElement prod= getProductByName(productName);
    	prod.findElement(By.cssSelector(".card-body button:last-of-type" )).click();
    	waitForElementToAppear(toastMessage);
    	
    }
    
}
