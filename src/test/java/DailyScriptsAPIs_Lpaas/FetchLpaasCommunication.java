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

public class FetchLpaasCommunication extends CommonUtils{
	public String data=path+"FetchLpaasCommunicationXMLdata.xls";
	public String MasterData=path+"MasterData.xls";
	public ExtentReports report=new ExtentReports("ExtentReports/"+programcode+"/FetchLpaasCommunication.html");
	public ExtentTest logger =report.startTest("EasyPointsAccrualEOSS");
  @Test
  public void beforeMethod() throws BiffException, IOException, InterruptedException {
	  f=new File(data);
	  wb = Workbook.getWorkbook(f);
	  s=wb.getSheet(0);
	  openbrowser(Dynamicbrowser);
	  for (int i = 1; i < s.getRows(); i++) {
	  driver.get(APIURL);
	  driver.manage().window().maximize();
	  Select dropdown= new Select(driver.findElement(By.xpath("//*[@id='ddlSelectMethods']")));
	  dropdown.selectByVisibleText("FetchLpaasCommunication");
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
	  a.sendKeys(Keys.ENTER,"<MobileNumber>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(4,i).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</MobileNumber>").build().perform();
	  //Reading data from FetchLpaas Excel
	  f=new File(data);
	  wb = Workbook.getWorkbook(f);
	  s=wb.getSheet(0);
	  a.sendKeys(Keys.ENTER,"<RecordsPerPage>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(3,i).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</RecordsPerPage>").build().perform();
	  a.sendKeys(Keys.ENTER,"<PageNumber>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(4,i).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</PageNumber>").build().perform();
	  a.sendKeys(Keys.ENTER,"<StartDate>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(5,i).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</StartDate>").build().perform();
	  a.sendKeys(Keys.ENTER,"<EndDate>").build().perform();
	  a.sendKeys(Keys.INSERT,time).build().perform();
	  a.sendKeys(Keys.INSERT,"</EndDate>").build().perform();
	  a.sendKeys(Keys.ENTER,"<CommunicationType>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(6,i).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</CommunicationType>").build().perform();
	  a.sendKeys(Keys.ENTER,"<BrandCode>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(7,i).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</BrandCode>").build().perform();
	  a.sendKeys(Keys.ENTER,"</Request>").build().perform();
	  driver.findElement(By.xpath("//*[@id='btnSubmit']")).click();
	  File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	  FileUtils.copyFile(src, new File(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+"/FetchLpaasCommunication."+i+".png"));
	  String JSONresponse=driver.findElement(By.xpath("//*[@id='txtResponse']")).getText();
	  System.out.println(JSONresponse);
	  System.out.println("FetchlpaasCommunication Api ");
		  /*JSONObject jsonObj = new JSONObject(JSONresponse);
		  String JSONtag = jsonObj.getString("ReturnMessage");
		  System.out.println(JSONtag);*/
	 if(JSONresponse.contains("Success")){
			  System.out.println("Pass");
		    	logger.log(LogStatus.PASS,"Response is Success",logger.addScreenCapture(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+"/FetchLpaasCommunication."+timestamp()+".png")); 
	 }else{
			  System.out.println("Fail");
		    	 logger.log(LogStatus.FAIL ,"Failed",logger.addScreenCapture(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+"/FetchLpaasCommunication."+timestamp()+".png")); 
	 }
		  report.endTest(logger);
			report.flush();
	   
    }
	  driver.close();
  }
}
