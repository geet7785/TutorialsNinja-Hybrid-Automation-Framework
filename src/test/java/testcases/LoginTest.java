package testcases;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import config.ConfigReader;
import pages.HomePage;
import pages.LoginPage;
import pages.MyAccountPage;

public class LoginTest extends BaseTest {
	
	
	
	@Test
	public void verifyValidLogin() throws IOException 
	{
		HomePage hp= new HomePage(driver);
		hp.clickMyAccount();
		LoginPage lp=hp.clickLogin();
		ConfigReader cr= new ConfigReader();
		String email= cr.getEmail();
		String pwd= cr.getPassword();
		MyAccountPage myAcc=lp.login(email, pwd);
		
		Assert.assertTrue(myAcc.isLogoutDisplayed());
		
		
	}

}
