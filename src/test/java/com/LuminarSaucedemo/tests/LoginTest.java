package com.LuminarSaucedemo.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.LuminarSaucedemo.base.Baseclass;
import com.LuminarSaucedemo.pages.LoginPage;

public class LoginTest extends Baseclass{
	LoginPage lp;
	@Test
	public void loginVerification() {
		lp=new LoginPage(driver);
		lp.verifyLogin("standard_user", "secret_sauce");
	}
	
	@Test
	public void titleVerification() {
		String title=lp.verifyTitle();
		Assert.assertEquals(title, "Swag Lags");
	}

}
