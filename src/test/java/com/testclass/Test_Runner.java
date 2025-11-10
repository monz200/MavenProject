package com.testclass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.base.Base_Class;

public class Test_Runner extends Base_Class {

	public static void main(String[] args) {
		getBrowser("chrome");
		getUrl("https://www.amazon.in/");
		implicitWait(30);
		WebElement all_Option = driver.findElement(By.id("searchDropdownBox"));
		clickElelement(all_Option);
        selectByValue(all_Option, "Apps & Games", "text");
		WebElement Search_bar = driver.findElement(By.id("twotabsearchtextbox"));
		passInput(Search_bar, "jewellery");
		WebElement Search_button = driver.findElement(By.id("nav-search-submit-button"));
        clickElelement(Search_button);
        snapMethods("searchpage");
        NavigateToMultiplePages("https://www.google.com/");
        navigateForward();
        navigateBack();
        navigateRefresh();
        getTitle();
        getCurrentUrl();
        WebElement map_search = driver.findElement(By.name("q"));
        passInput(map_search, "pattabiram");
        keyboardActions();
        closeBrowser();
        getBrowser("chrome");
        getUrl("https://www.amazon.in/");
        WebElement bestsellers = driver.findElement(By.xpath("(//a[text()='Bestsellers'])[1]"));
        getText(bestsellers);
        explicitWait((By.xpath("(//a[text()='Bestsellers'])[1]")),30,"present");
        clickElelement(bestsellers);
        closeBrowser();
        
	}

}
