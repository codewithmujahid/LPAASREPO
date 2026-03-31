package SpamingRule;

import java.io.File;
import java.io.IOException;
import jxl.Workbook;
import jxl.read.biff.BiffException;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;
import com.lpaas.utils.CommonUtils;
import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

import Excels.Excels;

public class ResendOTP01 extends CommonUtils {
	public String data=path+"Spamming_Rule//ResendOTPXMLdata.xls";
	public String MasterData=path+"Spamming_Rule//MasterData.xls";
	public String Reuse=path+"Spamming_Rule//Reuse.xls";
	public ExtentReports report=new ExtentReports("ExtentReports/"+programcode+"/ResendOTP01.html");
	public ExtentTest logger =report.startTest("ReSendOTP");
  @Test
  public void beforeMethod() throws BiffException, IOException, InterruptedException {
	  f=new File(data);
	  wb = Workbook.getWorkbook(f);
	  s=wb.getSheet(0);
	  openbrowser(Dynamicbrowser); 
	  for (int i = 1; i < s.getRows(); i++) { 
		  for (int j = 1; j <=3; j++){
	  driver.get(APIURL);
	  Select dropdown= new Select(driver.findElement(By.xpath("//*[@id='ddlSelectMethods']")));
	  dropdown.selectByVisibleText("ReSendOTP");
	  Actions a=new Actions(driver);
	  a.sendKeys(Keys.TAB, "<Request>").build().perform();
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
	  //Takes TransactionCode from Reuse file
	  f=new File(Reuse);
	  wb=Workbook.getWorkbook(f);
	  s=wb.getSheet(0);
	  a.sendKeys(Keys.ENTER,"<TransactionCode>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(0,i).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</TransactionCode>").build().perform();
	  //Takes data from ReSendOTP file
	  f=new File(data);
      wb = Workbook.getWorkbook(f);
      s=wb.getSheet(0); 	 
      a.sendKeys(Keys.ENTER,"<BillDate>").build().perform();
	  a.sendKeys(Keys.INSERT,time).build().perform();
	  a.sendKeys(Keys.INSERT,"</BillDate>").build().perform();
	  a.sendKeys(Keys.ENTER,"</Request>").build().perform();
	  driver.findElement(By.xpath("//*[@id='btnSubmit']")).click();
	  File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	  FileUtils.copyFile(src, new File(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+"/ResendOTP01."+timestamp()+".png"));
	  String XMLresponse=driver.findElement(By.xpath("//*[@id='txtResponse']")).getText();
	  System.out.println(XMLresponse);
	  System.out.println("ReSendOTP Api");
		  /*JSONObject jsonObj = new JSONObject(JSONresponse);
		  String JSONtag = jsonObj.getString("ReturnMessage");
		  System.out.println(JSONtag);*/
		  if(XMLresponse.contains("Success")||XMLresponse.contains("Threshold has been met for this action")){
			  System.out.println("Pass");
		    	logger.log(LogStatus.PASS,"Response is Success",logger.addScreenCapture(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+"/ResendOTP01."+timestamp()+".png")); 
		  }else{
			  System.out.println("Fail");
		    	 logger.log(LogStatus.FAIL ,"Failed",logger.addScreenCapture(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+"/ResendOTP01."+timestamp()+".png")); 
		  }
		  report.endTest(logger);
			report.flush();
    }
	  }
	 driver.close();
  }	
}