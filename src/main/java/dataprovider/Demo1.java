package dataprovider;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Demo1 {
	
	@SuppressWarnings("deprecation")
	@Test(dataProvider="logincreds")
	  public void Demo(String Search) throws InterruptedException {

		  WebDriver driver= new ChromeDriver();
		 driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		  driver.manage().window().maximize();
		  driver.get("https://www.flipkart.com/");
		  Thread.sleep(5000);
		  driver.findElement(By.xpath("//span[@class=\"b3wTlE\"]")).click();
		  Thread.sleep(5000);
		  driver.findElement(By.xpath("//input[@placeholder=\"Search for Products, Brands and More\"]")).sendKeys(Search);
		driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
		
		
		  
	  }
	  
	  
		  @DataProvider(name="logincreds")
			  public Object[][] testData(){
				  Object[][] obj= {{"shoe"},{"Shirt"},{"Camera"}};
				  return obj;
			  }		
		  }


