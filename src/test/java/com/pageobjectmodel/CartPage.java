package com.pageobjectmodel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.Base_Class;
import com.interfaceelements.CartPageInterfaceelements;

public class CartPage extends Base_Class implements CartPageInterfaceelements{

	@FindBy(id = cart_id)
	private WebElement cart;
	
	@FindBy(xpath = placeorder_xpath)
	private WebElement placeorder;
	
	@FindBy(id = name_id)
	private WebElement name;
	
	@FindBy(id = country_id)
	private WebElement country;
	
	@FindBy(id = city_id)
	private WebElement city;
	
	@FindBy(id = credit_id)
	private WebElement credit;
	
	@FindBy(id = month_id)
	private WebElement month;
	
	@FindBy(id = year_id)
	private WebElement year;
	
	public CartPage() {
		PageFactory.initElements(driver, this);
	}
	
	public void cart_tab() throws InterruptedException {
		Thread.sleep(1000);
		clickElelement(cart);
		snapMethods("cartpagewithproduct");
		clickElelement(placeorder);
		passInput(name, "Mona");
		passInput(country, "INDIA");
		passInput(city, "Chennai");
		passInput(credit, "12113");
		passInput(month, "June");
		passInput(year, "1993");
		
		
	}
	
	
}
