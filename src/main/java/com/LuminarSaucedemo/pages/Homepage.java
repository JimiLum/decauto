package com.LuminarSaucedemo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Homepage {
	@FindBy(css = ".app_logo") WebElement heading;
	
	
	public Homepage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		PageFactory.initElements(driver, this);
	}


	//actionmethod
	public boolean verifyHeading() {
		return heading.isDisplayed();
	}

}
