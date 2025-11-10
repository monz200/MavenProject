package com.pageobjectmodel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.Base_Class;
import com.interfaceelements.SearchBrowseInterfaveelements;

public class SearchProduct extends Base_Class implements SearchBrowseInterfaveelements{
	
	@FindBy(xpath = laptop_xpath)
	private WebElement laptop;
	
	@FindBy(linkText = product_linkText)
	private WebElement product;
	
	@FindBy(xpath = addcart_xpath)
	private WebElement addcart;
	
	
	//constructor
	public SearchProduct() {
		PageFactory.initElements(driver, this);
		
	}
	
	public void addProductToCart() throws InterruptedException {
		Thread.sleep(1000);
		//explicitWait((By.xpath("//a[text()='Laptops']")), 30, "clickable");
		clickElelement(laptop);
		//explicitWait((By.linkText("Sony vaio i5")), 30, "clickable");
		clickElelement(product);
		//explicitWait((By.xpath("//a[@onclick='addToCart(8)']")), 30, "clickable");
		clickElelement(addcart);
		Thread.sleep(1000);
		handleAlert("gettext");
		handleAlert("accept");
		
	}


}
