package com.elements;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class Attribute_elements {
	@FindBy(how = How.XPATH,using = "//*[@formcontrolname = 'email']")
	public WebElement Email;
	
	@FindBy(how = How.XPATH,using = "//*[@type='password']")
	public WebElement passowrd;
	
	@FindBy(how = How.XPATH,using = "(//*[text()='Login'])[2]")
	public WebElement login;
	
	
	@FindBy(how = How.XPATH,using = "//*[text()=' Customer ']")
	public WebElement Customers_module;
	

	@FindBy(how = How.XPATH,using = "//*[@id='parentModule2']")
	public WebElement AllControlsDemo_module;
	
	@FindBy(how = How.XPATH,using = "//*[text()=' Product Catalogue ']")
	public WebElement productCatalogue_module;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='list-item-link list-item-dropdown-toggle'])[4]")
	public WebElement User_module;
	
	@FindBy(how = How.XPATH,using = "//*[text()=' Purchase Order ']")
	public WebElement PurchaseOrder_module;
	
	@FindBy(how = How.XPATH,using = "//*[text()=' Add Purchase Order ']")
	public WebElement addpurchaseorder;
	
	@FindBy(how = How.XPATH,using = "//*[text()=' Order ']")
	public WebElement Orders_module;
	
	@FindBy(how = How.XPATH,using = "//*[@class='list-group-item show']/div/a[2]")
	public WebElement Cash_Register_module;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Signout']")
	public WebElement Signout_module;
	
	@FindBy(how = How.XPATH,using = "//img[@src='assets/images/reval-erp-logo.svg']")
	public WebElement Website_icon;
	
	@FindBy(how = How.XPATH,using = "//*[@class='header']/a[1]")
	public WebElement RevalPos_menu;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Process sale']")
	public WebElement Process_Sale_menu_option;
	
	@FindBy(how = How.XPATH,using = "//*[text()=' Attribute ']")
	public WebElement Attribute;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Tax Rate']")
	public WebElement Tax_Rate;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='list-item-link list-item-dropdown-toggle'])[5]")
	public WebElement Cash_Register;
	
	@FindBy(how = How.XPATH,using = "//*[@class='list-group-item show']/div")
	public WebElement Package_type;
	
	@FindBy(how = How.XPATH,using = "//*[@class='list-item-dropdown show']/a[3]")
	public WebElement Uom_type;
	
	@FindBy(how = How.XPATH,using = "//*[text()=' Store Settings ']")
	public WebElement Store_Setting_module;
	
	@FindBy(how = How.XPATH,using = "//*[text()=' Procurement ']")
	public WebElement Procurement_module;
	
	@FindBy(how = How.XPATH,using = "//*[@class='list-group-item show']/a")
	public WebElement Masters_module;
	
	@FindBy(how = How.XPATH,using = "//*[@class='list-group-item show']/div/a[2]")
	public WebElement AllControls_testTwo_module;
	
	@FindBy(how = How.XPATH,using = "//*[@class='list-group-item show']/div/a[3]")
	public WebElement AllControls_jags_module;
	
	@FindBy(how = How.XPATH,using = "//*[@class='list-group-item show']/div/a[4]")
	public WebElement AllControls_vishnu_module;
	
	@FindBy(how = How.XPATH,using = "//*[@class='list-group-item show']/div/a[5]")
	public WebElement AllControls_Vinod_module;
	
	@FindBy(how = How.XPATH,using = "//*[text()=' CRM ']")
	public WebElement CRM_module;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Attribute']")
	public WebElement Attribute_heading;
	
	@FindBy(how = How.XPATH,using = "//*[@id='toggleIsPublished']")
	public WebElement Active_checkBox;
	
	@FindBy(how = How.XPATH,using = "//*[@id='toggleIsPublished']")
	public WebElement ActiveCheckBox_with_tickMarck;
	
	@FindBy(how = How.XPATH,using = "//*[text()='test']")
	public WebElement test_Attribute_record;
	
	
	
	
	@FindBy(how = How.XPATH,using = "//*[@placeholder='Enter keywords']")
	public WebElement Attribute_SearchBox;
	
	@FindBy(how = How.XPATH,using = "//*[@class='btn-group-withicon btn-group-onlyiconmbl d-flex gap-2']/a")
	public WebElement Add_Attribute_button;
	
	@FindBy(how = How.XPATH,using = "//*[text()=' Submit ']")
	public WebElement Submit_button;
	
	@FindBy(how = How.XPATH,using = "//*[@class='mat-focus-indicator action-btn mt-3 mt-lg-0 mat-raised-button mat-button-base mat-primary']")
	public WebElement Search_Attribute_click_on_Submit_button;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Attribute Name']")
	public WebElement AttributeName_gride;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Attribute Code']")
	public WebElement Attributecode_gride;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Created By / Updated By']")
	public WebElement CreatedBy_UpdatedBy_gride;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Date Created']")
	public WebElement Date_Created_gride;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Status']")
	public WebElement Active_gride;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Action']")
	public WebElement Action_gride;
	
	@FindBy(how = How.XPATH,using = "//*[@class='col-12 col-lg-3 gap-3 p-lg-0 d-flex align-items-center justify-content-end']")
	public WebElement ShowOption_with_arrow_Button;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Add Attribute']")
	public WebElement AddAttribute_popup_Page;
	
	@FindBy(how = How.XPATH,using = "//*[@id='toggleIsPublished']")
	public WebElement Active_optionWith_checkBox;
	
	@FindBy(how = How.XPATH,using = "//*[@id='textAttributeName']")
	public WebElement textAttributeName;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Enter Attribute Name']")
	public WebElement textAttributeName_errorMesssage;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Invalid attribute name']")
	public WebElement textAttributeName_InvaliderrorMesssage;
	
	@FindBy(how = How.XPATH,using = "//*[@class='alert alert-danger']")
	public WebElement Attribute_errorMesssage;
	
	
	@FindBy(how = How.XPATH,using = "//*[@id='textAttributeCode']")
	public WebElement textAttributecode;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Enter attribute code']")
	public WebElement textAttributecode_errorMessage;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Invalid attribute code']")
	public WebElement textAttributecode_InvaliderrorMessage;
	
	
	@FindBy(how = How.XPATH,using = "//*[text()='Enter attribute name']")
	public WebElement textAttributeName_errorMessage;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Enter display attribute name']")
	public WebElement textDisplayAttributeName_errorMessage;
	
	
	@FindBy(how = How.XPATH,using = "//*[@id='textDisplayAttributeName']")
	public WebElement DisplayAttribute_name;
	
	@FindBy(how = How.XPATH,using = "//*[@id='dropdownParentAttributeId']")
	public WebElement Parent_Attribute_optionWith_dropDown_arrowButton;	
	
	@FindBy(how = How.XPATH,using = "//*[@id='dropdownParentAttributeId']")
	public WebElement Parent_Attribute_optionWith_dropDown_arrowButton_AfterRefresh;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Enter Display Attribute Name']")
	public WebElement Attribute_Description_errorMesssage;
	
	@FindBy(how = How.XPATH,using = "//*[@id='textareaAttributeDescription']")
	public WebElement Attribute_Description_afterRefresh;
	
	
	@FindBy(how = How.XPATH,using = "//*[@id='textareaAttributeDescription']")
	public WebElement Attribute_Description;
	
	@FindBy(how = How.XPATH,using = "//*[@id='cancel']")
	public WebElement Cancel_button;
	
	@FindBy(how = How.XPATH,using = "//*[@id='Save']")
	public WebElement save_Button;	
	
	@FindBy(how = How.XPATH,using = "//*[@id='dropdownParentAttributeId']/option[2]")
	public WebElement parent_dropDown_options;
	
	@FindBy(how = How.XPATH,using = "//*[@id='dropdownParentAttributeId']/option[2]")
	public WebElement parent_dropDown_options_color;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Red']")
	public WebElement parent_dropDown_options_Red;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Yellow']")
	public WebElement parent_dropDown_options_yellow;
	

	@FindBy(how = How.XPATH,using = "//*[text()='Black']")
	public WebElement parent_dropDown_options_Black;
	
	@FindBy(how = How.XPATH,using = "//*[@class='notify-success']")
	public WebElement AddAttribute_successfylly_message;
	
	
	@FindBy(how = How.XPATH,using = "(//*[@type='button'])[5]")
	public WebElement Action_edit_icon;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='dropdown-item'])[1]")
	public WebElement edit;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='dropdown-item'])[2]")
	public WebElement activeInactive;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Product with attribute']")
	public WebElement ProductWithAttribute;
	
	@FindBy(how = How.XPATH,using = "//*[text()=' Modify Attribute']")
	public WebElement Modify_Attribute;
	
	@FindBy(how = How.XPATH,using = "//*[@class='mat-focus-indicator action-btn mat-raised-button mat-button-base mat-accent']")
	public WebElement Update_button;
	
	@FindBy(how = How.XPATH,using = "//*[@class='notify-success']")
	public WebElement modify_successfull_message;
	
	@FindBy(how = How.XPATH,using = "//*[@class='btn btn-secondary btn-rounded-circle fs-lg-6 fs-0 font-medium']")
	public WebElement AddProduct_button;
	
	@FindBy(how = How.XPATH,using = "//*[@id='mat-radio-3']")
	public WebElement product_withAttribute_button;
	
	@FindBy(how = How.XPATH,using = "//*[@class='btn mb-1 btn-secondary btn-rounded-circle fs-lg-6 fs-0 font-medium']")
	public WebElement AddAttribute_button;
	
	@FindBy(how = How.XPATH,using = "//*[@id='dropdownParentAttributeId']/div/div/span")
	public WebElement select_Attribute_dropDown_button;
	
	@FindBy(how = How.XPATH,using = "//*[@class='mat-select-arrow ng-tns-c130-12']")
	public WebElement select_Attribute_dropDown_button1;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Color']")
	public WebElement select_Attribute_color_options;
	
	@FindBy(how = How.XPATH,using = "(//*[@class='btn btn-light fw-light btn-height-sm'])[1]")
	public WebElement pricing_button;
	
	@FindBy(how = How.XPATH,using = "//*[@id='AttributeTitle']")
	public WebElement AttributeTitle_arrow_Dropdown_button;
	
	@FindBy(how = How.XPATH,using = "//*[@id='AttributeTitle']/option[1]")
	public WebElement AttributeTitle_DropDown_option;
	
	@FindBy(how = How.XPATH,using = "//*[text()=' Add Attribute ']")
	public WebElement ProductPage_addAttribute_button;
	
	@FindBy(how = How.XPATH,using = "//*[@id='Save']")
	public WebElement Modify_Attribute_saveButton;
	
	
	@FindBy(how = How.XPATH,using = "//*[@id='fromDate']")
	public WebElement FromDate_Searchfield;	
	
	
	@FindBy(how = How.XPATH,using = "//*[@id='toDate']")
	public WebElement TODate_Searchfield;
	
	@FindBy(how = How.XPATH,using = "//*[@class='form-select form-width field-height-sm px-2 ng-untouched ng-pristine ng-valid']")
	public WebElement ShowDropDown_ArrowButton;
	
	@FindBy(how = How.XPATH,using = "//*[@class='notify-error']")
	public WebElement notify_error_message;
	
	@FindBy(how = How.XPATH,using = "//*[@formcontrolname='search']")
	public WebElement PurchaseOrderSearchBox;
	
	@FindBy(how = How.XPATH,using = "//*[@class='btn btn-outline-dark border-start-0 search']")
	public WebElement PurchaseOrderSearchButton;
	
	@FindBy(how = How.XPATH,using = "//*[@class='reval_table']")
	public WebElement PurchaseOrderSearchResultTable;
	
	
	@FindBy(how = How.XPATH,using = "//*[@id='dropdownMenuButton1']")
	public WebElement PurchaseOrderSearchMenuActionIcon;
	
	@FindBy(how = How.XPATH,using = "//*[@id='dropdownMenuButton1']")
	public WebElement PurchaseOrderSearchMenuSelectOption;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Vendor Information']")
	public WebElement PurchaseOrderaddPage;
	
	@FindBy(how = How.XPATH,using = "//*[text()='Add / Edit Item']")
	public WebElement PurchaseOrderAddOrEditButton;
	
	@FindBy(how = How.XPATH,using = "//*[@id='shippingItem-0']")
	public WebElement PurchaseOrderShippingAddress;
	
	@FindBy(how = How.XPATH,using = "//*[@id='billingItem-0']")
	public WebElement PurchaseOrderBillingAddress;
	
	
	
}
