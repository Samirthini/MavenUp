package com.pageobjectmodel;

import java.io.IOException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.Base_Class;
import com.interfacelements.SearchPageInterfaceElements;

public class SearchPage extends Base_Class implements SearchPageInterfaceElements {

	@FindBy(xpath = laptop_xpath)
	private  WebElement laptops;
	@FindBy(linkText = model_linkText)
	private  WebElement model;
	@FindBy(xpath = cart_xpath)
	private  WebElement cart;
	
	public  SearchPage()
	{
		PageFactory.initElements(driver, this);
	}
	public void buyItem() throws IOException, InterruptedException{
		
		clickOnElement(laptops);
		clickOnElement(model);
		System.out.println("PRODUCT ADDED ");
		clickOnElement(cart);
		System.out.println("CART ADDED ");
		getAlert();
				
	}
	
	
	

}
