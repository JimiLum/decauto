package com.LuminarSaucedemo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	WebDriver driver;
	@FindBy(name="user-name") WebElement user;
	@FindBy(name="password") WebElement pass;
	@FindBy(name="login-button") WebElement loginbtn;
	
	
	public LoginPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}


	//action methods
	public void verifyLogin(String username,String pwd) {
		user.sendKeys(username);
		pass.sendKeys(pwd);
		loginbtn.click();
	}
	
	public String verifyTitle() {
		
		return driver.getTitle();
	}

}
