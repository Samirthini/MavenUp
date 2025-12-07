package com.pageobjectmodel;

import java.io.IOException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.Base_Class;
import com.interfacelements.LoginPageInterfaceElements;
import com.pageobjectmanager.PageObjectManager;

public class LoginPage extends Base_Class implements LoginPageInterfaceElements{
	
	@FindBy(linkText = login_linkText)
	private   WebElement login;
	
	@FindBy(id = username_id)
	private   WebElement username;
	
	@FindBy(id = password_css)
	private   WebElement password;
	
	@FindBy(xpath = signin_xpath)
	private   WebElement signin;
	
	
	public LoginPage()
	{
		PageFactory.initElements(driver, this);
	}

	public  void validLogin() throws IOException, InterruptedException 
	{
		
		elementClick(login);
		System.out.println("LOGIN LAUNCH ");
		passInput(username, PageObjectManager.getPageObjectManager().getFileReader().getDataProprty("loginusername"));
		passInput(password, PageObjectManager.getPageObjectManager().getFileReader().getDataProprty("loginpassword"));
        System.out.println("USERNAME PASSWORD GIVEN ");
        elementClick(signin);
        takeScreenshot("loginpage");
		
		
	}

	



	
}
