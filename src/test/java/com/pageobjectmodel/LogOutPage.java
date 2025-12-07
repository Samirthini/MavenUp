package com.pageobjectmodel;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.Base_Class;
import com.interfacelements.LogOutInterfaceElements;
import com.pageobjectmanager.PageObjectManager;

public class LogOutPage extends Base_Class implements LogOutInterfaceElements {

	@FindBy(xpath = logout_xpath)
	private   WebElement logout;
		
	public LogOutPage()
	{
		PageFactory.initElements(driver, this);
	}

	public  void logOut () throws IOException, InterruptedException 
	{
		
		elementClick(logout);
		System.out.println("LOGOUT DONE ");			
	}

}
