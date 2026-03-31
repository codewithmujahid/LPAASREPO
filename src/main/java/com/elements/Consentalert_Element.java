package com.elements;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class Consentalert_Element {
	
	
	
	@FindBy(how = How.XPATH,using = "//*[@title='Communication']")
	public WebElement COMMUNICATION;
	@FindBy(how = How.XPATH,using = "//*[@title='Consent Alert']")
	public WebElement CONSENT_ALERT;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtAlert']")
	public WebElement SEARCH_FIELD;
	
	@FindBy(how = How.XPATH,using = "//*[@title='Search']")
	public WebElement SEARCH_BUTTON;
	@FindBy(how = How.XPATH,using = "//*[@title='Add Alert']")
	public WebElement ADD_ALERT;
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtAlertName']")
	public WebElement ALERT_NAME_FIELD;
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_txtAlertCode']")
	public WebElement ALERT_NAME_CODE;
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkIsPublished']")
	public WebElement PUBLISH;
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$ddlAlertType']")
	public WebElement ALERT_TYPE;
	@FindBy(how = How.XPATH,using = "//*[@id=\"ctl00_ContentPlaceHolder1_ddlAlertType\"]//option[2]")
	public WebElement ALERT_OPTION;
	
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_ucStorePopup_a2']")
	public WebElement SKIP_STORE;
	
	@FindBy(how = How.XPATH,using = "//*[@name=\"ctl00$ContentPlaceHolder1$ddlAlertLanguage\"]//option[2]")
	public WebElement LANGUAGE;
	
	@FindBy(how = How.XPATH,using = "//*[@name='ctl00$ContentPlaceHolder1$txtAlert']")
	public WebElement SerachAlert;
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_lbtnSearch']")
	
	public WebElement SerachButton;
	
	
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
	@FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkEnableConsentModule']")
	public WebElement Consent_Collection;
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
