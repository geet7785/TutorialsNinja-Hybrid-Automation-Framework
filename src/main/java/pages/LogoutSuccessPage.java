package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LogoutSuccessPage {
	private WebDriver driver;
	
	public LogoutSuccessPage(WebDriver driver) 
	{
		this.driver= driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(linkText="Continue")
	private WebElement continueBtn;
	
	public HomePage clickContinue() 
	{
		continueBtn.click();
		return new HomePage(driver);
	}

}
