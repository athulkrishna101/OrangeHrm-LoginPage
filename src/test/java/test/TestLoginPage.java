package test;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseClass;
import Pages.LoginPage;
import Utils.ConfigReader;

public class TestLoginPage extends BaseClass{
	@Test(priority=1)
	void validLogin() throws IOException {
		
		ConfigReader d = new ConfigReader(); 
		LoginPage lp = new LoginPage(driver);
		
		lp.login(d.getProperties("validusername"),d.getProperties("validpass"));
		
		String actualUrl = driver.getCurrentUrl();
		String expectedUrl = "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";
		Assert.assertEquals(actualUrl, expectedUrl,"The login is blocked");
	}
	@Test(priority=2)
	void emptyLogin() {
		LoginPage lp = new LoginPage(driver);
		lp.login("", "");
		
		

}
	@Test(priority=3)
	void invalidLogin() {
		LoginPage lp = new LoginPage(driver);
		
		lp.login("agjhsj", "athul");
		
		String actualUrl = driver.getCurrentUrl();
		
		Assert.assertTrue(actualUrl.contains("login"),"Test faild");
		
		
		
		
	}
}
		
		
		
		
