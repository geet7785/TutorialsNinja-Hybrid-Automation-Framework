package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;
import pages.LoginPage;

public class LoginWithoutCredentialsTest extends BaseTest {
	
	@Test
	public void verifyLoginWithoutCredentials() 
	{
		String expectedError="Warning: No match for E-Mail Address and/or Password.";
		HomePage hp= new HomePage(driver);
		hp.clickMyAccount();
		
		LoginPage lp= hp.clickLogin();
		lp.clickLogin();
		String actualError= lp.getWarningMsg();
		
		Assert.assertEquals(actualError, expectedError);
	}

}
