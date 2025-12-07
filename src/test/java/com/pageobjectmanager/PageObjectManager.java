package com.pageobjectmanager;

import com.pageobjectmodel.CheckoutPage;
import com.pageobjectmodel.LogOutPage;
import com.pageobjectmodel.LoginPage;
import com.pageobjectmodel.SearchPage;
import com.utility.FileReaderManager;

public class PageObjectManager {

	private static PageObjectManager pageObjectManager;
	private FileReaderManager fileReader;
	private LoginPage loginPage;
	private SearchPage searchPage;
	private CheckoutPage checkoutPage;
	private LogOutPage logoutPage;
	public FileReaderManager getFileReader()
	{
		if (fileReader == null)
		{
			fileReader = new FileReaderManager();
		}
		return fileReader;
	}

	public static PageObjectManager getPageObjectManager() {
		if (pageObjectManager == null)
		{
			pageObjectManager = new PageObjectManager();
		}
		return pageObjectManager;
	}

	public LoginPage getLoginPage() {
		if (loginPage == null)
		{
			loginPage = new LoginPage();
		}
		return loginPage;

	}

	public SearchPage getSearchPage() {
		if (searchPage == null)
		{
			searchPage = new SearchPage();
		}
		return searchPage;

	}

	public CheckoutPage getCheckoutPage() {
		if (checkoutPage == null)
		{
			checkoutPage = new CheckoutPage();
		}
		return checkoutPage;

	}

	public LogOutPage getLogOutPage() {
		if (logoutPage == null)
		{
			logoutPage = new LogOutPage();
		}
		return logoutPage;
	}

	
	

}
