package Tier_Rollback;

import java.io.File;
import java.io.IOException;
import java.io.StringReader;
import java.util.List;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import jxl.Workbook;
import jxl.read.biff.BiffException;
import jxl.write.Label;
import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;
import jxl.write.WriteException;
import jxl.write.biff.RowsExceededException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

import com.lpaas.utils.CommonUtils;
import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

import Excels.Excels;
   
  // First Execute RegesteAccount Api then  Execute this Api in the api Sku and Easypoint refund Api will excute 
    public class Senario03 extends CommonUtils{
	public String data=path+"TierRollBack//SaveSKUBillDetailsXMLdata.xls";
	public String MasterData=path+"TierRollBack//MasterData.xls";
	public ExtentReports report=new ExtentReports("ExtentReports/TierRollback"+programcode+"/SaveSKUBillDetails01.html");
	public ExtentTest logger =report.startTest("SaveSKUBillDetails01");
	public String Reuse = path + "TierRollBack//Reuse.xls";
	
     @Test(priority = 0)
	public void SaveSKUBillDetail() throws BiffException, IOException, ParserConfigurationException, SAXException, InterruptedException {
		f=new File(data);
		wb = Workbook.getWorkbook(f);
		s=wb.getSheet(2);
		openbrowser(Dynamicbrowser);
		for (int i = 1; i < s.getRows(); i++) {
			driver.get(APIURL);
			Select dropdown= new Select(driver.findElement(By.xpath("//*[@id='ddlSelectMethods']")));
			dropdown.selectByVisibleText("SaveSKUBillDetails");
			Actions a=new Actions(driver);
			a.sendKeys(Keys.TAB,"<Request>").build().perform();
			f=new File(MasterData);
			wb = Workbook.getWorkbook(f);
			s=wb.getSheet(0);
			a.sendKeys(Keys.ENTER,"<UserName>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(0,1).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</UserName>").build().perform();
			a.sendKeys(Keys.ENTER,"<SecurityToken>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(1,1).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</SecurityToken>").build().perform();
			a.sendKeys(Keys.ENTER,"<StoreCode>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(2,1).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</StoreCode>").build().perform();
			a.sendKeys(Keys.ENTER,"<CountryCode>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(3,1).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</CountryCode>").build().perform();
			f = new File(Reuse);
			wb = Workbook.getWorkbook(f);
			s1 = wb.getSheet(0);
			a.sendKeys(Keys.ENTER,"<EasyId>").build().perform();
			a.sendKeys(Keys.INSERT,s1.getCell(1,1).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</EasyId>").build().perform();
			f=new File(data);
			wb = Workbook.getWorkbook(f);
			s=wb.getSheet(2);
			a.sendKeys(Keys.ENTER,"<TransactionDate>").build().perform();
			a.sendKeys(Keys.INSERT,time).build().perform();
			a.sendKeys(Keys.INSERT,"</TransactionDate>").build().perform();
			a.sendKeys(Keys.ENTER,"<BillNo>").build().perform();
			a.sendKeys(Keys.INSERT,BillNo+i).build().perform();
			a.sendKeys(Keys.INSERT,"</BillNo>").build().perform();	   	  
			a.sendKeys(Keys.ENTER,"<Channel>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(6,i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</Channel>").build().perform();
			a.sendKeys(Keys.ENTER,"<CustomerType>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(7,i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</CustomerType>").build().perform();
			a.sendKeys(Keys.ENTER,"<BillValue>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(8,i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</BillValue>").build().perform();
			a.sendKeys(Keys.ENTER,"<PointsRedeemed>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(9,i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</PointsRedeemed>").build().perform();
			a.sendKeys(Keys.ENTER,"<PointsValueRedeemed>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(10,i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</PointsValueRedeemed>").build().perform();
			a.sendKeys(Keys.ENTER,"<SKUOfferCode>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(13,1).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</SKUOfferCode>").build().perform();
			a.sendKeys(Keys.ENTER,"<TransactionItems>").build().perform();
			a.sendKeys(Keys.ENTER,"<TransactionItem>").build().perform();
			a.sendKeys(Keys.ENTER,"<ItemType>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(15,i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</ItemType>").build().perform();
			a.sendKeys(Keys.ENTER,"<ItemQty>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(16,i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</ItemQty>").build().perform();
			a.sendKeys(Keys.ENTER,"<Unit>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(17,i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</Unit>").build().perform();
			a.sendKeys(Keys.ENTER,"<ItemTax>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(18,i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</ItemTax>").build().perform();
			a.sendKeys(Keys.ENTER,"<TotalPrice>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(19,i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</TotalPrice>").build().perform();
			a.sendKeys(Keys.ENTER,"<BilledPrice>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(20,i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</BilledPrice>").build().perform();
			a.sendKeys(Keys.ENTER,"<PointsAccrued>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(28,i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</PointsAccrued>").build().perform();
			a.sendKeys(Keys.ENTER,"<Department>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(21,i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</Department>").build().perform();
			a.sendKeys(Keys.ENTER,"<Category>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(22,i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</Category>").build().perform();
			a.sendKeys(Keys.ENTER,"<Group>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(24,i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</Group>").build().perform();
			a.sendKeys(Keys.ENTER,"<ItemId>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(23,i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</ItemId>").build().perform();
			a.sendKeys(Keys.ENTER,"</TransactionItem>").build().perform();
			a.sendKeys(Keys.ENTER,"</TransactionItems>").build().perform(); 
		     a.sendKeys(Keys.ENTER,"</Request>").build().perform();
			thread();
			driver.findElement(By.xpath("//*[@id='btnSubmit']")).click();

			File src1=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(src1, new File(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+"/SaveSKUBillDetails."+timestamp()+".png"));
			String XMLresponse=driver.findElement(By.xpath("//*[@id='txtResponse']")).getText();
			System.out.println(XMLresponse);
			DocumentBuilder builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
			InputSource sr = new InputSource();
			sr.setCharacterStream(new StringReader(XMLresponse));
			org.w3c.dom.Document doc = builder.parse(sr);
			String msg = doc.getElementsByTagName("ReturnMessage").item(0).getTextContent();
			System.out.println(msg);
			System.out.println("SaveSKUBillDetails Api ");

			try {
				String BillNum = String.valueOf(BillNo+i);
				System.out.println(BillNo+i);
				File f = new File(Reuse);
				Workbook wb1 = Workbook.getWorkbook(f);
				WritableWorkbook wbb1 = Workbook.createWorkbook(f, wb1);
				WritableSheet ws1 = wbb1.getSheet(0);
				Label result = new Label(1, 2, BillNo+i);
				ws1.addCell(result);
				wbb1.write();
				wbb1.close();
			} catch (Exception e) {
				// TODO: handle exception
			}	  
			if(msg.contains("Success")){
				System.out.println("Pass");
				logger.log(LogStatus.PASS,"Response is Success",logger.addScreenCapture(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+"/SaveSKUBillDetails."+timestamp()+".png")); 
			}else{
				System.out.println("Fail");
				logger.log(LogStatus.FAIL ,"Failed",logger.addScreenCapture(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+"/SaveSKUBillDetails."+timestamp()+".png")); 
			}

			report.endTest(logger);
			report.flush(); 
		}
		driver.close();
	}	

	@Test(priority = 1)
	public void TierUpgrade() throws BiffException, InterruptedException, IOException, RowsExceededException, WriteException {

		openbrowser(Dynamicbrowser);
		ProgramLogin();
		//Skip stores
		driver.findElement(By.id("ctl00_ContentPlaceHolder1_ucStorePopup_a2")).click();
		thread();
		//Clicking On report 
		driver.findElement(By.xpath("//*[@id='ctl00_rptParentModule_ctl05_ancChildRepeater']")).click();
		thread();
		scrolldown(300);
		//Clicking On Tier report 

		driver.findElement(By.xpath("//*[@id='ctl00_rptParentModule_ctl05_rptChild_ctl15_ancModuleName']")).click();
		//Selecting Start Date
		driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtStartDate")).sendKeys(timed);
		System.err.println("Entered From Date");
		//Selecting END Date
		thread();
		driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtEndDate")).sendKeys(timed);
		System.err.println("Entered To Date");
		f = new File(Reuse);
		wb = Workbook.getWorkbook(f);
		s1 = wb.getSheet(0);
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtEasyId']")).sendKeys(s1.getCell(1,1).getContents());
		// Selecting Tier
		thread();
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_selTier']")).click();
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_chkSelectAllTiers']")).click();

		// Selecting Store
		thread();
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlStore']")).click(); 
		driver.findElement(By.xpath( "//*[@id='ctl00_ContentPlaceHolder1_chkSelectAllStore']")).click();

		//Selecting Changes Tier
		thread();
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlTierChange']/option[5]")).click();
		thread();
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lbtnSearch']")).click();
		CommonUtils.Thread_Sleep(8);
		  List<WebElement> AllTier= driver.findElements(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_divMemberReport']/table/tbody/tr"));
	     System.out.println("List of all Tier :" +AllTier.size());
		  thread();
         for(int i=1;i<=AllTier.size();i++) {
        	String Tier_Values = driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_divMemberReport']/table/tbody/tr["+i+"]/td[3]")).getText();
        	System.out.println("Tier Values:"+Tier_Values);
         }
         
         driver.close();         
         }
@Test(priority = 2)
	public void Return_Refranse_Bill() throws BiffException, IOException, ParserConfigurationException, SAXException, InterruptedException {
		f=new File(data);
		wb = Workbook.getWorkbook(f);
		s=wb.getSheet(4);
		openbrowser(Dynamicbrowser);
		for (int i = 1; i < s.getRows(); i++) {
			driver.get(APIURL);
			Select dropdown= new Select(driver.findElement(By.xpath("//*[@id='ddlSelectMethods']")));
			dropdown.selectByVisibleText("SaveSKUBillDetails");
			Actions a=new Actions(driver);
			a.sendKeys(Keys.TAB,"<Request>").build().perform();
			f=new File(MasterData);
			wb = Workbook.getWorkbook(f);
			s=wb.getSheet(0);
			a.sendKeys(Keys.ENTER,"<UserName>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(0,1).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</UserName>").build().perform();
			a.sendKeys(Keys.ENTER,"<SecurityToken>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(1,1).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</SecurityToken>").build().perform();
			a.sendKeys(Keys.ENTER,"<StoreCode>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(2,1).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</StoreCode>").build().perform();
			a.sendKeys(Keys.ENTER,"<CountryCode>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(3,1).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</CountryCode>").build().perform();
			f = new File(Reuse);
			wb = Workbook.getWorkbook(f);
			s1 = wb.getSheet(0);
			a.sendKeys(Keys.ENTER,"<EasyId>").build().perform();
			a.sendKeys(Keys.INSERT,s1.getCell(1,1).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</EasyId>").build().perform();
			f=new File(data);
			wb = Workbook.getWorkbook(f);
			s=wb.getSheet(4);
			a.sendKeys(Keys.ENTER,"<TransactionDate>").build().perform();
			a.sendKeys(Keys.INSERT,time).build().perform();
			a.sendKeys(Keys.INSERT,"</TransactionDate>").build().perform();
			a.sendKeys(Keys.ENTER,"<BillNo>").build().perform();
			a.sendKeys(Keys.INSERT,BillNo).build().perform();
			a.sendKeys(Keys.INSERT,"</BillNo>").build().perform();	   	  
			a.sendKeys(Keys.ENTER,"<Channel>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(6,i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</Channel>").build().perform();
			a.sendKeys(Keys.ENTER,"<CustomerType>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(7,i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</CustomerType>").build().perform();
			a.sendKeys(Keys.ENTER,"<BillValue>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(8,i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</BillValue>").build().perform();
			a.sendKeys(Keys.ENTER,"<PointsRedeemed>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(9,i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</PointsRedeemed>").build().perform();
			a.sendKeys(Keys.ENTER,"<PointsValueRedeemed>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(10,i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</PointsValueRedeemed>").build().perform();
			a.sendKeys(Keys.ENTER,"<SKUOfferCode>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(13,1).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</SKUOfferCode>").build().perform();
			a.sendKeys(Keys.ENTER,"<TransactionItems>").build().perform();
			a.sendKeys(Keys.ENTER,"<TransactionItem>").build().perform();
			a.sendKeys(Keys.ENTER,"<ItemType>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(15,i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</ItemType>").build().perform();
			a.sendKeys(Keys.ENTER,"<ItemQty>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(16,i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</ItemQty>").build().perform();
			a.sendKeys(Keys.ENTER,"<Unit>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(17,i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</Unit>").build().perform();
			a.sendKeys(Keys.ENTER,"<ItemTax>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(18,i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</ItemTax>").build().perform();
			a.sendKeys(Keys.ENTER,"<TotalPrice>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(19,i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</TotalPrice>").build().perform();
			a.sendKeys(Keys.ENTER,"<BilledPrice>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(20,i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</BilledPrice>").build().perform();
			a.sendKeys(Keys.ENTER,"<PointsAccrued>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(28,i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</PointsAccrued>").build().perform();
			a.sendKeys(Keys.ENTER,"<Department>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(21,i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</Department>").build().perform();
			a.sendKeys(Keys.ENTER,"<Category>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(22,i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</Category>").build().perform();
			a.sendKeys(Keys.ENTER,"<Group>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(24,i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</Group>").build().perform();
			a.sendKeys(Keys.ENTER,"<ItemId>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(23,i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</ItemId>").build().perform();
			f = new File(Reuse);
			wb = Workbook.getWorkbook(f);
			s1 = wb.getSheet(0);
			a.sendKeys(Keys.ENTER,"<RefBillNo>").build().perform();
			a.sendKeys(Keys.INSERT,s1.getCell(1,2).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</RefBillNo>").build().perform();
			a.sendKeys(Keys.ENTER,"</TransactionItem>").build().perform();
			a.sendKeys(Keys.ENTER,"</TransactionItems>").build().perform(); 
		    a.sendKeys(Keys.ENTER,"</Request>").build().perform();
			thread();
			driver.findElement(By.xpath("//*[@id='btnSubmit']")).click();

			File src1=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(src1, new File(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+"/SaveSKUBillDetails."+timestamp()+".png"));
			String XMLresponse=driver.findElement(By.xpath("//*[@id='txtResponse']")).getText();
			System.out.println(XMLresponse);
			DocumentBuilder builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
			InputSource sr = new InputSource();
			sr.setCharacterStream(new StringReader(XMLresponse));
			org.w3c.dom.Document doc = builder.parse(sr);
			String msg = doc.getElementsByTagName("ReturnMessage").item(0).getTextContent();
			System.out.println(msg);
			System.out.println("SaveSKUBillDetails Api ");

			try {
				String BillNum = String.valueOf(BillNo);
				System.out.println(BillNo+i);
				File f = new File(Reuse);
				Workbook wb1 = Workbook.getWorkbook(f);
				WritableWorkbook wbb1 = Workbook.createWorkbook(f, wb1);
				WritableSheet ws1 = wbb1.getSheet(0);
				Label result = new Label(1, 2, BillNo);
				ws1.addCell(result);
				wbb1.write();
				wbb1.close();
			} catch (Exception e) {
				// TODO: handle exception
			}	  
			if(msg.contains("Success")){
				System.out.println("Pass");
				logger.log(LogStatus.PASS,"Response is Success",logger.addScreenCapture(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+"/SaveSKUBillDetails."+timestamp()+".png")); 
			}else{
				System.out.println("Fail");
				logger.log(LogStatus.FAIL ,"Failed",logger.addScreenCapture(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+"/SaveSKUBillDetails."+timestamp()+".png")); 
			}

			report.endTest(logger);
			report.flush(); 
		}
		driver.close();
	}	
	 
	@Test(priority = 3)
		public void TierRollback_to_Default() throws BiffException, InterruptedException, IOException, RowsExceededException, WriteException {

			openbrowser(Dynamicbrowser);
			ProgramLogin();
			//Skip stores
			driver.findElement(By.id("ctl00_ContentPlaceHolder1_ucStorePopup_a2")).click();
			thread();
			//Clicking On report 
			driver.findElement(By.xpath("//*[@id='ctl00_rptParentModule_ctl05_ancChildRepeater']")).click();
			thread();
			scrolldown(300);
			//Clicking On Tier report 

			driver.findElement(By.xpath("//*[@id='ctl00_rptParentModule_ctl05_rptChild_ctl15_ancModuleName']")).click();
			//Selecting Start Date
			driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtStartDate")).sendKeys(timed);
			System.err.println("Entered From Date");
			//Selecting END Date
			thread();
			driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtEndDate")).sendKeys(timed);
			System.err.println("Entered To Date");
			f = new File(Reuse);
			wb = Workbook.getWorkbook(f);
			s1 = wb.getSheet(0);
			driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtEasyId']")).sendKeys(s1.getCell(1,1).getContents());
			// Selecting Tier
			thread();
			driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_selTier']")).click();
			driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_chkSelectAllTiers']")).click();

			// Selecting Store
			thread();
			driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlStore']")).click(); 
			driver.findElement(By.xpath( "//*[@id='ctl00_ContentPlaceHolder1_chkSelectAllStore']")).click();

			//Selecting Changes Tier
			thread();
			driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlTierChange']/option[5]")).click();
			thread();
			driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lbtnSearch']")).click();
			CommonUtils.Thread_Sleep(8);
			  List<WebElement> AllTier= driver.findElements(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_divMemberReport']/table/tbody/tr"));
		     System.out.println("List of all Tier :" +AllTier.size());
			  thread();
	       for(int i=1;i<=AllTier.size();i++) {
	      	String Tier_Values = driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_divMemberReport']/table/tbody/tr["+i+"]/td[3]")).getText();
	      	System.out.println("Tier Values:"+Tier_Values);
	         }
	       driver.close();
	       }
	   

}
