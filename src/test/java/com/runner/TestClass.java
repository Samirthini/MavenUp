package com.runner;

import java.io.IOException;

import com.base.Base_Class;
import com.pageobjectmanager.PageObjectManager;
import com.utility.FileReaderManager;


public class TestClass extends Base_Class {
	
	public static void main(String[] args) throws IOException, InterruptedException  {
		
		PageObjectManager.getPageObjectManager().getFileReader();
		launchBrowser(FileReaderManager.getDataProprty("browser"));
		launchUrl(PageObjectManager.getPageObjectManager().getFileReader().getDataProprty("url"));
		PageObjectManager.getPageObjectManager().getLoginPage().validLogin();
		PageObjectManager.getPageObjectManager().getSearchPage().buyItem();
		PageObjectManager.getPageObjectManager().getCheckoutPage().Checkout();
		PageObjectManager.getPageObjectManager().getLogOutPage().logOut();
		
	}


}
