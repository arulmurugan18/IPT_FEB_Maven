package com.pageobjectmodel;


import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.BaseClass;
import com.interfaceelements.AddressPageInterfaceElements;

public class AddressPage extends BaseClass implements AddressPageInterfaceElements{

	@FindBy(id=name_id)
	private WebElement name;

	@FindBy(id=country_id)
	private WebElement country;
	
	@FindBy(id=city_id)
	private WebElement city;
	
	@FindBy(id=creditCardNumber_id)
	private WebElement creditCardNumber;
	
	@FindBy(id=creditCardMonth_id)
	private WebElement creditCardMonth;
	
	@FindBy(id=creditCardYear_id)
	private WebElement creditCardYear ;
	
	@FindBy(xpath=Purchase_Xpath)
	private WebElement purchase;
	
	@FindBy(xpath=orderConfirmation_Xpath)
	private WebElement orderConfirmation;
	
	@FindBy(xpath=orderDetails_Xpath)
	private WebElement orderDetails;
	
	@FindBy(xpath=close_Xpath)
	private WebElement close;
	
	@FindBy(xpath=ok_Xpath)
	private WebElement ok;
	
	@FindBy(id=logout_id)
	private WebElement logout;
	

	public AddressPage() {
		PageFactory.initElements(driver, this);
	}	
	public void AddressDetails() throws IOException{
		
		passInput(name, "Arul");
		passInput(country, "India");
		passInput(city, "Chennai");
		passInput(creditCardNumber, "8610577025");
		passInput(creditCardMonth, "12");
		passInput(creditCardYear, "2026");
		click(purchase);
		WaitToSee();
		getText(orderConfirmation);
		WaitToSee();
		getText(orderDetails);
		WaitToSee();
		takeScreenshot("3_ConfirmationPage_Orderplaced");
		click(close);
		click(ok);
		WaitToSee();
		click(logout);
		System.out.println("Logged out");
	
	}
}

