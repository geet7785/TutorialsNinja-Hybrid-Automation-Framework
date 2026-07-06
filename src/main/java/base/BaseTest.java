package base;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import factory.DriverFactory;

public class BaseTest {
	protected WebDriver driver;
	
	@BeforeMethod
	public void setUp() throws IOException 
	{
		DriverFactory df= new DriverFactory();
		driver=df.initializeDriver();
	}
	
	@AfterMethod
	public void tearDown() 
	{
		if(driver != null) 
		{
			driver.quit();
		}
	}

}
