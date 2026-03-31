package DailyScriptsAPIs_Lpaas;

import java.io.File;
import java.io.IOException;
import java.io.StringReader;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.apache.commons.io.FileUtils;
import org.json.JSONException;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeMethod;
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

public class IssueCoupon01 extends CommonUtils{
	public String data=path+"IssueCouponXMLdata.xls";
	public String MasterData=path+"MasterData.xls";
	public String Reuse=path+"Reuse.xls";
	public ExtentReports report=new ExtentReports("ExtentReports/LpaasApis/IssueCoupon01.html");
	public ExtentTest logger =report.startTest("IssueCoupon");
  @Test
  public void f() {
  }

  @BeforeMethod
  public void beforeMethod() throws BiffException, IOException, JSONException, InterruptedException, ParserConfigurationException, SAXException {
	  f=new File(data);
	  wb = Workbook.getWorkbook(f);
	  s=wb.getSheet(0);
	  openbrowser(Dynamicbrowser);
	  for (int i = 1; i < s.getRows(); i++) {
	  driver.get(APIURL);
	  Select dropdown= new Select(driver.findElement(By.xpath("//*[@id='ddlSelectMethods']")));
	  dropdown.selectByVisibleText("IssueCoupon");
	  Actions a=new Actions(driver);
	  a.sendKeys(Keys.TAB,"<Request>").build().perform();
	  a.sendKeys(Keys.ENTER,"<MemberID>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(0,i).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</MemberID>").build().perform();
	  a.sendKeys(Keys.ENTER,"<Date>").build().perform();
	  a.sendKeys(Keys.INSERT,time).build().perform();
	  a.sendKeys(Keys.INSERT,"</Date>").build().perform();
	  a.sendKeys(Keys.ENTER,"<CouponOfferCode>").build().perform();
	  a.sendKeys(Keys.INSERT,CouponOffer).build().perform();
	  a.sendKeys(Keys.INSERT,"</CouponOfferCode>").build().perform();
      a.sendKeys(Keys.ENTER,"<ThirdParty>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(4,i).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</ThirdParty>").build().perform();
	  a.sendKeys(Keys.ENTER,"<SegmentCode>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(5,i).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</SegmentCode>").build().perform();
	  a.sendKeys(Keys.ENTER,"<TierCode>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(6,i).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</TierCode>").build().perform();
	  a.sendKeys(Keys.ENTER,"<CategoryCode>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(7,i).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</CategoryCode>").build().perform();
	  //Reading data from MasterDta Excel
	  f=new File(MasterData);
	  wb = Workbook.getWorkbook(f);
	  s=wb.getSheet(0);
	  a.sendKeys(Keys.ENTER,"<SecurityToken>").build().perform();
	   a.sendKeys(Keys.INSERT,s.getCell(1,1).getContents()).build().perform();
	   a.sendKeys(Keys.INSERT,"</SecurityToken>").build().perform();
	   a.sendKeys(Keys.ENTER,"<CountryCode>").build().perform();
	   a.sendKeys(Keys.INSERT,s.getCell(3,1).getContents()).build().perform();
	   a.sendKeys(Keys.INSERT,"</CountryCode>").build().perform();
	   a.sendKeys(Keys.ENTER,"<UserName>").build().perform();
	   a.sendKeys(Keys.INSERT,s.getCell(0,1).getContents()).build().perform();
	   a.sendKeys(Keys.INSERT,"</UserName>").build().perform();
	   a.sendKeys(Keys.ENTER,"<StoreCode>").build().perform();
	   a.sendKeys(Keys.INSERT,s.getCell(2,1).getContents()).build().perform();
	   a.sendKeys(Keys.INSERT,"</StoreCode>").build().perform();
	  //Reading data from IssueCoupon Excel
	  f=new File(data);
	  wb = Workbook.getWorkbook(f);
	  s=wb.getSheet(0); 
	  a.sendKeys(Keys.ENTER,"<Communicate>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(10,i).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</Communicate>").build().perform();
	  a.sendKeys(Keys.ENTER,"<TotalPaidAmount>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(11,i).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</TotalPaidAmount>").build().perform();
	  a.sendKeys(Keys.ENTER,"<TransactionId>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(12,i).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</TransactionId>").build().perform();
	  a.sendKeys(Keys.ENTER,"<OfferTransactionID>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(13,i).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</OfferTransactionID>").build().perform();
	  a.sendKeys(Keys.ENTER,"<OfferCode>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(14,i).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</OfferCode>").build().perform();
	  a.sendKeys(Keys.ENTER,"</Request>").build().perform();
	  driver.findElement(By.xpath("//*[@id='btnSubmit']")).click();
	  
	  File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	  FileUtils.copyFile(src, new File(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+"/IssueCoupon01."+timestamp()+".png"));
	  String JSONresponse=driver.findElement(By.xpath("//*[@id='txtResponse']")).getText();
	  System.out.println(JSONresponse);
	  System.out.println("IssueCoupon Api");
	  DocumentBuilder builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
	  InputSource sr = new InputSource();
	  sr.setCharacterStream(new StringReader(JSONresponse));
	  org.w3c.dom.Document doc = builder.parse(sr);
//	  String msg = doc.getElementsByTagName("ReturnMessage").item(1).getTextContent();
//	  System.out.println(msg);
		//  JSONObject jsonObj = new JSONObject(JSONresponse);
	  
		  try {
			  String msg = doc.getElementsByTagName("CouponCode").item(0).getTextContent();
			  System.out.println(msg);
//              String CouponCode = JSONresponse.substring("CouponCode");
//              System.out.println(CouponCode);
              
                  File f=new File(Reuse);
                  Workbook wb=Workbook.getWorkbook(f);
         
                  WritableWorkbook wbb1=Workbook.createWorkbook(f,wb);
                  WritableSheet ws1=wbb1.getSheet(0);
                  Label result=new Label(1,i,msg); 
                  ws1.addCell(result);
                  wbb1.write();
                  wbb1.close();
         } catch (Exception e) {
            // TODO: handle exception
            }
                /*String JSONtag = jsonObj.getString("ReturnMessage");
		        System.out.println(JSONtag);*/
		  if(JSONresponse.contains("Success")){
	 		  System.out.println("Pass");
		    	logger.log(LogStatus.PASS,"Response is Success",logger.addScreenCapture(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+"/IssueCoupon01."+timestamp()+".png")); 
		  }else{
			  System.out.println("Fail");
		    	 logger.log(LogStatus.FAIL ,"Failed",logger.addScreenCapture(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+"/IssueCoupon01."+timestamp()+".png")); 
		  }
		  report.endTest(logger);
			report.flush();
    }
	driver.close();
  }	
}