package RachanaAnoop.tests;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import RachanaAnoop.pageobjects.LandingPage;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class StandAloneTestMain {

	public static void main(String[] args) throws InterruptedException {
	
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
		
		driver.findElement(By.id("userEmail")).sendKeys("rachanams60@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("*@*Google001");
		driver.findElement(By.id("login")).click();
		
		Thread.sleep(4000);
		
		String productName= "IPHONE 13 PRO";
		List<WebElement> allProducts=driver.findElements(By.cssSelector(".col-lg-4"));
	
 WebElement prod= allProducts.stream().filter(product->product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElse(null);
		//HERE product.findElement means it will search only in that product list.so the scope is limited. and in one product there is one "b" tagname
		    //which has the product name like iphone..etc. so we aare applying findElement only on first product. findFirst means return the first product..and
           //if it returns nothing then null will be stored in variable// now i have my required webelemnt that is iphone. and also if there are multiple 
           //iphone 13 pro then it will return the first one
 System.out.println(prod);
		  
	prod.findElement(By.cssSelector(".card-body button:last-of-type" )).click();
	//last of type means under my filtered product...under card-body i have two buttons..out of that first one
	
	
	//OR BELOW METHOD. PREFERED BY ME 
	/*List<WebElement> allProducts = driver.findElements(By.cssSelector(".col-lg-4"));

List<WebElement> products = allProducts.stream()
    .filter(product -> product.findElement(By.cssSelector("b"))
    .getText().equals("IPHONE 13 PRO"))
    .toList();

products.get(0)
        .findElement(By.cssSelector(".card-body button:last-of-type"))
        .click();*/
	
	
	//
	
	//now until the toast message appears after adding to cart give explicit wait
	
	WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(6));
	wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
	driver.findElement(By.cssSelector("button[routerlink='/dashboard/cart']")).click();
	
	List<WebElement> cartProducts = driver.findElements(By.cssSelector(".cartSection h3"));
	
	Boolean matchFlag = cartProducts.stream().anyMatch(cartProduct->cartProduct.getText().equalsIgnoreCase(productName));
	Assert.assertTrue(matchFlag);
	
	driver.findElement(By.cssSelector(".subtotal button")).click();
	
	Actions a= new Actions(driver);
	a.sendKeys(driver.findElement(By.xpath("//input[@placeholder='Select Country']")), "india");
	
	wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
	
	driver.findElement(By.xpath("(//button[contains(@class,'ta-item')])[2]")).click();
	driver.findElement(By.cssSelector(".action__submit")).click();

	String confirmMessage = driver.findElement(By.cssSelector(".hero-primary")).getText();
	Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
	driver.close();
	
	
	}

}
