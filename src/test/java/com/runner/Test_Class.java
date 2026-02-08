package com.runner;

import java.io.IOException;

import com.base.BaseClass;
import com.pageobjectmanager.PageObjectManager;
import com.utility.FileReaderManager;

public class Test_Class extends BaseClass{

	public static void main (String []args) throws InterruptedException, IOException {
		
		launchBrowser(FileReaderManager.getDataProperty("browser"));
		launchURL(PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("url"));
		PageObjectManager.getPageObjectManager().getLoginPage().validLogin();
		PageObjectManager.getPageObjectManager().getSearchPage().SearchProduct();
		PageObjectManager.getPageObjectManager().getCheckoutPage().CartandPlaceOrder();
		PageObjectManager.getPageObjectManager().getAddressPage().AddressDetails();;
		browserTermination();

		//launchBrowser("edge");
		//launchURL("https://www.amazon.in/");
		//WebElement element = driver.findElement(By.id("twotabsearchtextbox"));
		//click(element);
		//passInput(element, "Ps5");
		//navigate("back");
		//Thread.sleep(3000);
		//navigate("forward");
		//navigate("refresh");
		//getText(ipad);
		//getTitle();
		//browserClose();
	
	}

}
