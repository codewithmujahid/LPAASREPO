package DailyScriptsAPIs_Lpaas;

import java.io.File;
import java.io.IOException;
import java.io.StringReader;

import javax.xml.crypto.dsig.XMLObject;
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



	@Test
	
    public class GetBlockedPointsDetails extends CommonUtils{
	public String data=path+"GetBlockedPointsDetails.xls";
	public String MasterData=path+"MasterData.xls";
	public ExtentReports report=new ExtentReports("ExtentReports/"+programcode+"/GetBlockedPointsDetails.html");
	public ExtentTest logger =report.startTest("GetBlockedPointsDetails");
	//public String Screenshots="D:/Lpaas/LPaas/LpaasXML/Screenshots";
	
  @Test
  public void beforeMethod() throws BiffException, IOException, JSONException, InterruptedException, SAXException, ParserConfigurationException {
	   f=new File(data);
	   wb = Workbook.getWorkbook(f);
	   s=wb.getSheet(0);    
	   openbrowser(Dynamicbrowser);
	   for (int i = 1; i < s.getRows(); i++) {
	   driver.get(APIURL);
	   Select dropdown= new Select(driver.findElement(By.xpath("//*[@id='ddlSelectMethods']")));
	   dropdown.selectByVisibleText("wsGetBlockedPointsDetails");
	   Actions a=new Actions(driver);
	   a.sendKeys(Keys.TAB,"<Request>").build().perform();
	   f=new File(MasterData);
	   wb = Workbook.getWorkbook(f);
	   s=wb.getSheet(0);
	   a.sendKeys(Keys.ENTER,"<MemberId>").build().perform();
	   a.sendKeys(Keys.INSERT,s.getCell(4,i).getContents()).build().perform();
	   a.sendKeys(Keys.INSERT,"</MemberId>").build().perform();
	   a.sendKeys(Keys.ENTER,"<SecurityToken>").build().perform();
	   a.sendKeys(Keys.INSERT,s.getCell(1,1).getContents()).build().perform();
	   a.sendKeys(Keys.INSERT,"</SecurityToken>").build().perform();
	   a.sendKeys(Keys.ENTER,"<StoreCode>").build().perform();
	   a.sendKeys(Keys.INSERT,s.getCell(2,1).getContents()).build().perform();
	   a.sendKeys(Keys.INSERT,"</StoreCode>").build().perform();
	   a.sendKeys(Keys.ENTER,"<UserName>").build().perform();
	   a.sendKeys(Keys.INSERT,s.getCell(0,1).getContents()).build().perform();
	   a.sendKeys(Keys.INSERT,"</UserName>").build().perform();
	   a.sendKeys(Keys.ENTER,"<CountryCode>").build().perform();
	   a.sendKeys(Keys.INSERT,s.getCell(3,1).getContents()).build().perform();
	   a.sendKeys(Keys.INSERT,"</CountryCode>").build().perform();
	   a.sendKeys(Keys.ENTER,"</Request>").build().perform();
	   driver.findElement(By.xpath("//*[@id='btnSubmit']")).click();
	   File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		  FileUtils.copyFile(src, new File(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+"/GetBlockedPointsDetails."+timestamp()+".png"));
		  String XMLresponse=driver.findElement(By.xpath("//*[@id='txtResponse']")).getText();
		  System.out.println(XMLresponse);
		  DocumentBuilder builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
		  InputSource sr = new InputSource();
		  sr.setCharacterStream(new StringReader(XMLresponse));
		  org.w3c.dom.Document doc = builder.parse(sr);
		  String msg = doc.getElementsByTagName("ReturnMessage").item(0).getTextContent();
		  System.out.println(msg);
		  System.out.println("GetBlockedPointsDetails Api");
		  if(msg.contains("Success")){
			    System.out.println("Pass");
		    	logger.log(LogStatus.PASS,"Response is Success",logger.addScreenCapture(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+"/GetBlockedPointsDetails."+timestamp()+".png")); 
		  }else{
			  System.out.println("Fail");
		    	 logger.log(LogStatus.FAIL ,"Failed",logger.addScreenCapture(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+"/GetBlockedPointsDetails."+timestamp()+".png")); 
		  } 
		  report.endTest(logger);
			report.flush();	   	      
  }
	driver.close();
	  }
}



