package org.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	
WebDriver driver=null;
	
	@FindBy(id="user-name")
	private WebElement usernameField;
	
	@FindBy(id="password")
	private WebElement passwordField;
	
	@FindBy(id="login-button")
	private WebElement loginButton;
	
	
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}
	
	public void enterUsername(String username) {
		usernameField.sendKeys(username);	
	}
	
	public void enterPassword(String password) {
		passwordField.sendKeys(password);	
	}
	
	public void clicOnLoginButton() {
		loginButton.click();	
	}


}
