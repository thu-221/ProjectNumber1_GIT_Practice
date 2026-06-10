package tests;

import org.testng.Assert;
import org.testng.annotations.Test; 

import base.BaseTest;
import pages.Loginpage;

public class LoginTest extends BaseTest {
	
	@Test(priority=1)
	public void invalidcredentials() throws InterruptedException
	{
		Loginpage  login = new Loginpage(driver, wait);
		login.EnterUserPassSign("invaliduser", "invalidpass");
		
		Assert.assertEquals(driver.getCurrentUrl(),"https://sauce-demo.myshopify.com/account/login", "Error: user should not be logg with invalid credentials");
	}
	@Test(priority=2)
	public void emptycredentials() throws InterruptedException
	{
		Loginpage login1 = new Loginpage(driver, wait);
		login1.EnterUserPassSign("", "");
		Assert.assertTrue(driver.getCurrentUrl().contains("myshopify.com"), "Error: user should not be logg with empty textfield");
	}
	
	
	@Test(priority=3)
	public void validuserEmptypass() throws InterruptedException
	{
		Loginpage login2 = new Loginpage(driver,wait);
				login2.EnterUserPassSign("invaliduser", "");
				Assert.assertTrue(driver.getCurrentUrl().contains("myshopify.com"), "Error: user should not be logg with invalid username and " +
						 "empty password textfield");
	}
	
	@Test(priority=4)
	public void validcredentials() throws InterruptedException
	{
		Loginpage login3 = new Loginpage(driver, wait);
		login3.EnterUserPassSign("Validusername", "Validpassword");
		Assert.assertTrue(driver.getCurrentUrl().contains("myshopify.com"), "Pass: user should be logg with valid credentials");
	}
	
	@Test(priority=5)
	public void validusernameInvalidPassword() throws InterruptedException
	{
		Loginpage login4 = new Loginpage(driver, wait);
		login4.EnterUserPassSign("Validusername", "Inalidpassword");
		Assert.assertTrue(driver.getCurrentUrl().contains("myshopify.com"), "Pass: user should be logg with valid credentials");
	}
	
	@Test(priority=6)
	public void validusernameEmptyPassword() throws InterruptedException
	{
		Loginpage login4 = new Loginpage(driver, wait);
		login4.EnterUserPassSign("Validusername", " ");
		Assert.assertTrue(driver.getCurrentUrl().contains("myshopify.com"), "Error: user should not be logg with empty password");
	}
	
	

}
