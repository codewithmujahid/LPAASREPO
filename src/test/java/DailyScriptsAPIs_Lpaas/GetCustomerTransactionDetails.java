package DailyScriptsAPIs_Lpaas;

import java.io.File;
import java.io.IOException;
import org.apache.commons.io.FileUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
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

public class GetCustomerTransactionDetails extends CommonUtils{
	public String data=path+"GetCustomerTransactionDetails.xls";
	public String MasterData=path+"MasterData.xls";
	public ExtentReports report=new ExtentReports("ExtentReports/"+programcode+"/GetCustomerTransactionDetails.html");
	public ExtentTest logger =report.startTest("GetCustomerTransactionDetails");
	@Test
	 public void GetCustomerTransactionDetails1() throws IOException, BiffException, JSONException, InterruptedException {
		  f=new File(data);
		  wb = Workbook.getWorkbook(f);
		  s=wb.getSheet(0);
		  openbrowser(Dynamicbrowser);
		  for (int i = 1; i < s.getRows(); i++) {
		  driver.get(APIURL);
		  Select dropdown= new Select(driver.findElement(By.xpath("//*[@id='ddlSelectMethods']")));
		  dropdown.selectByVisibleText("GetCustomerTransactionDetails");
		  Actions a=new Actions(driver);
		  f=new File(data);
		  wb = Workbook.getWorkbook(f);
		  s=wb.getSheet(0);
		  a.sendKeys(Keys.TAB,"<Request>").build().perform();
		  f=new File(MasterData);
		  wb = Workbook.getWorkbook(f);
		  s=wb.getSheet(0);
		  a.sendKeys(Keys.ENTER,"<SecurityToken>").build().perform();
		  a.sendKeys(Keys.INSERT,s.getCell(1,1).getContents()).build().perform();
		  a.sendKeys(Keys.INSERT,"</SecurityToken>").build().perform();
		  a.sendKeys(Keys.ENTER,"<EasyId>").build().perform();
		  a.sendKeys(Keys.INSERT,s.getCell(4,i).getContents()).build().perform();
		  a.sendKeys(Keys.INSERT,"</EasyId>").build().perform();
		  f=new File(data);
		  wb = Workbook.getWorkbook(f);
		  s=wb.getSheet(0);
		  a.sendKeys(Keys.ENTER,"<TransactionTypeId>").build().perform();
		  a.sendKeys(Keys.INSERT,s.getCell(0,i).getContents()).build().perform();
		  a.sendKeys(Keys.INSERT,"</TransactionTypeId>").build().perform();
		  a.sendKeys(Keys.ENTER,"<TransactionDetailsCount>").build().perform();
		  a.sendKeys(Keys.INSERT,s.getCell(1,i).getContents()).build().perform();
		  a.sendKeys(Keys.INSERT,"</TransactionDetailsCount>").build().perform();
		  a.sendKeys(Keys.ENTER,"<PageSize>").build().perform();
		  a.sendKeys(Keys.INSERT,s.getCell(2,i).getContents()).build().perform();
		  a.sendKeys(Keys.INSERT,"</PageSize>").build().perform();
		  a.sendKeys(Keys.ENTER,"<PageNumber>").build().perform();
		  a.sendKeys(Keys.INSERT,s.getCell(3,i).getContents()).build().perform();
		  a.sendKeys(Keys.INSERT,"</PageNumber>").build().perform();
		  a.sendKeys(Keys.ENTER,"<StartDate>").build().perform();
		  a.sendKeys(Keys.INSERT,s.getCell(4,i).getContents()).build().perform();
		  a.sendKeys(Keys.INSERT,"</StartDate>").build().perform();
		  a.sendKeys(Keys.ENTER,"<EndDate>").build().perform();
		  a.sendKeys(Keys.INSERT,time).build().perform();
		  a.sendKeys(Keys.INSERT,"</EndDate>").build().perform();
		  a.sendKeys(Keys.ENTER,"<BillNo>").build().perform();
		  a.sendKeys(Keys.INSERT,s.getCell(6,i).getContents()).build().perform();
		  a.sendKeys(Keys.INSERT,"</BillNo>").build().perform();
		  a.sendKeys(Keys.ENTER,"<CountryCode>").build().perform();
		  a.sendKeys(Keys.INSERT,s.getCell(8,i).getContents()).build().perform();
		  a.sendKeys(Keys.INSERT,"</CountryCode>").build().perform();
		  a.sendKeys(Keys.ENTER,"<Wallet>").build().perform();
		  a.sendKeys(Keys.INSERT,s.getCell(7,i).getContents()).build().perform();		
		  a.sendKeys(Keys.INSERT,"</Wallet>").build().perform();
		  a.sendKeys(Keys.ENTER,"</Request>").build().perform();
		  driver.findElement(By.xpath("//*[@id='btnSubmit']")).click();
		  File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		  FileUtils.copyFile(src, new File(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+"/GetCustomerTransactionDetails."+timestamp()+".png"));
		  String JSONresponse=driver.findElement(By.xpath("//*[@id='txtResponse']")).getText();
		  System.out.println(JSONresponse);
		  System.out.println("GetCustomerTransactionDetails Api ");
		  if(JSONresponse.contains("CountryCode is mandatory, In multiple countries are exist in the program")){
			    System.out.println("Fail");
		    	logger.log(LogStatus.FAIL ,"Failed",logger.addScreenCapture(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+"/GetCustomerTransactionDetails."+timestamp()+".png")); 
	       }  else  {
//		   JSONObject jsonObj = new JSONObject(JSONresponse);
//		   System.out.println(jsonObj);
//		   JSONArray arr = jsonObj.getJSONArray("MemberTransactionResponseListDTO");
// 		   for(int i1 = 0; i1 < arr.length(); i1++) {
// 			  Object Obj =	arr.getJSONObject(i1).get("ExpiryDate");
// 			  String ReturnMessage = Obj.toString();
//			  System.out.println(ReturnMessage);
// 			     System.out.println("Pass");
			     logger.log(LogStatus.PASS,"Response is Success",logger.addScreenCapture(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+"/GetCustomerTransactionDetails."+timestamp()+".png")); 
// 		   }
	       }
			  report.endTest(logger);
			  report.flush();
			driver.close();
 		   }  
	
	}
}
