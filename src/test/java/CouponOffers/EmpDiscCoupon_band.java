package CouponOffers;

import java.awt.AWTException;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import jxl.Workbook;
import jxl.read.biff.BiffException;
import jxl.write.Label;
import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;
import jxl.write.WriteException;
import jxl.write.biff.RowsExceededException;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import com.lpaas.utils.CommonUtils;

import com.relevantcodes.extentreports.LogStatus;


public class EmpDiscCoupon_band extends CommonUtils {
	 String s4,s5,str;
	 //Requirmrnt : Creating employee discount coupon offer	and band
	 @Test(priority=0)
	 public void login() throws BiffException, IOException, InterruptedException {
		  
		        openbrowser(Dynamicbrowser);
                Thread.sleep(1000);
      		    ProgramLogin();
      		    Thread.sleep(1000);         		  		  
	 }
	 @Test(priority=1)
	 public void Stores() throws BiffException, IOException, InterruptedException {
		
		        Thread.sleep(2000);
		        //Store
				driver.findElement(By.xpath(".//*[@id='ctl00_ContentPlaceHolder1_ucStorePopup_rptPartnerStores_ctl00_rbtPartnerStores']")).click();
				Thread.sleep(2000);
				//Submit
				driver.findElement(By.xpath(".//*[@id='ctl00_ContentPlaceHolder1_ucStorePopup_lbtnStoreClose']")).click();
				Thread.sleep(2000);
	 }
	 @Test(priority=2)
	 public void manage() throws BiffException, IOException, InterruptedException
	 {		
			    //click on adminpanel
				driver.navigate().to(AdminpanelUrl);
				Thread.sleep(3000);
				driver.findElement(By.linkText("Manage")).click();
				Reporter.log("Admin Panel-clicked Manage Tab");
				Thread.sleep(2000);
				driver.findElement(By.linkText("Coupon Offer")).click();
				Reporter.log("clicked Coupon Offer Tab");
				Thread.sleep(4000);	
	 }
	 @Test(priority=3)
	 public void general_tab() throws BiffException, IOException, InterruptedException,WriteException 
	 {
		        f=new File(EMPCouponOfferCreation);
		        wb = Workbook.getWorkbook(f);
			    s=wb.getSheet(0);
				driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtCouponOfferName']")).sendKeys(s.getCell(1,1).getContents());
				driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lbtnSearch']")).click();
				Thread.sleep(8000);	   					 		  
		        try 
		        {		
		    	driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_rptCouponOffer_ctl01_lbtnEdit']")).click();
		    	Thread.sleep(10000); 
				//Filters tab
				driver.findElement(By.id("ctl00_ContentPlaceHolder1_lbtnFilters")).click();
				Reporter.log("clicked filters tab");
				Thread.sleep(20000);
				//Edit
				driver.findElement(By.id("ctl00_ContentPlaceHolder1_lnkFilterEditTop")).click();
				Thread.sleep(18000);
				//Tiers
			    driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_selTier']")).click();
			    Thread.sleep(8000);
			    driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_chkSelectAllTiers']")).click();	    
			    Thread.sleep(8000);
			    JavascriptExecutor jse21 = (JavascriptExecutor)driver;
				jse21.executeScript("window.scrollBy(0,650)", "");
				 Thread.sleep(3000);
		        //Brands
			    driver.findElement(By.xpath(".//*[@id='ctl00_ContentPlaceHolder1_ddlBrands']")).click();
			    Thread.sleep(8000);
			    driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_chkSelectAllBrands']")).click();	    
			    Thread.sleep(15000);
			    JavascriptExecutor jse22 = (JavascriptExecutor)driver;
				jse22.executeScript("window.scrollBy(0,350)", "");
				 Thread.sleep(3000);
			    //Store
				driver.findElement(By.id("ctl00_ContentPlaceHolder1_ddlStores")).click();
				Thread.sleep(5000);
				driver.findElement(By.xpath("//*[text()='"+s.getCell(13,1).getContents()+"']")).click();		
				Thread.sleep(5000);

			    //Match Store
			    driver.findElement(By.id("ctl00_ContentPlaceHolder1_chkMatchstore")).click();
			    Thread.sleep(10000);
			    
			    JavascriptExecutor jse2 = (JavascriptExecutor)driver;
				jse2.executeScript("window.scrollBy(0,650)", "");
				
				try {
					driver.findElement(By.id("ctl00_ContentPlaceHolder1_lnkSaveFilterBottom")).click();
					Thread.sleep(15000);
				} catch (Exception e) {
					// TODO: handle exception
				}//save
				try {
					driver.findElement(By.id("ctl00_ContentPlaceHolder1_lnkSaveFilterBottom")).click();
					Thread.sleep(15000);
				} catch (Exception e) {
					// TODO: handle exception
				}				
				WebElement v2= driver.findElement(By.id("ctl00_ContentPlaceHolder1_lnkFilterEditBottom"));
				if(v2.isDisplayed())
				{
					Reporter.log("Offer Created Successfully with Filters Tab");
					logger.log(LogStatus.PASS,"Offer Created Successfully with Filters Tab");
				}
				else
				{
					Reporter.log("Offer not Created Successfully with Filters Tab");
					logger.log(LogStatus.FAIL,"Offer not Created Successfully with Filters Tab");					
				}																 			  	    	
		        } 
		        catch (Exception e) 
		        {
		        driver.findElement(By.id("ctl00_ContentPlaceHolder1_lbtnAddOffer")).click();
		        Thread.sleep(4000);		           		          									
				f=new File(EMPCouponOfferCreation);
				wb = Workbook.getWorkbook(f);
				s=wb.getSheet(0);
				//checking publish
				driver.findElement(By.name("ctl00$ContentPlaceHolder1$chkPublish")).click();
				//checking allow coupon issuance
				driver.findElement(By.name("ctl00$ContentPlaceHolder1$chkCouponIssuance")).click();	
				Thread.sleep(4000);
				//checking issuance on redemption
				driver.findElement(By.name("ctl00$ContentPlaceHolder1$chkIssuanceOnRedemption")).click();
				Thread.sleep(4000);
				//checking allow accrual
				driver.findElement(By.name("ctl00$ContentPlaceHolder1$chkIsAllowAccrual")).click();
				Thread.sleep(4000);
				//checking issuance on redemption
				driver.findElement(By.name("ctl00$ContentPlaceHolder1$chkIsAllowRedemption")).click();		
				Thread.sleep(4000);
				
				Date d=new Date(); 
			    String str = new SimpleDateFormat("dd/MMM/yyyy").format(d);
			    System.out.println("date :"+str);
				
				WritableWorkbook wbb=Workbook.createWorkbook(f,wb);
				WritableSheet ws=wbb.getSheet(0);											
			    Label result=new Label(4,1, str); 
				ws.addCell(result);										
				wbb.write();
				wbb.close();
				f=new File(EMPCouponOfferCreation);
				wb = Workbook.getWorkbook(f);
				s=wb.getSheet(0);
				//filling offername
				driver.findElement(By.name("ctl00$ContentPlaceHolder1$txtShoppingOfferName")).sendKeys(s.getCell(0,1).getContents());			
				//filling offercode
				driver.findElement(By.name("ctl00$ContentPlaceHolder1$txtOfferCode")).sendKeys(s.getCell(1,1).getContents());			
				//start date
				driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtStartDate")).sendKeys(s.getCell(4,1).getContents());		
				//End date
				driver.findElement(By.xpath(".//*[@id='ctl00_ContentPlaceHolder1_txtEndDate']")).sendKeys(s.getCell(5,1).getContents());
				
				driver.findElement(By.name("ctl00$ContentPlaceHolder1$txtOfferCode")).click();
				//coupon redemption period
				Select s1=new Select(driver.findElement(By.id("ctl00_ContentPlaceHolder1_ddlRedemptionPeriod")));
				s1.selectByVisibleText(s.getCell(2,1).getContents());
				Reporter.log("Selected Coupon Redeemption Period");
				Thread.sleep(15000);	
				JavascriptExecutor jse2 = (JavascriptExecutor)driver;
				jse2.executeScript("window.scrollBy(0,350)", "");
				Thread.sleep(4000);
				//coupon reddeemable
				driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_rblRedeemabletype_0']")).click();
				Reporter.log("Selected Coupon Redeemable");
				Thread.sleep(15000);
				JavascriptExecutor jse3 = (JavascriptExecutor)driver;
				jse3.executeScript("window.scrollBy(0,350)", "");
				Thread.sleep(4000);
				//unique coupon
				driver.findElement(By.id("ctl00_ContentPlaceHolder1_chkIsUnique")).click();
				Reporter.log("clicked unique coupon checkbox");
				Thread.sleep(15000);			
				//Coupon Use
				driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtCouponUse")).sendKeys(s.getCell(3,1).getContents());
				Reporter.log("Entered Coupon Use");
				
				try {
					//Coupon User
					driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtCouponUsePerUser")).sendKeys(s.getCell(6,1).getContents());
					Reporter.log("Entered Coupon User");
				} catch (Exception e1) {
					// TODO: handle exception
				}					
				//Value
				driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtAmount")).sendKeys(s.getCell(7,1).getContents());
				Reporter.log("Entered Value");			
				//Employee discount
				driver.findElement(By.id("ctl00_ContentPlaceHolder1_chkRestriction")).click();
				Thread.sleep(15000);			
				//Association type
				driver.findElement(By.xpath("(//*[text()='"+s.getCell(22,1).getContents()+"'])[1]")).click();
				Thread.sleep(4000);
				JavascriptExecutor jse4 = (JavascriptExecutor)driver;
				jse4.executeScript("window.scrollBy(0,250)", "");
				Thread.sleep(4000);
				//select daily
				driver.findElement(By.id("ctl00_ContentPlaceHolder1_rptDuration_ctl01_rdbtnSelect")).click();
				Thread.sleep(8000);		
				//select monthly
				driver.findElement(By.id("ctl00_ContentPlaceHolder1_rptDuration_ctl02_rdbtnSelect")).click();
				Thread.sleep(8000);	
				//max discount daily
				driver.findElement(By.id("ctl00_ContentPlaceHolder1_rptDuration_ctl01_txtMaxDiscount")).sendKeys(s.getCell(16,1).getContents());			
				//max discount monthly
				driver.findElement(By.id("ctl00_ContentPlaceHolder1_rptDuration_ctl02_txtMaxDiscount")).sendKeys(s.getCell(17,1).getContents());					
				Thread.sleep(7000);	
				JavascriptExecutor jse5 = (JavascriptExecutor)driver;
				jse5.executeScript("window.scrollBy(0,-350)", "");
				Thread.sleep(4000);
		        //value type
				Select s2=new Select(driver.findElement(By.id("ctl00_ContentPlaceHolder1_ddlAmountType")));
				s2.selectByVisibleText(s.getCell(8,1).getContents());			
				Thread.sleep(4000);
				
				//Pos Promo
				driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtPOSPromo")).sendKeys(s.getCell(9,1).getContents());
				Thread.sleep(5000);
				JavascriptExecutor jse51 = (JavascriptExecutor)driver;
			    jse51.executeScript("window.scrollBy(0,1000)", "");
			    Thread.sleep(3000);
				//save
				driver.findElement(By.id("ctl00_ContentPlaceHolder1_lbtnSaveBottom")).click();
				
				//success validation
				WebElement success = driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtAmount"));
				String msg= success.getText();
				System.out.println(msg);
				Reporter.log(msg);
	
				WebElement v1 = driver.findElement(By.id("ctl00_ContentPlaceHolder1_ancEditTop"));				
				if(v1.isDisplayed())
				{
					Reporter.log("Offer Created Successfully with General Tab");
					logger.log(LogStatus.PASS,"Offer Created Successfully with General Tab");				
				}
				else
				{
					Reporter.log("Offer not created Successfully with General Tab");
					logger.log(LogStatus.FAIL,"Offer not created Successfully with General Tab");				
				}
				Thread.sleep(3000);
				JavascriptExecutor jse6 = (JavascriptExecutor)driver;
				jse6.executeScript("window.scrollBy(0,-1500)", "");
				Thread.sleep(5000);
			    //Filters tab
			    driver.findElement(By.id("ctl00_ContentPlaceHolder1_lbtnFilters")).click();
			    Reporter.log("clicked filters tab");
			    Thread.sleep(5000);
			
			    //Edit
			    driver.findElement(By.id("ctl00_ContentPlaceHolder1_lnkFilterEditTop")).click();
			    Thread.sleep(5000);
			    
			    //Tiers
			    driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_selTier']")).click();
			    Thread.sleep(5000);
			    driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_chkSelectAllTiers']")).click();	    
			    Thread.sleep(5000);
			    JavascriptExecutor jse7 = (JavascriptExecutor)driver;
			    jse7.executeScript("window.scrollBy(0,450)", "");
			    Thread.sleep(3000);
			    //Brands
			    driver.findElement(By.xpath(".//*[@id='ctl00_ContentPlaceHolder1_ddlBrands']")).click();
			    Thread.sleep(5000);
			    driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_chkSelectAllBrands']")).click();	    
			    Thread.sleep(15000);
			    JavascriptExecutor jse8 = (JavascriptExecutor)driver;
			    jse8.executeScript("window.scrollBy(0,350)", "");
			    Thread.sleep(3000);
			    //Store
				driver.findElement(By.id("ctl00_ContentPlaceHolder1_ddlStores")).click();
				Thread.sleep(5000);
				driver.findElement(By.xpath("//*[text()='"+s.getCell(13,1).getContents()+"']")).click();		
				Thread.sleep(5000);
				   JavascriptExecutor jse9 = (JavascriptExecutor)driver;
				   jse9.executeScript("window.scrollBy(0,250)", "");
				   Thread.sleep(3000);
				//Match Store
				driver.findElement(By.id("ctl00_ContentPlaceHolder1_chkMatchstore")).click();
				Thread.sleep(5000);
				
				JavascriptExecutor jse10 = (JavascriptExecutor)driver;
				jse10.executeScript("window.scrollBy(0,350)", "");
				
				//save
				driver.findElement(By.id("ctl00_ContentPlaceHolder1_lnkSaveFilterBottom")).click();
				Thread.sleep(15000);			
				WebElement v2= driver.findElement(By.id("ctl00_ContentPlaceHolder1_lnkFilterEditBottom"));
				if(v2.isDisplayed())
				{
					Reporter.log("Offer Created Successfully with Filters Tab");
					logger.log(LogStatus.PASS,"Offer Created Successfully with Filters Tab");
				}
				else
				{
					Reporter.log("Offer not Created Successfully with Filters Tab");
					logger.log(LogStatus.FAIL,"Offer not Created Successfully with Filters Tab");			
				}
				JavascriptExecutor jse11 = (JavascriptExecutor)driver;
				jse11.executeScript("window.scrollBy(0,-1500)", "");
				Thread.sleep(5000);																    									    					       							
		 }						   
	}
	@Test(priority=4,enabled=true)
	public void files_tab() throws BiffException, IOException, InterruptedException, AWTException {
		        //Filters tab
		        driver.findElement(By.id("ctl00_ContentPlaceHolder1_lbtnFile")).click();
				Thread.sleep(20000);		
				driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_fuGVcode']")).sendKeys(CouponCodes);
				Thread.sleep(5000);	
				/*
				 * //file upload using robot StringSelection ss=new StringSelection(
				 * "/home/harish/eclipse-workspace/Lpaas/NewStorePanelExcels/CouponCode2.xls");
				 * Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss, null); Robot
				 * r=new Robot(); r.keyPress(KeyEvent.VK_CONTROL); r.keyPress(KeyEvent.VK_V);
				 * r.keyRelease(KeyEvent.VK_V); r.keyRelease(KeyEvent.VK_CONTROL);
				 * Thread.sleep(1000); r.keyPress(KeyEvent.VK_ENTER);
				 * r.keyRelease(KeyEvent.VK_ENTER); Thread.sleep(2000);
				 */
				driver.findElement(By.id("ctl00_ContentPlaceHolder1_lbtnImport")).click();
				Thread.sleep(2000);
				Reporter.log("file uploaded");	
				Thread.sleep(2000);						
	}
	@Test(priority=5,enabled=true)
	public void Band() throws BiffException, IOException, InterruptedException, AWTException, RowsExceededException, WriteException{
		
		        Thread.sleep(10000);
		     	ProgramLogin();
				Thread.sleep(1000);		  		  	  
		        //click on adminpanel
				driver.navigate().to(ViewBandsUrl);
				f=new File(BandCreation);
				wb=Workbook.getWorkbook(f);
				s=wb.getSheet(0);
				//publish
			    driver.findElement(By.id("ctl00_ContentPlaceHolder1_chkPublish")).click();			 
				//band name
				driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtBandName")).sendKeys(s.getCell(0,1).getContents());					
				//band code 
				driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtBandCode")).sendKeys(s.getCell(1,1).getContents());			 
				//band Association
				driver.findElement(By.xpath("(//*[text()='"+s.getCell(8,1).getContents()+"'])[1]")).click();			 
				//select all
				driver.findElement(By.id("ctl00_ContentPlaceHolder1_rptDuration_ctl01_rdbtnSelect")).click();
				Thread.sleep(5000);				 
				//select all
				driver.findElement(By.id("ctl00_ContentPlaceHolder1_rptDuration_ctl02_rdbtnSelect")).click();
				Thread.sleep(5000);			 			 
				driver.findElement(By.id("ctl00_ContentPlaceHolder1_rptDuration_ctl01_txtMaxDiscount")).sendKeys(s.getCell(2,1).getContents());			 
				driver.findElement(By.id("ctl00_ContentPlaceHolder1_rptDuration_ctl02_txtMaxDiscount")).sendKeys(s.getCell(3,1).getContents());				 				 
				Thread.sleep(4000);							 
				driver.findElement(By.id("ctl00_ContentPlaceHolder1_lbtnSaveBottom")).click();
				Thread.sleep(5000);
			
				WebElement v1 = driver.findElement(By.id("ctl00_ContentPlaceHolder1_ancEditTop"));				
				if(v1.isDisplayed())
				{
						Reporter.log("Band Created Successfully with General Tab");
						logger.log(LogStatus.PASS,"Band Created Successfully ");					
				}
				else
				{
						Reporter.log("Band not created Successfully with General Tab");
						logger.log(LogStatus.FAIL,"Band not created Successfully");					
				}
				Thread.sleep(3000);					
	}
	@AfterClass
	public void quitbrowser() 
	{	    
		if(driver != null)
		   driver.quit();
	} 
 }



