package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;
import pages.LoginPage;

public class InvalidLoginTest extends BaseTest {
	
	@Test
	public void verifyLoginWithInvalidCredentials() 
	{
		String expectedError="Warning: No match for E-Mail Address and/or Password.";
		HomePage hp= new HomePage(driver);
		hp.clickMyAccount();
		LoginPage lp= hp.clickLogin();
		lp.inputEmail("abc@gmail.com");
		lp.inputPassword("Test5585");
		lp.clickLogin();
		String actError=lp.getWarningMsg();
		
		Assert.assertEquals(actError, expectedError);
	}

}
