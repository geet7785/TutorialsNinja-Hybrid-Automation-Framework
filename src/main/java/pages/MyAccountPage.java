package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MyAccountPage {
private WebDriver driver;
	
	public MyAccountPage(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(linkText="Logout")
	private WebElement logoutLink;
	
	public boolean isLogoutDisplayed() 
	{
		return logoutLink.isDisplayed();
	}
	
	public LogoutSuccessPage clickLogout() 
	{
		logoutLink.click();
		return new LogoutSuccessPage(driver);
		
	}

}
