package com.interfaceelements;

public interface AddressPageInterfaceElements {

	String name_id="name";

	String country_id="country";

	String city_id="city";

	String creditCardNumber_id="card";

	String creditCardMonth_id="month";

	String creditCardYear_id="year";

	String Purchase_Xpath="//button[text()='Purchase']";
	
	String orderConfirmation_Xpath="//h2[text()='Thank you for your purchase!']";

	String orderDetails_Xpath="//p[@class='lead text-muted ']";
	
	String close_Xpath="(//button[text()='Close'])[3]";
	
	String ok_Xpath="//button[text()='OK']";
	
	String logout_id="logout2";
}
