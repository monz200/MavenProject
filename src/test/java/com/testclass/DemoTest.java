package com.testclass;

import java.io.IOException;

import com.base.Base_Class;
import com.pageobjectmanager.PageObjectManager;

public class DemoTest extends Base_Class{
	
	public static void main(String[] args) throws IOException, InterruptedException {
		getBrowser(PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("browser"));
		getUrl(PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("url"));
		PageObjectManager.getPageObjectManager().getLoginPage().validLogin();
		PageObjectManager.getPageObjectManager().getSearchProduct().addProductToCart();
		PageObjectManager.getPageObjectManager().getCartpage().cart_tab();
		PageObjectManager.getPageObjectManager().getLogout().purchaseProduct();
	}

}
