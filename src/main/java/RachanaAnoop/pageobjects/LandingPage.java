 package RachanaAnoop.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import RachanaAnoop.abstractComponents.AbstractComponents;




public class LandingPage extends AbstractComponents{
	
	WebDriver driver;
	
	public LandingPage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}

	
	//WebElement email= driver.findElement(By.id("userEmail"));
	//page factory is used instead of driver.findelement...
	//PageFactory
	
	@FindBy(id="userEmail")
	WebElement email;
	
	@FindBy(id="userPassword")
	WebElement passwordElement;
	
	@FindBy(id="login")
	WebElement login;
	
	@FindBy(css="[class*='flyInOut']")
	WebElement errorMessage;
	
	
	//these are my action methods
	public void navigateTo()
	{
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
	}
	
	public ProductCatalogue loginApplication(String userEmail, String userPassword)
	{
		email.sendKeys(userEmail);
		passwordElement.sendKeys(userPassword);
		login.click(); // im sure that it will land on product catalogue page . so next ill create the object
	
		ProductCatalogue productCatalogue = new ProductCatalogue(driver);
		return productCatalogue; //im returning these objects because i have to catch them in my test case
	}
	
	public String getErrorMessage()

       {
		waitForWebElementToAppear(errorMessage);
		return errorMessage.getText();   //but it takes few second to appear	
		 
		
		}
}
