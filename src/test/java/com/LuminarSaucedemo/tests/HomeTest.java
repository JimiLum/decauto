package com.LuminarSaucedemo.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.LuminarSaucedemo.base.Baseclass;
import com.LuminarSaucedemo.pages.Homepage;
import com.LuminarSaucedemo.pages.LoginPage;

public class HomeTest extends Baseclass{
	LoginPage lp;
	Homepage hp;
	@Test
	public void headingVerification() {
		lp=new LoginPage(driver);
		hp=new Homepage(driver);
		lp.verifyLogin("standard_user", "secret_sauce");
		boolean heading=hp.verifyHeading();
		Assert.assertTrue(heading, "Heading displayed");
	}

}
