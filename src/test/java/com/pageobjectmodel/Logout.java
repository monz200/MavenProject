package com.pageobjectmodel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.Base_Class;
import com.interfaceelements.PuchaseWindowInterfaceelements;

public class Logout extends Base_Class implements PuchaseWindowInterfaceelements{
	
	@FindBy(xpath = purchase_xpath)
	private WebElement purchase;
	
	@FindBy(xpath = purchasemsg_xpath)
	private WebElement purchasemsg;
	
	@FindBy(xpath = clickok_xpath)
	private WebElement clickok;
	
	@FindBy(id = logout_id)
	private WebElement logout;
	
	public Logout() {
		PageFactory.initElements(driver, this);
	}


 public void purchaseProduct() throws InterruptedException {
	Thread.sleep(1000); 
	clickElelement(purchase);
	Thread.sleep(1000);
	snapMethods("purchasemsg");
	getText(purchasemsg);
	clickElelement(clickok);
	clickElelement(logout);
	
 }
}