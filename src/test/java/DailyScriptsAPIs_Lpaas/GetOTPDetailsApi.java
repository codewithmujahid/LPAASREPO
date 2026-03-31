package DailyScriptsAPIs_Lpaas;

import java.io.File;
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

public class GetOTPDetailsApi extends CommonUtils{
	public String data=path+"GetOTPDetailsXMLdata.xls";
	public String MasterData=path+"MasterData.xls";
	public String Reuse=path+"Reuse.xls";
	public ExtentReports report=new ExtentReports("ExtentReports/"+programcode+"/GetOTPDetails.html");
	public ExtentTest logger =report.startTest("GetOTPDetails");
  @Test
  public void f() throws Exception {
	  f=new File(data);
	  wb = Workbook.getWorkbook(f);
	  s=wb.getSheet(0);
      openbrowser(Dynamicbrowser);
	  for (int i = 1; i < s.getRows(); i++) {
	  driver.get(APIURL);
	  Select dropdown= new Select(driver.findElement(By.xpath("//*[@id='ddlSelectMethods']")));
	  dropdown.selectByVisibleText("GetOTPDetails");
	  Actions a=new Actions(driver);
      a.sendKeys(Keys.TAB, "<Request>").build().perform();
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
		a.sendKeys(Keys.ENTER,"<MobileNo>").build().perform();
		a.sendKeys(Keys.INSERT,s.getCell(4,i).getContents()).build().perform();
		a.sendKeys(Keys.INSERT,"</MobileNo>").build().perform();
       //Reading data from GenerateRefferalCode Excel 
	   f=new File(data);
	   wb = Workbook.getWorkbook(f);
	   s=wb.getSheet(0);
	   a.sendKeys(Keys.ENTER,"<Date>").build().perform();
	   a.sendKeys(Keys.INSERT,time).build().perform();
	   a.sendKeys(Keys.INSERT,"</Date>").build().perform();
	   a.sendKeys(Keys.ENTER,"<Type>").build().perform();
	   a.sendKeys(Keys.INSERT,s.getCell(5,i).getContents()).build().perform();
	   a.sendKeys(Keys.INSERT,"</Type>").build().perform();
	   a.sendKeys(Keys.ENTER,"</Request>").build().perform();
	   driver.findElement(By.xpath("//*[@id='btnSubmit']")).click();
	   File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		  FileUtils.copyFile(src, new File(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+"/GetOTPDetails."+timestamp()+".png"));
		  String XMLresponse=driver.findElement(By.xpath("//*[@id='txtResponse']")).getText();
		  System.out.println(XMLresponse);
		  System.out.println("GetOTPDetails Api ");
		  if(XMLresponse.contains("Success")){
			  System.out.println("Pass");
		    	logger.log(LogStatus.PASS,"Response is Success",logger.addScreenCapture(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+"/GetOTPDetails."+timestamp()+".png")); 
		  }else{
			  System.out.println("Fail");
		    	 logger.log(LogStatus.FAIL ,"Failed",logger.addScreenCapture(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+"/GetOTPDetails."+timestamp()+".png")); 
		  }
		  report.endTest(logger);
			report.flush();
  }
	 driver.close();
  }
  }