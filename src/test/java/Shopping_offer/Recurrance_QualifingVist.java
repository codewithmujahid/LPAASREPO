package Shopping_offer;

import java.io.File;
import java.io.IOException;
import java.io.StringReader;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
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
import jxl.Workbook;
import jxl.read.biff.BiffException;
import jxl.write.Label;
import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;
import jxl.write.WriteException;
import jxl.write.biff.RowsExceededException;

public class Recurrance_QualifingVist {


	//  before execute this script make Sure Shopping offer recurrance service execute on every 2 mins & recurrance offer is publish  with below confuguration 
	//  Recurrance-Yes 
	//  spend -2000
	//  Shopping Offer Name- RQualify
	//  Store- StoreX4
	// Script Will take some time for execution
	// Customer Will Get the 3 Times Bonus
	//Bonus -520
	public class SaveSKUBillDetails extends CommonUtils{
		public String data=path+"ShoppingOffer_QualifingVists.xls";
		public String MasterData=path+"MasterData.xls";
		public ExtentReports report=new ExtentReports("ExtentReports/"+programcode+"/SaveSKUBillDetails.html");
		public ExtentTest logger =report.startTest("SaveSKUBillDetails");
		public String s5 = "9" + RandomStringUtils.randomNumeric(9);
		public String Reuse = path + "\\Reuse.xls";
		//public String s6 = "5" + RandomStringUtils.randomNumeric(5);
		@Test
		public void SaveSKUBillDetail() throws BiffException, IOException, ParserConfigurationException, SAXException, InterruptedException, RowsExceededException, WriteException {
			f=new File(data);
			wb = Workbook.getWorkbook(f);
			s=wb.getSheet(0);
			openbrowser(Dynamicbrowser);
			for (int i = 1; i < s.getRows(); i++){
				// for(int j=0; j<2; j++) {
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
		//	    a.sendKeys(Keys.ENTER,"<StoreCode>").build().perform();
		//      a.sendKeys(Keys.INSERT,s.getCell(2,1).getContents()).build().perform();
		// 	    a.sendKeys(Keys.INSERT,"</StoreCode>").build().perform();
				a.sendKeys(Keys.ENTER,"<CountryCode>").build().perform();
				a.sendKeys(Keys.INSERT,s.getCell(3,1).getContents()).build().perform();
				a.sendKeys(Keys.INSERT,"</CountryCode>").build().perform();
				a.sendKeys(Keys.ENTER,"<EasyId>").build().perform();
				a.sendKeys(Keys.INSERT,s5).build().perform();
				a.sendKeys(Keys.INSERT,"</EasyId>").build().perform();
				f=new File(data);
				wb = Workbook.getWorkbook(f);
				s=wb.getSheet(0);

				a.sendKeys(Keys.ENTER,"<TransactionDate>").build().perform();
				a.sendKeys(Keys.INSERT,time).build().perform();
				a.sendKeys(Keys.INSERT,"</TransactionDate>").build().perform();
				a.sendKeys(Keys.ENTER,"<StoreCode>").build().perform();
				a.sendKeys(Keys.INSERT,s.getCell(1,i).getContents()).build().perform();
				a.sendKeys(Keys.INSERT,"</StoreCode>").build().perform();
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
				a.sendKeys(Keys.ENTER,"<PaymentMode>").build().perform();
				a.sendKeys(Keys.ENTER,"<TenderItem>").build().perform();
				a.sendKeys(Keys.ENTER,"<TenderCode>").build().perform();
				a.sendKeys(Keys.INSERT,s.getCell(25,i).getContents()).build().perform();
				a.sendKeys(Keys.INSERT,"</TenderCode>").build().perform();
				a.sendKeys(Keys.ENTER,"<TenderID>").build().perform();
				a.sendKeys(Keys.INSERT,s.getCell(26,i).getContents()).build().perform();
				a.sendKeys(Keys.INSERT,"</TenderID>").build().perform();
				a.sendKeys(Keys.ENTER,"<TenderValue>").build().perform();
				a.sendKeys(Keys.INSERT,s.getCell(27,i).getContents()).build().perform();
				a.sendKeys(Keys.INSERT,"</TenderValue>").build().perform();
				a.sendKeys(Keys.ENTER,"</TenderItem>").build().perform(); 
				a.sendKeys(Keys.ENTER,"</PaymentMode>").build().perform();       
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
				System.out.println(s5);

				try {
					String BillNum = String.valueOf(BillNo);
					System.out.println(BillNo);
					File f1 = new File(data);
					Workbook wb1 = Workbook.getWorkbook(f1);
					WritableWorkbook wbb1 = Workbook.createWorkbook(f1, wb1);
					WritableSheet ws1 = wbb1.getSheet(0);
					Label result = new Label(3, i, BillNo);
					ws1.addCell(result);
					wbb1.write();
					wbb1.close();
				} catch (Exception e) {
					// TODO: handle exception
				}	
				
//					String Requestid = RequestID.getString("RequestID");
//					System.out.println(Requestid);
					File f1 = new File(Reuse);
					Workbook wb1 = Workbook.getWorkbook(f1);
					WritableWorkbook wbb1 = Workbook.createWorkbook(f1, wb1);
					WritableSheet ws1 = wbb1.getSheet(0);
					Label result = new Label(6, 1,s5);
					ws1.addCell(result);
					wbb1.write();
					wbb1.close();
				

				if(msg.contains("Success")){
					System.out.println("Pass");
					logger.log(LogStatus.PASS,"Response is Success",logger.addScreenCapture(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+"/SaveSKUBillDetails."+timestamp()+".png")); 
				}else{
					System.out.println("Fail");
					logger.log(LogStatus.FAIL ,"Failed",logger.addScreenCapture(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+"/SaveSKUBillDetails."+timestamp()+".png")); 
				}
				CommonUtils.Thread_Sleep(20);
				report.endTest(logger);
				report.flush();
				
			}
			
			driver.close();
		}	
	
		

//
//   @Test(priority=2)
//   public void Checkingshoppingoffer_Bonus () throws InterruptedException, BiffException, IOException{
//	
//	
//	
//	ProgramLogin_AdminPannel(); 
//	driver.findElement(By.id("ctl00_ContentPlaceHolder1_ucStorePopup_a2")).click();
//	thread();
//	//click on ProgramSettings tab
//	driver.findElement(By.xpath("//*[@id='ctl00_rptParentModule_ctl07_ancChildRepeater']")).click();
//	thread();
//	scrollIntoView(driver.findElement(By.xpath("//*[@title='Transactions']")));
//	Thread.sleep(30000);
//	driver.findElement(By.xpath("//*[@title='Transactions']")).click();
//	Thread.sleep(30000);
//	Select dropdown = new Select(driver.findElement(By.xpath("//*[@name='ctl00$ContentPlaceHolder1$ddlDateType']")));
//  thread();
//  dropdown.selectByVisibleText("Transaction Date");
//  Thread.sleep(60000);
//	driver.findElement(By.xpath("//*[@name='ctl00$ContentPlaceHolder1$txtStartDate']")).sendKeys(timed);
//	thread();
//	driver.findElement(By.xpath("//*[@name='ctl00$ContentPlaceHolder1$txtEasyId']")).sendKeys(s5);
//		
//	for(int i=1;i<=1;i++) {
//	
//	driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lbtnSearch']")).click(); 
//	driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_divTransactions']/div/table/tbody/tr[2]/td[91]"));
//	 	
  // }
		
	}
	
}




