package com.elements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class Tier_Spilt_Elements {
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$btnSearch']")
	public WebElement Loyaltyserach;
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_ChkProgramSupportsTiers']")
	public WebElement Program_Supports_Tiers;
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_rbtnUpgradeSpendsVisits_1']")
	public WebElement Tiers;
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$chkCarryForwardSpend']")
	public WebElement CarryFrd;
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkEnableTierGroup']")
	public WebElement Tier_Group;
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_cblTierPolicyType_0']")
	public WebElement Upgrade;
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_cblTierPolicyType_1']")
	public WebElement Downgrade;
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkIssuePointsOn']")
	public WebElement Issue_Points_On;
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lbnSaveClose']")
	public WebElement Save_Close;
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_gvLoyaltyProgram_ctl02_lnkbtnTitle']")
	public WebElement Selecting_Program;
	@FindBy(how = How.XPATH,using = "//*[@class='textfield_tfsearch']")
	public WebElement Program_Search;
	
	
	
	
	
	
	
	

}
