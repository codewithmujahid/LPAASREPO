package DailyScriptsAPIs_Lpaas;

import java.io.File;
import java.io.IOException;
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
import jxl.Workbook;
import jxl.read.biff.BiffException;

public class EasyPointRefund extends CommonUtils{
	public String data=path+"EasyPointRefund.xls";
	public String MasterData=path+"MasterData.xls";
	public String Reuse=path+"Reuse.xls";
	public ExtentReports report=new ExtentReports("ExtentReports/"+programcode+"/EasyPointRefund.html");
	public ExtentTest logger =report.startTest("EasyPointRefund");
  @Test
  public void EasyPointRefund1() throws IOException, BiffException, InterruptedException {
	  f=new File(data);
	  wb = Workbook.getWorkbook(f);
	  s=wb.getSheet(0);
	  openbrowser(Dynamicbrowser);
	  for (int i = 1; i < s.getRows(); i++) {
	  driver.get(APIURL);
	  Select dropdown= new Select(driver.findElement(By.xpath("//*[@id='ddlSelectMethods']")));
	  dropdown.selectByVisibleText("EasyPointRefund");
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
	  a.sendKeys(Keys.ENTER,"<EasyId>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(4,i).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</EasyId>").build().perform();
	  f=new File(Reuse);
	  wb = Workbook.getWorkbook(f);
	  s=wb.getSheet(0);
	  a.sendKeys(Keys.ENTER,"<TransactionCode>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(0,i).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</TransactionCode>").build().perform();
	  f=new File(data);
	  wb = Workbook.getWorkbook(f);
	  s=wb.getSheet(0);
	  a.sendKeys(Keys.ENTER,"<TransactionDate>").build().perform();
	  a.sendKeys(Keys.INSERT,time).build().perform();
	  a.sendKeys(Keys.INSERT,"</TransactionDate>").build().perform();
	  a.sendKeys(Keys.ENTER,"<TransactionDetailsCount>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(3,i).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</TransactionDetailsCount>").build().perform();
	  a.sendKeys(Keys.ENTER,"<RefundDate>").build().perform();
	  a.sendKeys(Keys.INSERT,time).build().perform();
	  a.sendKeys(Keys.INSERT,"</RefundDate>").build().perform();
	  a.sendKeys(Keys.ENTER,"<RefundTransactionId>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(5,i).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</RefundTransactionId>").build().perform();
	  a.sendKeys(Keys.ENTER,"<RefundAmount>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(6,i).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</RefundAmount>").build().perform();
	  a.sendKeys(Keys.ENTER,"<RefundEasyPoints>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(7,i).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</RefundEasyPoints>").build().perform();
	  a.sendKeys(Keys.ENTER,"<TransactionDescription>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(8,i).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</TransactionDescription>").build().perform();
	  a.sendKeys(Keys.ENTER,"</Request>").build().perform();
	  driver.findElement(By.xpath("//*[@id='btnSubmit']")).click();
	   
	  File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	  FileUtils.copyFile(src, new File(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+"/EasyPointRefund."+timestamp()+".png"));
	  String JSONresponse=driver.findElement(By.xpath("//*[@id='txtResponse']")).getText();
		System.out.println(JSONresponse);
		System.out.println("EasyPointRefund Api ");
	  if(JSONresponse.contains("PointsRolledBack")){
			    System.out.println("Pass");
		    	logger.log(LogStatus.PASS,"Response is Success",logger.addScreenCapture(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+"/EasyPointRefund."+timestamp()+".png")); 
	  }
	  else{
			    System.out.println("Fail");
		    	logger.log(LogStatus.FAIL ,"Failed",logger.addScreenCapture(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+"/EasyPointRefund."+timestamp()+".png")); 
	  } 
		  report.endTest(logger);
		  report.flush();
    }	  
	  driver.close();
	  }
  }