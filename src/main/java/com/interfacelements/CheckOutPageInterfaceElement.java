package com.interfacelements;

public interface CheckOutPageInterfaceElement {
	
	String cart_xpath = "//a[text()='Cart']";
	String orderplaced_xpath = "//button[text()='Place Order']";
	String name_id = "name";
	String country_id = "country";
	String city_id = "city";
	String cardnum_id = "card";
	String month_id = "month";
	String year_id = "year";
	String purchase_xpath = "//button[text()='Purchase']";
	String thank_xpath = "//h2[text()='Thank you for your purchase!']";
	String idvalue_xpath = "//p[contains(text(),'Id:')]";
	String okay_xpath = "//button[text()='OK']";
}
