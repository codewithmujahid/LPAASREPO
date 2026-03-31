package Custometag;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import com.lpaas.utils.CommonUtils;

import jxl.Workbook;
import jxl.read.biff.BiffException;
import jxl.write.WriteException;
import jxl.write.biff.RowsExceededException;

public class TagCreation extends CommonUtils {
	
public  WebElement SearchFields,error,customtaggrid,TagnameError,tagcodeError,conditionspplyerror,ConditionYesError,Popup,memberattribute,languages,Attributeerror,errorforURL,conditionmsg,grid,tagCode,Popup1,lng,successmsg,nogrd,tagCode1;
public  String CurrentURL,InvalidtagError,InvalidTagcodeError,InvalidtagError1,InvalidTagcodeError1,Membervalue,attributevalue,Lags,Memberattributevalue,Attributegridvalue,code,code1;

//Custom Tag
//We need to change tag name and code in excel file every time while executing
@Test(priority=1)
public void checkCustometagpage() throws BiffException, IOException, InterruptedException {
	   /*
	    *check Fields in View Custome tag page
	    */	
	    openbrowser(Dynamicbrowser);
		ProgramLogin();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ucStorePopup_a2']")).click();
		//click on Communication
		driver.findElement(By.xpath(".//*[@id='ctl00_rptParentModule_ctl03_ancChildRepeater'][1]")).click();
		thread();
		//click on Custome Tag
		driver.findElement(By.linkText("Custom Tag")).click();			
		SearchFields=driver.findElement(By.xpath(".//*[@class='search_pan'][1]"));
		if(SearchFields.isDisplayed())
		{
			System.out.println("Search Text box,Add Custome Tag,Created on dates displayed");
			PassScreenshot(driver, "CustomTag/ViewCustomepage", "All fields were displayed");
		}
		else
		{
			System.out.println("search fields are not display");
			FailScreenshot(driver, "CustomTag/ViewCustomepage", "Search box,button,Created dates, add custome buttons not displayed");
		}
}
@Test(priority=2)
public void checkvalidationinViewpage() throws BiffException, IOException, InterruptedException
{
		/* Enter invalid data in search field */
	    f=new File(CustomTag);
		wb = Workbook.getWorkbook(f);
		s = wb.getSheet(0);
		driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtCustomTag")).sendKeys(s.getCell(3,1).getContents());
		//click on search
		driver.findElement(By.id("ctl00_ContentPlaceHolder1_lbtnSearch")).click();
		Thread.sleep(500);
		//check Error message
		error=driver.findElement(By.id("ctl00_ContentPlaceHolder1_divNoRecords"));
		if(error.isDisplayed())
		{
		  System.out.println("Error displayed as"+error.getText());
		  PassScreenshot(driver, "CustomTag/checkErrormessage", "Error has displayed");
		}
		else
		{
		  System.out.println("Error did not display");
		  FailScreenshot(driver, "CustomTag/checkerrorscreen", "error not displayed");
		}		
}
@Test(priority=3)
public void validatewithdates() throws IOException, BiffException, InterruptedException {
		
	    /* In date range custome tags displayed as grid */    
	    //clear the data in Search field
	    driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtCustomTag")).clear();
	    
	    thread();
	    //enter from and to date
	    driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtFromDate")).sendKeys(timed);
	    CalenderTom();
	    driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtToDate")).sendKeys(newDateF);
	    //click on search
	    driver.findElement(By.id("ctl00_ContentPlaceHolder1_lbtnSearch")).click();
		thread();
		thread();
		customtaggrid=driver.findElement(By.id("ctl00_ContentPlaceHolder1_divCustomTags"));
		
		if(customtaggrid.isDisplayed())
		{
			System.out.println("Grid is displayed");
			PassScreenshot(driver,"CustomTag/custometagsgird", "In date range custome tags displayed as grid");
		}
		else
		{
			System.out.println("grid not displayed");
			FailScreenshot(driver,"CustomTag/custometagsgird" , "Custometags not displaed selected date range");
		}
		
}
@Test(priority=4)
public void checkcustometagsNotavailabledates() throws BiffException, IOException, InterruptedException {
		
	    /* Custometags displaed selected date range */
	    driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtFromDate")).clear();
	    //enter date
	    driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtFromDate")).sendKeys(timed);
	    thread();
	    driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtToDate")).clear();
	    thread();
	    //click on search
	    driver.findElement(By.id("ctl00_ContentPlaceHolder1_lbtnSearch")).click();
		Thread.sleep(500);
		thread();
		error=driver.findElement(By.id("ctl00_ContentPlaceHolder1_divNoRecords"));
		if(error.isDisplayed())
		{
			System.out.println("custome tags not avilalabe in selected  date"+error.getText());
			PassScreenshot(driver,"CustomTag/checkCustometag","In date range custome tags displayed as grid");
		}
		else
		{
			System.out.println("custometags displayed");
			FailScreenshot(driver,"CustomTag/checkCustometag","Custometags displaed selected date range");
		}			
}
@Test(priority=5)
public void checkwithblanksearch() throws IOException, InterruptedException
{
	    driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtFromDate")).clear();
	    driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtToDate")).clear();
	    //click on search
		driver.findElement(By.id("ctl00_ContentPlaceHolder1_lbtnSearch")).click();
		thread();
		thread();
		customtaggrid=driver.findElement(By.id("ctl00_ContentPlaceHolder1_divCustomTags"));
		Thread.sleep(1000);
		if(customtaggrid.isDisplayed())
		{
			System.out.println("Grid is displayed with blank search");
			PassScreenshot(driver,"CustomTag/checkgridwithblank","custometagsgrid as blank search");
		}
		else
		{
			System.out.println("grid not displayed as blank serach");
			FailScreenshot(driver,"CustomTag/checkgridwithblank","Custometags not displaed as blank");
		}
}
@Test(priority=6)
public void checkAddcustometagpage() throws InterruptedException, BiffException, IOException {
	 
	 //compare URLs
	 driver.findElement(By.id("ctl00_ContentPlaceHolder1_lbtnAddCustomTag")).click();
	 thread();
	 thread();
	 f=new File(CustomTag);
	 wb = Workbook.getWorkbook(f);
	 s = wb.getSheet(0);
	 CurrentURL=driver.getCurrentUrl();
	 System.out.println(CurrentURL);
	 thread();	 
	 if(AddCustomTagUrl.equalsIgnoreCase(CurrentURL))
	 {
		 System.out.println("Add custome page opened");
         PassScreenshot(driver,"CustomTag/checkAddCustometagpage","Custometagpageopened");   
	 }
	 else
	 {
		 System.out.println("Add custome tag page not opened");
		 FailScreenshot(driver,"CustomTag/checkAddCustometagpage","Add custometag page not opened");
	 }
	 }
@Test(priority=7)
public void checkErrorsinADDCustometagpage() throws IOException, InterruptedException {
	 
	 //*****
	 //**click on save without enter data checking errors under mandatory fields 
	 driver.findElement(By.id("ctl00_ContentPlaceHolder1_lbtnSaveTop")).click();
	 thread();
	 //check error
	 TagnameError=driver.findElement(By.id("ctl00_ContentPlaceHolder1_rfvTagName"));
	 try {		  
     if(TagnameError.isDisplayed())
	 {
		 System.out.println("Error display as "+TagnameError.getText());
	 }
	 thread();
	 tagcodeError=driver.findElement(By.id("ctl00_ContentPlaceHolder1_rfvTagCode"));
	 if(tagcodeError.isDisplayed())
	 {
		 System.out.println("Tag code error displayed as "+tagcodeError.getText());
	 }
	 thread();
	 conditionspplyerror=driver.findElement(By.id("ctl00_ContentPlaceHolder1_rfvConditionApplicable"));
	 if(conditionspplyerror.isDisplayed())
	 {
		 System.out.println("Conditionapplyerror displayed as "+conditionspplyerror.getText());
		 
	 }
	     PassScreenshot(driver,"CustomTag/Errors checking without enter data", "Errors displayed under mandatory fields");
	 }
	 catch (Exception e) {
		 System.out.println("Errors not displayed");
		 FailScreenshot(driver,"CustomTag/Errors checking without enter data", "Errors not displaying under mandatory fields");
	 }
	 thread(); 	 
	 
	 //*** checking condition applicable as yes selecting Error displaying or not without enter data
	 //click on Yes radio button
	 driver.findElement(By.id("ctl00_ContentPlaceHolder1_rbtnConditionApplicable_0")).click();
	 thread();
	 thread();
	 ConditionYesError=driver.findElement(By.id("ctl00_ContentPlaceHolder1_lblErrorMessage"));
	 thread();	 
	 if(ConditionYesError.isDisplayed())
	 {
		 System.out.println("Error displayed as "+ConditionYesError.getText());
		 PassScreenshot(driver,"CustomTag/checkerrorConditionAsYes", "error Should displayed");
	 }
	 else
	 {
		 System.out.println("Error not displayed");
		 FailScreenshot(driver,"CustomTag/checkerrorConditionAsYes", "Error not displayed");
	 }
	 
	 //** checking invalid Errors under tag name and code
	 // enter Numerics //
	 driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtTagName")).sendKeys(s.getCell(6, 1).getContents());
	 thread();
	 driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtTagCode")).sendKeys(s.getCell(7, 1).getContents());
	 thread();
	 driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtTagCode")).sendKeys(Keys.TAB);
	 thread();
	 InvalidtagError=driver.findElement(By.id("ctl00_ContentPlaceHolder1_revTagName")).getText();
	 thread();
	 InvalidTagcodeError=driver.findElement(By.id("ctl00_ContentPlaceHolder1_revTagCode")).getText();
	 thread();
	 driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtTagName")).clear();
	 thread();
	 driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtTagCode")).clear();
	 thread();
	 
	 //enter Special chracters***
	 // *******	 
	 driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtTagName")).sendKeys(s.getCell(6, 2).getContents());
	 thread();
	 driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtTagCode")).sendKeys(s.getCell(7, 2).getContents());
	 thread();
	 driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtTagCode")).sendKeys(Keys.TAB);
	 InvalidtagError1=driver.findElement(By.id("ctl00_ContentPlaceHolder1_revTagName")).getText();
	 thread();
	 InvalidTagcodeError1=driver.findElement(By.id("ctl00_ContentPlaceHolder1_revTagCode")).getText();
	 thread();
	 try {
		 
	 //compare invalid tag name error
	 if(InvalidtagError.equalsIgnoreCase(InvalidtagError1))
	 {
		 System.out.println("Tag name should not accept numerics and special characters error display as "+InvalidtagError1);
		 PassScreenshot(driver,"CustomTag/InvalidTagnameError", "Invalid tag name Error displayed");
	 }
	 thread();
	 if(InvalidTagcodeError.equalsIgnoreCase(InvalidTagcodeError1))
	 {
		 System.out.println("Tag code should not accept numerics and special characters error displayed as "+InvalidTagcodeError1);
		 PassScreenshot(driver,"CustomTag/InvalidTagCodeerror", "Invalid Tag code error displayed");
	 }
     }
	 catch (Exception e) {
		 System.out.println("Tag name and Code accepting Numerics and specilal characters");
		 FailScreenshot(driver,"CustomTag/InvalidTagnameandCode", "Invalid errors not displaying");
	 }
	 Thread.sleep(1000);
}
@Test(priority=8)
public void chekcondintionYEs() throws InterruptedException, IOException
{
	 //click on Publish 
	 driver.findElement(By.id("ctl00_ContentPlaceHolder1_chkPublished")).click();
	 Thread.sleep(1000);
	 Thread.sleep(1000);
	 driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtTagName")).clear();
	 thread();
	 driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtTagCode")).clear();
	 thread();
	 //entr tag name
	 driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtTagName")).sendKeys(s.getCell(8,1).getContents());
	 Thread.sleep(3000);
	 //enter tag code
	 driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtTagCode")).sendKeys(s.getCell(9,1).getContents());
	 Thread.sleep(5000);
	 driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtTagDescription']")).sendKeys("test");
	 //click On Yes condition apply
	 driver.findElement(By.xpath("//*[@class='labels']/label[contains(text(),'Yes')]")).click();
	 Thread.sleep(10000);
	 //check popup
	 Popup=driver.findElement(By.xpath("//*[@id='divCustomTagPopup']/div/div[2]"));
	 if(Popup.isDisplayed())
	 {
		 System.out.println("popup displayed when click on Yes");
		 PassScreenshot(driver,"CustomTag/CheckPopupYes", "Popup displayed");
	 }
	 else
	 {
		 System.out.println("Popup not displayed");
		 FailScreenshot(driver,"CustomTag/CheckPopupYes", "Popup not displayed when click on yes");
	 }
	 Thread.sleep(5000);
}
@Test(priority=9)
public void checkvalidationinpopup() throws IOException, InterruptedException {
	 
	 //click on save
	 Thread.sleep(5000);
	 driver.findElement(By.id("ctl00_ContentPlaceHolder1_lnkPopupSave")).click();
	 Thread.sleep(6000);
	 // check Error under Member attribute
	 memberattribute=driver.findElement(By.id("ctl00_ContentPlaceHolder1_rfvConditionType"));
	 Attributeerror=driver.findElement(By.id("ctl00_ContentPlaceHolder1_rfvAttributeValue"));
	 languages=driver.findElement(By.id("ctl00_ContentPlaceHolder1_rfvConditionLanguage"));	 
	 try {	 
	 if(memberattribute.isDisplayed())
	 {
		 System.out.println("Error displayed as "+memberattribute.getText());
	 }
	 thread();
	 if(Attributeerror.isDisplayed())
	 {
		 System.out.println("Error displayed as "+Attributeerror.getText());
	 }
	 thread();
	 if(languages.isDisplayed())
	 {
		 System.out.println("error displayed as "+languages.getText());
	 }
	     PassScreenshot(driver,"CustomTag/check Errors", "Errors displayed under mandatory fields");	 
     }
	 catch (Exception e) {
		 System.out.println("Errors not displaying");
		 FailScreenshot(driver,"CustomTag/CheckErrors", "Errors not displaying");
	 }
	 //check link to be shortend
	 //click on Check box
	 driver.findElement(By.id("ctl00_ContentPlaceHolder1_chkIsBitlyLink")).click();
	 //enter invalid content
	 driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtConditionalContent")).sendKeys(s.getCell(10,1).getContents());
	 thread();
	 //click on save
	 driver.findElement(By.id("ctl00_ContentPlaceHolder1_lnkPopupSave")).click();
	 Thread.sleep(5000);
	 errorforURL=driver.findElement(By.id("ctl00_ContentPlaceHolder1_revConditionURLContent"));
	 thread();
	 if(errorforURL.isDisplayed())
	 {
		 System.out.println("Error displayed as "+errorforURL.getText());
		 PassScreenshot(driver,"CustomTag/ChecktheError", "invalid error displaying");
	 }
	 else
	 {
		 System.out.println("Error not displayed");
		 FailScreenshot(driver,"CustomTag/ChecktheError", "Error not displaying");
	 }
	 Thread.sleep(500);
}
@SuppressWarnings("unlikely-arg-type")
@Test(priority=10)
public void conditioncreation() throws InterruptedException, IOException, BiffException{
	 
	 f=new File(CustomTag);
	 wb = Workbook.getWorkbook(f);
	 s = wb.getSheet(0);
	 for (int i = 1; i < 2; i++) {
	 Thread.sleep(5000);
	 //select Member attribute
	 Select Mem=new Select(driver.findElement(By.id("ctl00_ContentPlaceHolder1_ddlMemberAttribute")));
	 Mem.selectByVisibleText(s.getCell(11, i).getContents());
	 Membervalue=s.getCell(11, i).getContents();
	 thread();
	 Select Attribute=new Select(driver.findElement(By.id("ctl00_ContentPlaceHolder1_ddlMemberAttributeValue")));
	 Attribute.selectByVisibleText(s.getCell(12, i).getContents());
	 attributevalue=s.getCell(12, i).getContents();
	 thread();
	 Select language=new Select(driver.findElement(By.id("ctl00_ContentPlaceHolder1_ddlConditionLanguage")));
	 language.selectByVisibleText(s.getCell(13, i).getContents());
	 Lags=s.getCell(13, i).getContents();
	 thread();
	 //enter content based on linktobe
	 if(s.getCell(14, i).getContents().equals("No"))
	 {
	 System.out.println("link to be not selected");
	 driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtConditionalContent")).clear();
	 driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtConditionalContent")).sendKeys(s.getCell(8,i).getContents());
	 driver.findElement(By.id("ctl00_ContentPlaceHolder1_chkIsBitlyLink")).click();
	 thread();
	 thread();
	 //enter content as message only not link		
	 }
	 else 
	 {
	 System.out.println("link to be selected");
	 driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtConditionalContent")).clear();
	 driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtConditionalContent")).sendKeys(s.getCell(8,i).getContents());
	 }
	 thread();
	 //click on save
	 driver.findElement(By.xpath("(//*[text()='Save'])[3]")).click();
	 Thread.sleep(5000);
	 }
	 thread();
	 //check success message
	 conditionmsg=driver.findElement(By.id("ctl00_ContentPlaceHolder1_lblPopUpSuccessMessage"));
	 if(conditionmsg.isDisplayed())
	 {
        System.out.println("Success message displayed as "+conditionmsg.getText());
        PassScreenshot(driver,"CustomTag/Conditioninserting", "Condition inserted successfully");
	 }
	 else
	 {
		System.out.println("Condition not inserted");
		FailScreenshot(driver,"CustomTag/Conditioninserting", "Condition not inserted");
	 }
	 //check grid and grid values
	 thread();
	 try {			
	 grid=driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_divCustomTags']/table/tbody"));
	 if(grid.isDisplayed())
	 {	
	 for (int j = 1; j <=4; j++) {
		
	 ArrayList<String> ar=new ArrayList<String>();
	 List<WebElement> list=driver.findElements(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_divCustomTags']/table/tbody/tr[2]/td["+j+"]"));
	 for (WebElement Element : list) {
	 ar.add(Element.getText());
	 System.out.println(ar);
	 if(ar.equals(Membervalue))
	 {
		System.out.println("member attribute value matched");
	 }
	 thread();
	 if(ar.equals(attributevalue))
	 {
		System.out.println("Attribute value matched");
	 }
	 thread();
	 if(ar.equals(Lags))
	 {
		System.out.println("Languages matched");
	 }
		PassScreenshot(driver,"CustomTag/checkConditionvaluesingrid", "Condition values matched");
	 }	
	 }
     }
     }
	 catch (Exception e) {
		System.out.println("given condition values not matched");
		FailScreenshot(driver,"CustomTag/checkConditionvaluesingrid", "condition values not matched in grid");
	 }
	 thread();
	 //click on close
	 driver.findElement(By.xpath("//*[@id='divCustomTagPopup']/div/div[2]/div[1]/div/span[2]")).click();
	 thread();
	 Thread.sleep(5000);	
}
@Test(priority=11)
public void checkConditionlink() throws InterruptedException, IOException, BiffException{
	 
	 f=new File(CustomTag);
	 wb = Workbook.getWorkbook(f);
	 s = wb.getSheet(0);
	 //click on Edit
	 driver.findElement(By.id("ctl00_ContentPlaceHolder1_lbtnEditTop")).click();
	 thread();
	 Thread.sleep(5000);
	 //click on condition link
	 driver.findElement(By.linkText("Conditions")).click();
	 Thread.sleep(4000);
	 thread();
	 Popup=driver.findElement(By.xpath("//*[@id='divCustomTagPopup']/div/div[2]"));
	 if(Popup.isDisplayed())
	 {
		 System.out.println("popup displayed when click on Yes");
		 PassScreenshot(driver,"CustomTag/CheckPopup", "Popup displayed");
	 }
	 else
	 {
		 System.out.println("Popup not displayed");
		 FailScreenshot(driver,"CustomTag/CheckPopup", "Popup not displayed when click on yes");
	 }
	 //click on close	
	 driver.findElement(By.xpath("//*[@id='divCustomTagPopup']/div/div[2]/div[1]/div/span[2]")).click();
	 thread();
	 Thread.sleep(5000);
}
@Test(priority=12)
public void checkcreatedtag() throws InterruptedException, IOException, RowsExceededException, WriteException {
	 
	 //click on Custome Tag
	 driver.findElement(By.linkText("Custom Tag")).click();
	 thread();
	 //enter tag name in search
	 driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtCustomTag")).sendKeys(s.getCell(8, 1).getContents());
	 //click on search
	 thread();
	 driver.findElement(By.id("ctl00_ContentPlaceHolder1_lbtnSearch")).click();
	 thread();
	 thread();
	 tagCode=driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_divCustomTags']/table/tbody"));
	 if(tagCode.isDisplayed())
	 {
		//get tag code	
		code=driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_divCustomTags']/table/tbody/tr[2]/td[2]")).getText();
		System.out.println("code is" +code);
	    PassScreenshot(driver,"CustomTag/tagcode", "created tag code displayed");
	 }
	 else
	 {
		System.out.println("tag not displayed");
		FailScreenshot(driver,"CustomTag/tagcode", "Tag not displayed");
	 }
}
@Test(priority=13)
public void chekcondintionNO() throws InterruptedException, IOException {
	 
	 //click on add custome tag
	 driver.findElement(By.id("ctl00_ContentPlaceHolder1_lbtnAddCustomTag")).click();
	 thread();
	 thread();
	 //click on Publish 
	 driver.findElement(By.id("ctl00_ContentPlaceHolder1_chkPublished")).click();
	 thread();
	 thread();
	 //entr tag name
	 driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtTagName")).sendKeys(s.getCell(8,2).getContents());
	 thread();
	 driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtTagCode")).sendKeys(s.getCell(9,2).getContents());
	 Thread.sleep(2000);
	 //click On No condition apply
	 driver.findElement(By.id("ctl00_ContentPlaceHolder1_rbtnConditionApplicable_1")).click();
	 Thread.sleep(1000);
	 thread();
	 //check popup
	 Popup1=driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_trNoCondition']/td/div"));
	 if(Popup1.isDisplayed())
	 {
		 System.out.println("popup displayed when click on no");
		 PassScreenshot(driver,"CustomTag/checkgridno", "Popup displayed");
	 }
	 else
	 {
		 System.out.println("Popup not displayed");
		 FailScreenshot(driver,"CustomTag/checkgridno", "Popup not displayed when click on no");
	 }
}
@Test(priority=14)
public void resetcondition() throws InterruptedException, IOException {
     
	 lng=driver.findElement(By.id("ctl00_ContentPlaceHolder1_ddlLanguage"));
     Select sa=new Select(lng);
     sa.selectByVisibleText(s.getCell(13,2).getContents());
     //enter content
     thread();
     //check link to be shortend
	 //click on Check box
	 driver.findElement(By.id("ctl00_ContentPlaceHolder1_chkIsBitlyLinkNoCondition")).click();
	 thread();
	 thread();
	 //enter invalid content
	 driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtContent")).sendKeys(s.getCell(10, 2).getContents());
	 thread();
	 //click on reset
	 driver.findElement(By.id("ctl00_ContentPlaceHolder1_lbtnResetContent")).click();
	 thread();
	 thread();
	 if(!(driver.findElement(By.id("ctl00_ContentPlaceHolder1_chkIsBitlyLinkNoCondition")).isSelected()))
	 {
		 System.out.println("data reseted");
		 PassScreenshot(driver,"CustomTag/Resetdata", "click on reset all data cleared");
	 }
	 else
	 {
		 System.out.println("fail data not cleared");
		 FailScreenshot(driver,"CustomTag/Resetdata", "data not cleared");
	 }
}
@Test(priority=15)
public void addcondition() throws InterruptedException, IOException {
	 
	 lng=driver.findElement(By.id("ctl00_ContentPlaceHolder1_ddlLanguage"));
	 Select sa=new Select(lng);
	 sa.selectByVisibleText(s.getCell(13,2).getContents());
	 //enter content
	 thread();
	 //check link to be shortend
	 //click on Check box
	 driver.findElement(By.id("ctl00_ContentPlaceHolder1_chkIsBitlyLinkNoCondition")).click();
	 thread();
	 thread();
	 //enter invalid content
	 driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtContent")).sendKeys(s.getCell(10,2).getContents());
	 thread();
	 //click on add
	 driver.findElement(By.id("ctl00_ContentPlaceHolder1_lbtnSaveContent")).click();
	 thread();
	 thread();
	 successmsg=driver.findElement(By.id("ctl00_ContentPlaceHolder1_lblCommunicationTemplateSuccess"));
	 if(successmsg.isDisplayed())
	 {
		System.out.println("Tag inserted and message display as "+ successmsg.getText());
		PassScreenshot(driver,"CustomTag/Checkinserting", "Tag inserted");
	 }
	 else
	 {
		 System.out.println("Tag not inserted");
		 FailScreenshot(driver,"CustomTag/Checkinserting", "Tag not inserted");
	 }
	 thread();
	 //check grid
	/*
	 * nogrd=driver.findElement(By.xpath(
	 * "//*[@id='ctl00_ContentPlaceHolder1_divCustomTagNoConditionContent']/div/div/table/tbody"
	 * )); if(nogrd.isDisplayed()) { System.out.println("pass");
	 * passscreenshot(driver, "Nogrd", "grid displayed"); } else {
	 * System.out.println("fail"); failscreenshot(driver, "Nogrd",
	 * "grid not displayed"); }
	 */		 
}
@Test(priority=16)
public void gettagcode() throws InterruptedException, IOException, RowsExceededException, WriteException {
	 
	 //click on Custome Tag
	 driver.findElement(By.linkText("Custom Tag")).click();
	 thread();
	 thread();
	 //enter tag name in search
	 driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtCustomTag")).sendKeys(s.getCell(8,1).getContents());
	 //click on search
	 thread();
	 driver.findElement(By.id("ctl00_ContentPlaceHolder1_lbtnSearch")).click();
	 thread();
	 thread();
	 tagCode1=driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_divCustomTags']/table/tbody"));
	 if(tagCode1.isDisplayed())
	 {
	 //get tag code		
	 code1=driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_divCustomTags']/table/tbody/tr[2]/td[2]")).getText();
	    System.out.println("code is" +code1);
		PassScreenshot(driver,"CustomTag/tagcodes", "created tag code displayed");
	 }
	 else
	 {
		System.out.println("tag not displayed");
		FailScreenshot(driver,"CustomTag/tagcodes", "Tag not displayed");
	 }		
}
@Test(priority=17)
public void InsertCodeInCommunicationAlert() throws InterruptedException, IOException, RowsExceededException, WriteException {
	 
	 //go to CommunicationAlert module
	 driver.get(CommunicationAlertsUrl);
	 Thread.sleep(5000);
	 //search AlertAccrual 
	 driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtAlertType")).sendKeys("Transaction Accrual");
	 driver.findElement(By.id("ctl00_ContentPlaceHolder1_lbtnSearch")).click();
	 Thread.sleep(5000);
	 driver.findElement(By.id("ctl00_ContentPlaceHolder1_repCommunicationTemplates_ctl01_lbtnEdit")).click();
	 Thread.sleep(5000);
	 driver.findElement(By.id("ctl00_ContentPlaceHolder1_lbtnEditTop")).click();
	 Thread.sleep(5000);
	 driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtSmsTemplateContent")).sendKeys(code1);
	 Thread.sleep(5000);
	 driver.findElement(By.id("ctl00_ContentPlaceHolder1_lbtnSaveTop")).click();
	 Thread.sleep(1000);
	 if(driver.findElement(By.id("ctl00_ContentPlaceHolder1_lblCommunicationTemplateSuccess")).isDisplayed())
	 {
		   PassScreenshot(driver,"CustomTag/Alert", "Alert saved successfully");
	 }
	 else {
		   FailScreenshot(driver,"CustomTag/Alert", "Alert not saved");
	 }
}
@Test(priority=18)
public void transaction() throws InterruptedException, IOException, RowsExceededException, WriteException {
	 
	 driver.get(StorepanelUrl);	
	 driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS); 
	 Thread.sleep(3000);
	 //select store
	 driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ucStorePopup_rptPartnerStores_ctl00_rbtPartnerStores']")).click();
	 driver.findElement(By.xpath("(//*[@title='Submit'])[1]")).click();
	 Thread.sleep(5000);
	 driver.findElement(By.id("ctl00_liPoints")).click();
	 Thread.sleep(5000);
	 driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ucSearchMember_txtSearchMobile']")).sendKeys(EasyID);
	 Thread.sleep(5000);
	 driver.findElement(By.id("ctl00_ContentPlaceHolder1_ucSearchMember_lbtnSearch")).click();
	 Thread.sleep(15000);
	 driver.findElement(By.xpath("(//*[text()='Give Points'])[1]")).click();
	 Thread.sleep(5000);
	 //enter bill id 
	 abcdef = RandomStringUtils.randomAlphabetic(6);
	 System.out.println(abcdef);
	 Thread.sleep(5000);
	 driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtBillId']")).sendKeys(abcdef);
	 Thread.sleep(2000);
	 driver.findElement(By.id("ctl00_ContentPlaceHolder1_ddlOffer")).click();	     	
	 driver.findElement(By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_ddlOffer']//following::option)[2]")).click();
	 Thread.sleep(2000);
	 Thread.sleep(12000);
	 //amount
     driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtAmount")).sendKeys("100");
     scrollIntoView(driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lbtnCollect']")));
	 driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lbtnCollect']")).click();
	 Thread.sleep(5000);    	
	 Thread.sleep(2000);             			
	 WebElement message = driver.findElement(By.xpath(".//*[@id='ctl00_ContentPlaceHolder1_lblAccrualSuccess']"));
	 if(message.isDisplayed())
	 {
			String m=message.getText();
	  		Reporter.log(m);
	  		System.out.println(m);
	 if(m.equalsIgnoreCase("Points collected :"))
	 {
		   PassScreenshot(driver,"CustomTag/Points", "transaction successfully");
	 }		  		
	 else
	 {
		   FailScreenshot(driver,"CustomTag/Points", "transaction fail");
	 }		  
	 } 
 }
@Test(priority=19)
public void TagCkecking() throws InterruptedException, IOException, RowsExceededException, WriteException {
	 
	 driver.get(AlertURL);
	 Thread.sleep(5000);
	 Select Type=new Select(driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlCommunicationType']")));
	 Type.selectByVisibleText("SMS");
	 Thread.sleep(5000);
	 driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtSearchWord")).sendKeys(EasyID);
	 Select Trans=new Select(driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlAlertTypes']")));
	 Trans.selectByVisibleText("Transaction Accrual");
	 Thread.sleep(5000);
	 driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtStartDate")).click();
	 driver.findElement(By.xpath("//*[@class=' ui-datepicker-days-cell-over  ui-datepicker-today']")).click();
	 Thread.sleep(5000);
	 driver.findElement(By.xpath("//*[text()='Search']")).click();
	 Thread.sleep(5000);
	 try {
	 String message1=driver.findElement(By.xpath("(//*[text()='Message']//following::div)[2]")).getText();
	 System.err.println(message1);
	 if(message1.contains(s.getCell(8,2).getContents()))
	 {
		 PassScreenshot(driver,"CustomTag/TagCkecking", "Given customtag is displaying in message ");
	 }
	 else
	 {
		String message2=driver.findElement(By.xpath("(//*[text()='Message']//following::div)[6]")).getText();
		System.err.println(message2);
	 if(message2.contains(s.getCell(8,2).getContents()))
	 {
		 PassScreenshot(driver,"CustomTag/TagCkecking", "Given customtag is displaying in message ");
	 }
	 else
	 {
		 FailScreenshot(driver,"CustomTag/TagCkecking", "Given customtag is not displaying");
	 }
	 }
	 } catch (Exception e) {
		// TODO: handle exception
	 }		 
  }
  @AfterClass
  public void quitbrowser() 
  {	    
	   if(driver != null)
	      driver.quit();
  } 
}