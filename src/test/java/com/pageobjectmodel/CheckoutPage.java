package com.pageobjectmodel;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.BaseClass;
import com.interfaceelements.CheckoutPageInterfaceElements;

public class CheckoutPage extends BaseClass implements CheckoutPageInterfaceElements{
	
	@FindBy(id = cart_id)
	private WebElement cart;
	
	@FindBy(xpath = placeOrder_Xpath)
	private WebElement placeOrder;
	
	
	
	public CheckoutPage() {
	
		PageFactory.initElements(driver, this);
	}
	
	public void CartandPlaceOrder()throws IOException{
		
		click(cart);
		WaitToSee();
		takeScreenshot("2_Productpage_Checkout");
		click(placeOrder);
	
	}

}
