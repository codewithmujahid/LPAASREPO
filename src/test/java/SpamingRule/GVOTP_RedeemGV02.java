package SpamingRule;

import java.io.File;
import java.io.IOException;
import java.io.StringReader;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import jxl.Sheet;
import jxl.Workbook;
import jxl.read.biff.BiffException;
import jxl.write.Label;
import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;
import org.apache.commons.io.FileUtils;
import org.json.JSONException;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;
import org.xml.sax.InputSource;
import org.testng.annotations.BeforeMethod;
import com.lpaas.utils.CommonUtils;
import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

import Excels.Excels;

public class GVOTP_RedeemGV02 extends CommonUtils{
	public String data=path+"Spamming_Rule\\RedeemGVXMLdata.xls";
	public String MasterData=path+"Spamming_Rule\\MasterData.xls";
	public String Reuse=path+"Spamming_Rule\\Reuse.xls";
	public ExtentReports report=new ExtentReports("ExtentReports/LpaasApis/RedeemGV02.html");
	public ExtentTest logger =report.startTest("RedeemGV");
  @Test
  public void f() {
  }
  @BeforeMethod
  public void beforeMethod() throws IOException, BiffException, JSONException, Exception, ParserConfigurationException {
	  f=new File(data);
	  wb = Workbook.getWorkbook(f);
	  s=wb.getSheet(0);
	  openbrowser(Dynamicbrowser);
	  for (int i = 1; i < s.getRows(); i++) {
	  driver.get(APIURL);
	  Select dropdown= new Select(driver.findElement(By.xpath("//*[@id='ddlSelectMethods']")));
	  dropdown.selectByVisibleText("RedeemGV");
	  Actions a=new Actions(driver);
	  a.sendKeys(Keys.TAB,"<Request>>").build().perform();
//	  a.sendKeys(Keys.ENTER,"<Request>").build().perform();
//	  a.sendKeys(Keys.INSERT,"{").build().perform();	  
	  //Reading GV code from Reuse file
      File f=new File(Reuse);
      Workbook wb=Workbook.getWorkbook(f);
      Sheet s=wb.getSheet(0);
      a.sendKeys(Keys.ENTER,"<GVCode>").build().perform();
      a.sendKeys(Keys.INSERT,s.getCell(3,i).getContents()).build().perform();
      a.sendKeys(Keys.INSERT,"</GVCode>").build().perform();
      //Reading data from MasterData Excel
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
	   a.sendKeys(Keys.ENTER,"<MemberID>").build().perform();
	   a.sendKeys(Keys.INSERT,s.getCell(4,1).getContents()).build().perform();
	   a.sendKeys(Keys.INSERT,"</MemberID>").build().perform();
      //Reading data from RedeemGV Excel
      f=new File(data);
	  wb = Workbook.getWorkbook(f);
	  s=wb.getSheet(0);	
	  a.sendKeys(Keys.ENTER,"<Date>").build().perform();
	  a.sendKeys(Keys.INSERT,time).build().perform();
	  a.sendKeys(Keys.INSERT,"</Date>").build().perform();
	  a.sendKeys(Keys.ENTER,"<PIN>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(5,i).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</PIN>").build().perform();
	  a.sendKeys(Keys.ENTER,"<OTP>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(6,i).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</OTP>").build().perform();
	  a.sendKeys(Keys.ENTER,"<Amount>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(7,i).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</Amount>").build().perform();
	  a.sendKeys(Keys.ENTER,"</Request>").build().perform();
	  driver.findElement(By.xpath("//*[@id='btnSubmit']")).click();
	  
	  File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	  FileUtils.copyFile(src, new File(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+"/RedeemGV02."+timestamp()+".png"));
	  String JSONresponse=driver.findElement(By.xpath("//*[@id='txtResponse']")).getText();
	  System.out.println(JSONresponse);
	  System.out.println("RedeemGV 02 Api");
	  DocumentBuilder builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
	  InputSource sr = new InputSource();
	  sr.setCharacterStream(new StringReader(JSONresponse));
	  org.w3c.dom.Document doc = builder.parse(sr);
		 // JSONObject jsonObj = new JSONObject(JSONresponse);
		  try {
			  String Requestid = doc.getElementsByTagName("RequestID").item(0).getTextContent();
			  System.out.println(Requestid);
                  File f1=new File(Reuse);
                  Workbook wb1=Workbook.getWorkbook(f1);
     
                  WritableWorkbook wbb1=Workbook.createWorkbook(f1,wb1);
                  WritableSheet ws1=wbb1.getSheet(0);
                  Label result=new Label(4, i,Requestid ); 
                  ws1.addCell(result);
                  wbb1.write();
                  wbb1.close();
      } catch (Exception e) {
            // TODO: handle exception
      }
		 /* String JSONtag = jsonObj.getString("ReturnMessage");
		  System.out.println(JSONtag);*/
		  if(JSONresponse.contains("Success")){
			  System.out.println("Pass");
		    	logger.log(LogStatus.PASS,"Response is Success",logger.addScreenCapture(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+"/RedeemGV02."+timestamp()+".png")); 
		  }else{
			  System.out.println("Fail");
		    	 logger.log(LogStatus.FAIL ,"Failed",logger.addScreenCapture(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+"/RedeemGV02."+timestamp()+".png")); 
		  }
		  report.endTest(logger);
			report.flush();
  }
	driver.close();
 }
}
