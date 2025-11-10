package com.pageobjectmodel;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.Base_Class;
import com.interfaceelements.LoginPageInterfaceelements;
import com.pageobjectmanager.PageObjectManager;

public class LoginPage extends Base_Class implements LoginPageInterfaceelements{
	
	@FindBy(id = login_id)
	private WebElement login;
	
	@FindBy(css = username_css)
	private WebElement username;
	
	@FindBy(xpath = password_xpath)
	private WebElement password;
	
	@FindBy(xpath = signin_xpath)
	private WebElement signin;
	
	
	//constructor
	public LoginPage() {
		PageFactory.initElements(driver, this);
		
	}

	public void validLogin() throws IOException {
		implicitWait(30);
		clickElelement(login);
		//explicitWait((By.cssSelector("input#loginusername")),30,"present");
		passInput(username,PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("username"));
		//explicitWait((By.xpath("(//input[@type='password'])[2]")),30,"present");
		passInput(password,PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("password"));
	    clickElelement(signin);	  
	   // explicitWait((By.xpath("//button[text()='Log in']")),30,"visible");
	    snapMethods("LoginPagewithusername");
	    
	}
}
