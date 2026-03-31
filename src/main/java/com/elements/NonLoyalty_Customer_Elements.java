package com.elements;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;


public class NonLoyalty_Customer_Elements {
	
	@FindBy(how = How.XPATH,using="//input[@id='ctl00_ContentPlaceHolder1_chkIsPublished']")
	public WebElement Publish;
	 @FindBy(how=How.XPATH,using="//*[@id='ctl00_ContentPlaceHolder1_txtCustomerTypeCode']")
	 public WebElement CustomerType;
	@FindBy(how= How.XPATH,using="//*[@id='ctl00_ContentPlaceHolder1_ddlAction']")
	public WebElement Action;
	@FindBy(how =How.XPATH,using="//*[@id='ctl00_ContentPlaceHolder1_ddlAction']//option[text()='Registered']")
	public WebElement Registered;
	@FindBy (how=How.XPATH,using="//*[@id='ctl00_ContentPlaceHolder1_rbtnAllChannel']")
	public WebElement AllChannel;
	
	public NonLoyalty_Customer_Elements(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

}
