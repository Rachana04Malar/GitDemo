 package RachanaAnoop.TestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import RachanaAnoop.pageobjects.LandingPage;

public class BaseTest {
	
	
	public WebDriver driver; //global variable
	//below instead of WebDriver driver=new ChromeDriver();  ..i can directly say driver=new ChromeDriver()
	public LandingPage landingPage; //these two because other class can also acceess this
	
	public WebDriver initializeDriver() throws IOException
	{
		Properties prop= new Properties();
		FileInputStream fis= new FileInputStream(System.getProperty("user.dir")+"//src//main//java/RachanaAnoop//resources//GlobalData.properties");
		//"C:\Users\anoop\eclipse-workspace\SeleniumFrameworkDesign\src\main\java\RachanaAnoop\resources\GlobalData.properties"
		//also give two double forward slash so that java will identify it as path
		
		prop.load(fis);
		//String browserName= prop.getProperty("browser");
		
		
		  String browserName= System.getProperty("browser")!=null ? System.getProperty("browser"):prop.getProperty("browser");
		  System.out.println("Browser received = " + browserName);
		
		if(browserName.contains("chrome"))
		{
		  // driver=new ChromeDriver();
			
			/*ChromeOptions options = new ChromeOptions();
			options.addArguments("headless");
			driver=new ChromeDriver(options);*/
			
			ChromeOptions options = new ChromeOptions();
			if(browserName.contains("headless"))
			{
				options.addArguments("headless");
			}
			
			driver=new ChromeDriver(options);
			driver.manage().window().setSize(new Dimension(1440,990));
		}
		
		else if(browserName.equalsIgnoreCase("firefox"))
		{
		   driver=new FirefoxDriver();
		}
		
		else if(browserName.equalsIgnoreCase("edge"))
		{
	        driver=new EdgeDriver();
		}
		
		//maximize and wait i can put here because it is common forany driver
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		return driver;
	}
	
	
	  public List<HashMap<String, String>> getJsonDataToMap(String filePath) throws IOException
	{
		//read json to string
		String jsonContent= FileUtils.readFileToString(new File(filePath), StandardCharsets.UTF_8);
		
	   //convert string to hashmap
		ObjectMapper mapper= new ObjectMapper();
		
		List<HashMap<String,String>> data =	mapper.readValue(jsonContent, new TypeReference<List<HashMap<String,String>>>(){});		
		
		return data;
		
	}
	  
	  
	  public String getScreenshot(String testCaseName, WebDriver driver) throws IOException
      {
		  File source = ((TakesScreenshot) driver). getScreenshotAs(OutputType.FILE);
		  File myPath= new File(System.getProperty("user.dir")+"//reports//" + testCaseName + ".png");
		  FileUtils.copyFile(source,myPath);
		  return System.getProperty("user,dir")+"//reports//" + testCaseName + ".png";
	  }
	  
	  
	     @BeforeMethod(alwaysRun=true)
		public LandingPage launchApplication() throws IOException
		{
			driver= initializeDriver();
			landingPage= new LandingPage(driver);
			landingPage.navigateTo();
			return landingPage; //im returning these objects because i have to catch them in my test case
		}
	

	   /* @AfterMethod
		public void tearDown()
		{
			driver.close();;
		}
	     */

}
