package com.pageobjectmanager;

import com.pageobjectmodel.CartPage;
import com.pageobjectmodel.LoginPage;
import com.pageobjectmodel.Logout;
import com.pageobjectmodel.SearchProduct;
import com.utility.FileReaderManager;

public class PageObjectManager {

	private LoginPage loginPage;
	private SearchProduct searchProduct;
	private CartPage cartpage;
	private Logout logout;
	private FileReaderManager fileReader;
	private static PageObjectManager pageObjectManager;
		
	public SearchProduct getSearchProduct() {
		if(searchProduct == null) {
			searchProduct = new SearchProduct();		
	}
		return searchProduct;
	}
	public LoginPage getLoginPage() {
		if(loginPage == null) {
			loginPage = new LoginPage();
		}
		return loginPage;
	}
	public FileReaderManager getFileReader() {
		if(fileReader == null) {
			fileReader = new FileReaderManager();	
		}
		return fileReader;
	}
	public static PageObjectManager getPageObjectManager() {
		if (pageObjectManager == null) {
			pageObjectManager = new PageObjectManager();
		}
		return pageObjectManager;
	}
	public CartPage getCartpage() {
		
		if(cartpage == null) {
			cartpage = new CartPage();	
	}
		return cartpage;	
	}
	public Logout getLogout() {
		if(logout == null) {
			logout = new Logout();		
	}
		return logout;
	
	}
	
}
	

