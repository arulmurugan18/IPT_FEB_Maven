package com.pageobjectmodel;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.BaseClass;
import com.interfaceelements.SearchPageInterfaceElements;

public class SearchPage extends BaseClass implements SearchPageInterfaceElements {
	
	@FindBy(xpath=category_Xpath)
	private WebElement category;
	
	@FindBy(xpath=product_Xpath)
	private WebElement product;
	
	@FindBy(xpath=addtocart_Xpath)
	private WebElement addToCart;

	public SearchPage() {		
		PageFactory.initElements(driver, this);
	}

	public void SearchProduct()throws IOException{	
		click(category);
		click(product);
		click(addToCart);
		acceptSimpleAlert();	
	}
}
