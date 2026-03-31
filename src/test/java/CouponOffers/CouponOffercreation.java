package CouponOffers;

import java.awt.AWTException;
import java.io.FileInputStream;
import java.io.IOException;
import jxl.Workbook;
import jxl.read.biff.BiffException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import com.lpaas.utils.CommonUtils;



public class CouponOffercreation extends CommonUtils {
//Requirmrnt : Creating coupon offer	
@Test(priority=0)
public void openUrlWithChrome() throws BiffException, IOException,InterruptedException, AWTException {
	
	openbrowser(Dynamicbrowser);
	ProgramLogin();		
	System.err.println("Successfully Loginned");
    driver.findElement(By.linkText("Skip")).click();	
	System.err.println("Clicked Skip link");
	Thread.sleep(2000);
	driver.findElement(By.linkText("Manage")).click();
	System.err.println("Admin Panel-clicked Manage Tab");
	}
@Test(priority=1)
public void general_tab() throws BiffException, IOException, InterruptedException {	
	Thread.sleep(1000);
	driver.findElement(By.linkText("Coupon Offer")).click();
	System.err.println("clicked Coupon Offer Tab");

	Thread.sleep(2000);
	driver.findElement(By.id("ctl00_ContentPlaceHolder1_lbtnAddOffer")).click();
	System.err.println("clicked add Coupon Offer button");

	Thread.sleep(5000);
	fi=new FileInputStream(CouponOfferCreation);
	wb = Workbook.getWorkbook(fi);
	s=wb.getSheet(0);
		
	//checking publish
	driver.findElement(By.name("ctl00$ContentPlaceHolder1$chkPublish")).click();
	System.err.println("clicked publish checkbox");
	Thread.sleep(1000);
	//checking allow coupon issuance
	driver.findElement(By.name("ctl00$ContentPlaceHolder1$chkCouponIssuance")).click();
	System.err.println("clicked allow coupon issuance checkbox");
	
	Thread.sleep(1000);
	//checking allow coupon issuance on redemption
	driver.findElement(By.id("ctl00_ContentPlaceHolder1_chkIssuanceOnRedemption")).click();
	System.err.println("clicked allow coupon issuance on redemption checkbox");
	
	Thread.sleep(1000);
	//checking allow accrual
	driver.findElement(By.id("ctl00_ContentPlaceHolder1_chkIsAllowAccrual")).click();
	System.err.println("clicked Allow accrual");

	Thread.sleep(1000);
	//checking allow redemption
	driver.findElement(By.id("ctl00_ContentPlaceHolder1_chkIsAllowRedemption")).click();
	System.err.println("clicked Allow redemption");
	Thread.sleep(1000);
	
	//filling offer name
	driver.findElement(By.name("ctl00$ContentPlaceHolder1$txtShoppingOfferName")).sendKeys(s.getCell(0,1).getContents());

	System.err.println("Entered Offername");
	//filling offer code
	driver.findElement(By.name("ctl00$ContentPlaceHolder1$txtOfferCode")).sendKeys(s.getCell(1,1).getContents());
	System.err.println("Entered Offercode");
	//start date
	driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtStartDate")).sendKeys(timed);
	System.err.println("Entered Start Date");
	//End date
	driver.findElement(By.xpath(".//*[@id='ctl00_ContentPlaceHolder1_txtEndDate']")).sendKeys(s.getCell(4,1).getContents());
	System.err.println("Entered End Date");
	
	driver.findElement(By.id("ctl00_ContentPlaceHolder1_ddlRedemptionPeriod")).click();
	//coupon redemption period
	Select s1=new Select(driver.findElement(By.id("ctl00_ContentPlaceHolder1_ddlRedemptionPeriod")));
	s1.selectByVisibleText(s.getCell(5,1).getContents());

	System.err.println("Selected Coupon Redeemption Period");
	Thread.sleep(10000);
	thread();
	try {
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtValidityDays']")).sendKeys("200");
	} catch (Exception e) {
		// TODO: handle exception
	}
	scrolldown(200);
	//immediatly
	driver.findElement(By.id("ctl00_ContentPlaceHolder1_rblRedeemabletype_0")).click();
	Thread.sleep(10000);
	thread();
	//unique coupon
	driver.findElement(By.id("ctl00_ContentPlaceHolder1_chkIsUnique")).click();
	Thread.sleep(10000);
	thread();
	//Prefix
	driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtPrefixCode']")).sendKeys("NC");
			
	//Coupon Use
	driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtCouponUse")).sendKeys(s.getCell(6,1).getContents());

	//Coupon User
	driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtCouponUsePerUser")).sendKeys(s.getCell(7,1).getContents());

	scrolldown(200);
	//Value
	driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtAmount")).sendKeys(s.getCell(8,1).getContents());
		
	//length
	driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtReferralCodeLength']")).sendKeys(s.getCell(2,1).getContents());
	
    //value type
	Select s2=new Select(driver.findElement(By.id("ctl00_ContentPlaceHolder1_ddlAmountType")));
	s2.selectByVisibleText(s.getCell(9,1).getContents());			
	Thread.sleep(4000);
	
	//Pos Promo
	driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtPOSPromo")).sendKeys(s.getCell(10,1).getContents());
	Thread.sleep(1000);
	scrolldown(500);
	//save
	driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lbtnSaveBottom']")).click();
	Thread.sleep(1000);
	//success validation
	WebElement success = driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtAmount"));
	String msg= success.getText();
	System.out.println(msg);

	WebElement v1 = driver.findElement(By.id("ctl00_ContentPlaceHolder1_ancEditTop"));				
	if(v1.isDisplayed())
	{ 
		System.out.println("Offer Created Successfully with General Tab");
		Reporter.log("Offer Created Successfully with General Tab");
	}
	else
	{  
		System.out.println("Offer not Created");
		Reporter.log("Offer not Created");
	}
	Thread.sleep(3000);								
    }
@Test(priority=2)
public void filters_tab() throws BiffException, IOException, InterruptedException {
	fi=new FileInputStream(CouponOfferCreation);
	wb = Workbook.getWorkbook(fi);
	s=wb.getSheet(0);
			
	Thread.sleep(1000);
	driver.findElement(By.linkText("Coupon Offer")).click();
	System.err.println("clicked Coupon Offer Tab");
	//filling offer name
	driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtCouponOfferName']")).sendKeys(s.getCell(1,1).getContents());

	System.err.println("Entered Offername");
	//search
    driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lbtnSearch']")).click();
    Thread.sleep(1000);
    //Edit
    driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_rptCouponOffer_ctl01_lbtnEdit']")).click();
    Thread.sleep(3000);
	//Filters tab
	driver.findElement(By.id("ctl00_ContentPlaceHolder1_lbtnFilters")).click();
	Reporter.log("clicked filters tab");
	Thread.sleep(5000);
	
	//Edit
	driver.findElement(By.id("ctl00_ContentPlaceHolder1_lnkFilterEditTop")).click();
	Thread.sleep(5000);	
	//Offer Enrollment
	//driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_chkIsCouponOfferEnrollment']")).click();
	//Thread.sleep(1000);
	
	//Tiers
	driver.findElement(By.xpath(".//*[@id='ctl00_ContentPlaceHolder1_selTier']")).click();
	Thread.sleep(1000);
	driver.findElement(By.id("ctl00_ContentPlaceHolder1_chkSelectAllTiers")).click();
	Thread.sleep(1000);
	driver.findElement(By.linkText("Close")).click();
	Thread.sleep(1000);
	scrolldown(500);
	try {
		//Member
		Select s1=new Select(driver.findElement(By.id("ctl00_ContentPlaceHolder1_ddlMemberActivity")));
		s1.selectByVisibleText("ANY");
		Reporter.log("Selected Member");
		Thread.sleep(4000);
	} catch (Exception e) {
		// TODO: handle exception
	}
	scrolldown(500);
    //Brands
	driver.findElement(By.xpath(".//*[@id='ctl00_ContentPlaceHolder1_selBrand']")).click();
	Thread.sleep(1000);
	driver.findElement(By.id("ctl00_ContentPlaceHolder1_chkSelectAllBrands")).click();
	Thread.sleep(5000);
	
    //Store
	driver.findElement(By.id("ctl00_ContentPlaceHolder1_selStores")).click();
	//Thread.sleep(1000);
	driver.findElement(By.id("ctl00_ContentPlaceHolder1_chkSelectAllStoress")).click();	
	Thread.sleep(5000);
	scrolldown(500);
	//Match Store
	driver.findElement(By.id("ctl00_ContentPlaceHolder1_chkMatchstore")).click();
	Thread.sleep(2000);
	Thread.sleep(2000);
	thread();	
	//Save
	driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lnkSaveFilterBottom']")).click();
	Thread.sleep(1000);
	
	WebElement v1= driver.findElement(By.id("ctl00_ContentPlaceHolder1_lnkFilterEditBottom"));
	if(v1.isDisplayed())
	{
		Reporter.log("Offer Created Successfully with Filters Tab");
	}
	else
	{
		Reporter.log("Offer not Created Successfully with Filters Tab");
	}
	Thread.sleep(1000);
}
@AfterClass
public void quitbrowser() 
{	    
	if(driver != null)
	   driver.quit();
} 
}