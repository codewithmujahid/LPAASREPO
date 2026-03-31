package DailyScriptsAPIs_Lpaas;

import java.io.File;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import jxl.Sheet;
import jxl.Workbook;
import jxl.read.biff.BiffException;
import org.apache.commons.io.FileUtils;
import org.json.JSONException;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import com.lpaas.utils.CommonUtils;
import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

import Excels.Excels;

public class AddLimit extends CommonUtils{
	public String data="APIExcels_LpaasApis/AddLimitXML.xls";
	public String dataUseCoupon="APIExcels_LpaasApis/UseCouponXMLdata.xls";
	public WebDriver driver;
	public Workbook wb;
	public Sheet s;
	File f;
	String JSONtag;
	public ExtentReports report=new ExtentReports("ExtentReports/"+programcode+"/Addlimit.html");
	public ExtentTest logger =report.startTest("Addlimit");
	DateFormat df=new SimpleDateFormat("dd MMM yyyy");
	Date d=new Date();
	String time=df.format(d);
  @Test
  public void addlimit() throws IOException, BiffException, JSONException, InterruptedException {
	  
	  f=new File(path+"AddLimitXML.xls");
	  wb = Workbook.getWorkbook(f);
	  s=wb.getSheet(0);
	  openbrowser(Dynamicbrowser); 
	  for (int i = 1; i < 3; i++) {
	  driver.get(APIURL);
	  driver.manage().window().maximize();
	  Select dropdown= new Select(driver.findElement(By.xpath("//*[@id='ddlSelectMethods']")));
	  dropdown.selectByVisibleText("AddLimit");
	  Actions a=new Actions(driver);
	  f=new File(path+"AddLimitJSON.xls");
	  wb = Workbook.getWorkbook(f);
	  s=wb.getSheet(0);
	  a.sendKeys(Keys.TAB,"{").build().perform();
	  a.sendKeys(Keys.ENTER,"\"Request\":").build().perform();
	  a.sendKeys(Keys.INSERT,"{").build().perform();
	   a.sendKeys(Keys.ENTER,"\"MemberID\":").build().perform();
	   a.sendKeys(Keys.INSERT,s.getCell(0,i).getContents()).build().perform();
	   a.sendKeys(Keys.INSERT,",").build().perform();
	   a.sendKeys(Keys.ENTER,"\"BillDate\":").build().perform();
	   a.sendKeys(Keys.INSERT,"\""+time+"\"").build().perform();
	   a.sendKeys(Keys.INSERT,",").build().perform();
	   a.sendKeys(Keys.ENTER,"\"StoreCode\":").build().perform();
	   a.sendKeys(Keys.INSERT,s.getCell(2,i).getContents()).build().perform();
	   a.sendKeys(Keys.INSERT,",").build().perform();
	   a.sendKeys(Keys.ENTER,"\"IsAlert\":").build().perform();
	   a.sendKeys(Keys.INSERT,s.getCell(3,i).getContents()).build().perform();
	   a.sendKeys(Keys.INSERT,",").build().perform();
	   a.sendKeys(Keys.ENTER,"\"ReferenceBillNo\":").build().perform();
	   a.sendKeys(Keys.INSERT,s.getCell(4,i).getContents()).build().perform();
	   a.sendKeys(Keys.INSERT,",").build().perform();
	   a.sendKeys(Keys.ENTER,"\"CouponAmount\":").build().perform();
	   a.sendKeys(Keys.INSERT,"\""+s.getCell(5,i).getContents()+"\"").build().perform();
	   a.sendKeys(Keys.INSERT,",").build().perform();
	   a.sendKeys(Keys.ENTER,"\"UserName\":").build().perform();
	   a.sendKeys(Keys.INSERT,"\""+s.getCell(6,i).getContents()+"\"").build().perform();
	   a.sendKeys(Keys.INSERT,",").build().perform();
	   a.sendKeys(Keys.ENTER,"\"SecurityToken\":").build().perform();
	   a.sendKeys(Keys.INSERT,s.getCell(7,i).getContents()).build().perform();
	   a.sendKeys(Keys.INSERT,",").build().perform();
	 
	   a.sendKeys(Keys.ENTER,"\"CountryCode\":").build().perform();
	   a.sendKeys(Keys.INSERT,s.getCell(8,i).getContents()).build().perform();
	   a.sendKeys(Keys.INSERT,",").build().perform();
	 
	   		f=new File(path+"UseCouponJSONdata.xls");
	        wb = Workbook.getWorkbook(f);
	        s=wb.getSheet(0);    
	   a.sendKeys(Keys.ENTER,"\"BillNo\":").build().perform();
	   a.sendKeys(Keys.INSERT,"\""+s.getCell(2,i).getContents()+"\"").build().perform();
	  
	   a.sendKeys(Keys.ENTER,"}").build().perform();
	   a.sendKeys(Keys.ENTER,"}").build().perform();
	   driver.findElement(By.xpath("//*[@id='btnSubmit']")).click();
	   File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		  FileUtils.copyFile(src, new File(Excels.Screenshots+"/"+programcode+"/"+"/Addlimit."+i+".png"));
		  String JSONresponse=driver.findElement(By.xpath("//*[@id='txtResponse']")).getText();
		  System.out.println(JSONresponse);
		  JSONObject jsonObj = new JSONObject(JSONresponse);
		  
		  String JSONtag = jsonObj.getString("ReturnMessage");
		  System.out.println(JSONtag);
		  if(JSONtag.contains("Success")){
			  System.out.println("Pass");
		    	logger.log(LogStatus.PASS,"Response is Success",logger.addScreenCapture(Excels.Screenshots+"/"+programcode+"/"+"/Addlimit."+i+".png")); 
		  }else{
			  System.out.println("Fail");
		    	 logger.log(LogStatus.FAIL ,"Failed",logger.addScreenCapture(Excels.Screenshots+"/"+programcode+"/"+"/Addlimit."+i+".png")); 
		  }
		  report.endTest(logger);
			report.flush();
  }
	  driver.close();
  }
  }
 