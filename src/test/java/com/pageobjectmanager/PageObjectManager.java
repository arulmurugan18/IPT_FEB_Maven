package com.pageobjectmanager;

import com.pageobjectmodel.AddressPage;
import com.pageobjectmodel.CheckoutPage;
import com.pageobjectmodel.LoginPage;
import com.pageobjectmodel.SearchPage;
import com.utility.FileReaderManager;

public class PageObjectManager {

	private static PageObjectManager pageObjectmanager;
	private FileReaderManager fileReader;
	private LoginPage loginPage;
	private SearchPage searchPage;
	private CheckoutPage checkoutPage;
	private AddressPage addressPage;

	public FileReaderManager getFileReader() {
		if (fileReader== null) {
			fileReader = new FileReaderManager();
		}
		return fileReader;
	}	
	public static PageObjectManager getPageObjectManager() {
		if (pageObjectmanager== null) {

			pageObjectmanager = new PageObjectManager();

		}
		return pageObjectmanager;		
	}


	public LoginPage getLoginPage() {
		if (loginPage==null) {
			loginPage= new LoginPage();

		}
		return loginPage;	
	}
	public SearchPage getSearchPage() {
		if (searchPage==null) {
			searchPage=new SearchPage();

		}
		return searchPage;
	}

	public CheckoutPage getCheckoutPage() {

		if (checkoutPage==null) {
			checkoutPage= new CheckoutPage();

		}
		return checkoutPage;

	}
	public AddressPage getAddressPage() {
		if (addressPage==null) {
			addressPage=new AddressPage();					
		}
		return addressPage;

	}
}


