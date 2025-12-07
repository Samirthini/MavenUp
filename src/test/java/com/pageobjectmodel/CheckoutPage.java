package com.pageobjectmodel;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.Base_Class;
import com.interfacelements.CheckOutPageInterfaceElement;
import com.pageobjectmanager.PageObjectManager;

public class CheckoutPage extends Base_Class implements CheckOutPageInterfaceElement{
	
	@FindBy(xpath = cart_xpath)
	private   WebElement cart;
	@FindBy(xpath  = orderplaced_xpath )
	private   WebElement orderplaced;
	@FindBy(id = name_id)
	private   WebElement name;
	@FindBy(id = country_id)
	private   WebElement country;
	@FindBy(id = city_id)
	private   WebElement city;
	@FindBy(id  = cardnum_id)
	private   WebElement cardnum;
	@FindBy( id =  month_id)
	private   WebElement  month ;
	@FindBy(id = year_id)
	private   WebElement year;
	@FindBy(xpath = purchase_xpath)
	private  WebElement purchase;
	@FindBy(xpath = thank_xpath)
	private   WebElement thank;
	@FindBy(xpath = idvalue_xpath)
	private   WebElement idvalue;
	@FindBy(xpath = okay_xpath)
	private   WebElement okay;
	
	public CheckoutPage()
	{
		PageFactory.initElements(driver, this);
	}

	public  void Checkout () throws IOException, InterruptedException 
	{
		
		clickOnElements(cart);
		takeScreenshot("cartpage");
		clickOnElements(orderplaced);
		System.out.println("ORDER PLACED ");
		passInput(name, PageObjectManager.getPageObjectManager().getFileReader().getDataProprty("checkoutname"));
		passInput(country, PageObjectManager.getPageObjectManager().getFileReader().getDataProprty("checkoutcountry"));
		passInput(city, PageObjectManager.getPageObjectManager().getFileReader().getDataProprty("checkoutcity"));
		passInput(cardnum, PageObjectManager.getPageObjectManager().getFileReader().getDataProprty("checkoutcardnum"));
		passInput(month, PageObjectManager.getPageObjectManager().getFileReader().getDataProprty("checkoutmonth"));
		passInput(year, PageObjectManager.getPageObjectManager().getFileReader().getDataProprty("checkoutyear"));
		scrollToElement(purchase);
		elementClick(purchase);
		System.out.println("PURCHASE PLACED ");
		getText(thank);
		getText(idvalue);
		Thread.sleep(10000);
		takeScreenshot("purchasepage");
       
		
		
	}

	
}
