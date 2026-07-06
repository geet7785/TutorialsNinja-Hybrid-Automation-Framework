package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	private WebDriver driver;
	
	public HomePage(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(linkText="Login")
	private WebElement loginLink;
	
	@FindBy(xpath="//span[text()='My Account']")
	private WebElement myAccountDrp;
	
	@FindBy(name="search")
	private WebElement searchInput;
	
	@FindBy(xpath="//i[@class='fa fa-search']")
	private WebElement searchBtn;
	
	public LoginPage clickLogin() 
	{
		loginLink.click();
		return new LoginPage(driver);
	}
	
	public void clickMyAccount() 
	{
		myAccountDrp.click();
		
	}
	
	public void enterProduct(String product) 
	{
		searchInput.sendKeys(product);
	}
	
	public void clickSearchButton() 
	{
		searchBtn.click();
	}
	
	public boolean isLoginDisplayed() 
	{
		myAccountDrp.click();
		return loginLink.isDisplayed();
	}

}
