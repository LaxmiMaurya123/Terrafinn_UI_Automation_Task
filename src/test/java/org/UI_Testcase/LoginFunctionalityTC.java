package org.UI_Testcase;

import java.io.IOException;

import org.GenericUtils.ReuseableMethods;
import org.Pages.LoginPage;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class LoginFunctionalityTC {
	WebDriver driver=null;
	LoginPage lp;

	@BeforeClass
	public void setup() throws IOException {
		String url = ReuseableMethods.getPropertyValue("url");
		driver = ReuseableMethods.launchDriver("Chrome", url);
	}
	
	@Test(priority=1)
	public void verifyLoginPageTitle() {
		String actualTitle = driver.getTitle().trim();
		String expectedTitle = "Swag Labs";
		Assert.assertEquals(actualTitle, expectedTitle);
	}
	
	
	@Test(priority=2)
	public void verifyFunctionalityWithVariousCombination() {
		
		lp=new LoginPage(driver);
		lp.enterUsername("standard_user");
		lp.enterPassword("secret_sauce");
		lp.clicOnLoginButton();
		
		String actualTitle = driver.getCurrentUrl().trim();
		String expectedTitle = "https://www.saucedemo.com/v1/inventory.html";
		Assert.assertEquals(actualTitle, expectedTitle);

	}



}
