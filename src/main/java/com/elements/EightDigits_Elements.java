package com.elements;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class EightDigits_Elements {
	 
        @FindBy(how = How.XPATH,using = "//*[@id='ctl00_ContentPlaceHolder1_chkPublish']")
        public WebElement Publish;
      //*[@id='ctl00_ContentPlaceHolder1_txtCountryName']
        
        
        @FindBy(how = How.XPATH,using ="//*[@id='ctl00_ContentPlaceHolder1_txtCountryName']")
        public WebElement Counrtycode;
         @FindBy(how = How.XPATH,using="//*[@id='ctl00_ContentPlaceHolder1_rbtnRangeLength']")
        public WebElement RangeLength;
         @FindBy(how=How.XPATH,using="//*[@id='ctl00_ContentPlaceHolder1_rbtnFixedLength']']")
         public WebElement FixedLegth;
}
