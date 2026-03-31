package DailyScriptsAPIs_Lpaas;

import java.io.File;
import java.io.IOException;
import java.io.StringReader;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;
import org.xml.sax.InputSource;

import com.lpaas.utils.CommonUtils;
import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

import Excels.Excels;
import jxl.Sheet;
import jxl.Workbook;
import jxl.read.biff.BiffException;

public class UnBlockCoupon extends CommonUtils{
	public String MasterData=path+"MasterData.xls";
	public String Reuse=path+"Reuse.xls";
	public ExtentReports report=new ExtentReports("ExtentReports/"+programcode+"/UnBlockCoupon.html");
	public ExtentTest logger =report.startTest("UnBlockCoupon");
	
	@Test
	public void UnblockCoupon() throws BiffException, IOException, InterruptedException {
		
		      f=new File(MasterData);
		      wb = Workbook.getWorkbook(f);
		      s=wb.getSheet(0);
			  openbrowser(Dynamicbrowser);
	     	  for (int i= 1; i < s.getRows(); i++) {  
	          driver.get(APIURL);
	    	  Select dropdown= new Select(driver.findElement(By.xpath("//*[@id='ddlSelectMethods']")));
	    	  dropdown.selectByVisibleText("UnBlockCoupon");
	    	  Actions a=new Actions(driver);
	    	  a.sendKeys(Keys.TAB,"<Request>").build().perform();
//	    	  a.sendKeys(Keys.INSERT,"{").build().perform();
	    	  //reading data from reuse file
	    	  File f=new File(Reuse);
	          Workbook wb=Workbook.getWorkbook(f);
	          Sheet s=wb.getSheet(0);	      
	          a.sendKeys(Keys.ENTER,"<CouponCode>").build().perform();
	          a.sendKeys(Keys.INSERT,s.getCell(1,i).getContents()).build().perform();
	          a.sendKeys(Keys.INSERT,"</CouponCode>").build().perform();
	          a.sendKeys(Keys.ENTER,"<RequestID>").build().perform();
	          a.sendKeys(Keys.INSERT,s.getCell(2,i).getContents()).build().perform();
	          a.sendKeys(Keys.INSERT,"</RequestID>").build().perform();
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
	   	      a.sendKeys(Keys.ENTER,"</Request>").build().perform();
		     // a.sendKeys(Keys.ENTER,"}").build().perform();
			  driver.findElement(By.xpath("//*[@id='btnSubmit']")).click();
			   
			  File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			  FileUtils.copyFile(src, new File(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+"/UnBlockCoupon."+timestamp()+".png"));
			  String JSONresponse=driver.findElement(By.xpath("//*[@id='txtResponse']")).getText();
			  System.out.println(JSONresponse);
			  System.out.println("UnBlockCoupon Api ");
			  
//			  DocumentBuilder builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
//			  InputSource sr = new InputSource();
//			  sr.setCharacterStream(new StringReader(JSONresponse));
//			  org.w3c.dom.Document doc = builder.parse(sr);

			  if(JSONresponse.contains("Success")){
				  System.out.println("Pass");
			    	logger.log(LogStatus.PASS,"Response is Success",logger.addScreenCapture(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+"/UnBlockCoupon."+timestamp()+".png")); 
 
			  }else{
				  System.out.println("Fail");
			    	logger.log(LogStatus.FAIL ,"Failed",logger.addScreenCapture(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+"/UnBlockCoupon."+timestamp()+".png")); 

			  }
			  report.endTest(logger);
			  report.flush();
		} 		
	     	  driver.close();
	}
}
