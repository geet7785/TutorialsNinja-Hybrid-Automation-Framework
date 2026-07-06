package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
private WebDriver driver;
	
	public LoginPage(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="input-email")
	private WebElement emailTextBox;
	
	@FindBy(id="input-password")
	private WebElement passwordTextBox;
	
	@FindBy(xpath="//input[@value='Login']")
	private WebElement loginBtn;
	
	@FindBy(xpath="//div[@class='alert alert-danger alert-dismissible']")
	private WebElement errorMsg;
	
	public void inputEmail(String email) 
	{
		emailTextBox.sendKeys(email);
	}
	public void inputPassword(String pwd) 
	{
		passwordTextBox.sendKeys(pwd);
	}
	public void clickLogin() 
	{
		loginBtn.click();
		
	}
	public MyAccountPage login(String email, String password) {
	    inputEmail(email);
	    inputPassword(password);
	    clickLogin();
	    return new MyAccountPage(driver);
	}
	
	public String getWarningMsg() 
	{
		return errorMsg.getText();
	}

}
