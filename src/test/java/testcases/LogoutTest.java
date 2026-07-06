package testcases;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import config.ConfigReader;
import pages.HomePage;
import pages.LoginPage;
import pages.LogoutSuccessPage;
import pages.MyAccountPage;

public class LogoutTest extends BaseTest {
	
	@Test
	public void verifyLogout() throws IOException 
	{
		HomePage hp= new HomePage(driver);
		hp.clickMyAccount();
		
		ConfigReader cr= new ConfigReader();
		String email= cr.getEmail();
		String pwd= cr.getPassword();
		
		LoginPage lp= hp.clickLogin();
		
		MyAccountPage myAccPage= lp.login(email, pwd);
		
		LogoutSuccessPage lsp= myAccPage.clickLogout();
		
		hp= lsp.clickContinue();
		
		Assert.assertTrue(hp.isLoginDisplayed());
		
		
	}

}
