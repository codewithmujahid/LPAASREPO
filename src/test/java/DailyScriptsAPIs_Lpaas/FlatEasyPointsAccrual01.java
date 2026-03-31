package DailyScriptsAPIs_Lpaas;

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

public class FlatEasyPointsAccrual01 extends CommonUtils{
	public String data=path+"FlatEasyPointsAccrualXMLdata.xls";
	public String MasterData=path+"MasterData.xls";
	public ExtentReports report=new ExtentReports("ExtentReports/"+programcode+"/FlatEasyPointsAccrual01.html");
	public ExtentTest logger =report.startTest("FlatEasyPointsAccrual");
  @Test
  public void beforeMethod() throws IOException, BiffException, InterruptedException {
	  f=new File(data);
	  wb = Workbook.getWorkbook(f);
	  s=wb.getSheet(0);
	  openbrowser(Dynamicbrowser);
	  for (int i = 1; i < s.getRows(); i++) {
	  driver.get(APIURL);
	  Select dropdown= new Select(driver.findElement(By.xpath("//*[@id='ddlSelectMethods']")));
	  dropdown.selectByVisibleText("FlatEasyPointsAccrual");
	  Actions a=new Actions(driver);
	  a.sendKeys(Keys.TAB,"<Request>").build().perform();
	  //Reading data from MasterData Excel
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
	  //Reading data from FlatEsayPointsAccrual Excel
	  f=new File(data);
	  wb = Workbook.getWorkbook(f);
	  s=wb.getSheet(0); 
	  a.sendKeys(Keys.ENTER,"<TransactionDescription>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(4,i).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</TransactionDescription>").build().perform();
	  a.sendKeys(Keys.ENTER,"<EasyPoints>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(5,i).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</EasyPoints>").build().perform();
	  a.sendKeys(Keys.ENTER,"<Amount>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(6,i).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</Amount>").build().perform();
	  a.sendKeys(Keys.ENTER,"<LapseEndDate>").build().perform();
	  a.sendKeys(Keys.INSERT,"</LapseEndDate>").build().perform();
	  a.sendKeys(Keys.ENTER,"</Request>").build().perform();
	  driver.findElement(By.xpath("//*[@id='btnSubmit']")).click();
	  
	  File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	  FileUtils.copyFile(src, new File(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+"/FlatEasyPointsAccrual01."+timestamp()+".png"));
	  String JSONresponse=driver.findElement(By.xpath("//*[@id='txtResponse']")).getText();
	  System.out.println(JSONresponse);
	  System.out.println("FlatEasyPointsAccrual Api ");
		  /*JSONObject jsonObj = new JSONObject(JSONresponse);
		  String JSONtag = jsonObj.getString("ReturnMessage");
		  System.out.printlnimport org.json.JSONObject;
          (JSONtag);*/
	  
	  if(JSONresponse.contains("Success")){
			  System.out.println("Pass");
		    	logger.log(LogStatus.PASS,"Response is Success",logger.addScreenCapture(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+"/FlatEasyPointsAccrual01."+timestamp()+".png")); 
	  }else{
			  System.out.println("Fail");
		    	 logger.log(LogStatus.FAIL ,"Failed",logger.addScreenCapture(Excels.Screenshots+"/"+programcode+"/"+"/FlatEasyPointsAccrual01."+timestamp()+".png")); 
	  }
		  report.endTest(logger);
			report.flush();
    }
	  driver.close();
  }
  
}
