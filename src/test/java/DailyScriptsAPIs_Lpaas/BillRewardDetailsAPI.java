package DailyScriptsAPIs_Lpaas;

import java.io.File;
import java.io.IOException;
import java.io.StringReader;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.apache.commons.io.FileUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.XML;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

import com.lpaas.utils.CommonUtils;
import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

import Excels.Excels;
import jxl.Workbook;
import jxl.read.biff.BiffException;

public class BillRewardDetailsAPI extends CommonUtils{
	//This package script can be copied to any environment package like ERZQAWorkFlow, UATWorkFlow, Preprod and Production work flow and follow the below steps.
	/* Step 1-> Check Master Data excel file of particular instance like soch and update Security token, store code and member id if required.
	 * Step 2-> Change url of particular instance
	 * Step 3-> Call EasyPointsAccrualEOSS api and call This script i.e BillRewardDetails api.	
	*/	

	public String MasterData=path+"MasterData.xls";
	public String Reuse=path+"Reuse.xls";
	public ExtentReports report=new ExtentReports("ExtentReports/"+programcode+"/BillRewardDetailsAPI.html");
	public ExtentTest logger =report.startTest("BillRewardDetails");
  @Test
  public void f() throws IOException, BiffException, JSONException, InterruptedException, Exception {
	      //Reading SecurityToken,store code and user name From SecurityToken Excel
		  f=new File(MasterData);
		  wb = Workbook.getWorkbook(f);
		  s=wb.getSheet(0);
		  openbrowser(Dynamicbrowser);
		  for (int i = 1; i < s.getRows(); i++) {
		  driver.get(APIURL);
		  Select dropdown= new Select(driver.findElement(By.xpath("//*[@id='ddlSelectMethods']")));
		  dropdown.selectByVisibleText("BillRewardDetails");
		  Actions a=new Actions(driver);
		  a.sendKeys(Keys.TAB,"<Request>").build().perform();
		  f=new File(path+"MasterData.xls");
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
		  a.sendKeys(Keys.ENTER,"<TransactionDate>").build().perform();
		  a.sendKeys(Keys.INSERT,time).build().perform();
		  a.sendKeys(Keys.INSERT,"</TransactionDate>").build().perform();
		  a.sendKeys(Keys.ENTER,"<MemberId>").build().perform();
		  a.sendKeys(Keys.INSERT,s.getCell(4,i).getContents()).build().perform();
		  a.sendKeys(Keys.INSERT,"</MemberId>").build().perform();		  
		  //Reading bill id from Reuse Excel
	      f=new File(Reuse);
	      wb=Workbook.getWorkbook(f);
	      s=wb.getSheet(0);
		  a.sendKeys(Keys.ENTER,"<BillId>").build().perform();
		  a.sendKeys(Keys.INSERT,s.getCell(0,i).getContents()).build().perform();
		  a.sendKeys(Keys.INSERT,"</BillId>").build().perform();
		  a.sendKeys(Keys.ENTER,"</Request>").build().perform();
		  driver.findElement(By.xpath("//*[@id='btnSubmit']")).click();
		   
		  File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		  FileUtils.copyFile(src, new File(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+"/BillRewardDetailsAPI."+i+".png"));
		  String XMLresponse=driver.findElement(By.xpath("//*[@id='txtResponse']")).getText();
			  System.out.println(XMLresponse);
			  JSONObject jsonObj = XML.toJSONObject(XMLresponse);
			  //JSONObject jsonObj = new JSONObject(XMLresponse);
			/*  String JSONtag = jsonObj.getString("Res");
			  System.out.println(JSONtag);*/
			  DocumentBuilder builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
			  InputSource sr = new InputSource();
			  sr.setCharacterStream(new StringReader(XMLresponse));
			  org.w3c.dom.Document doc = builder.parse(sr);
			  String msg = doc.getElementsByTagName("ReturnMessage").item(0).getTextContent();
			  System.out.println(msg);
			  System.out.println("BillRewardDetails");
			
				if (msg.contains("Success")) {
					 System.out.println("Pass");
				    	logger.log(LogStatus.PASS,"TC_01 Response is Success",logger.addScreenCapture("screenshots\\BillRewardDetails\\BillRewardDetails_1."+timestamp()+".png"));
				    	
				    	try {
							 if (XMLresponse.contains("ArrayOfPointsIssued")) {
								 Thread.sleep(3000);
								  f=new File(Reuse);
									wb=Workbook.getWorkbook(f);
									s=wb.getSheet(0);
								  NodeList msg1 = doc.getElementsByTagName("ArrayOfPointsIssued");
							       for (int j = 0; i < msg1.getLength(); i++) {
									Node node=msg1.item(j);
									System.out.println(node);
									if(node.getNodeType()==Node.ELEMENT_NODE) {
//							    	   if (arr.length()==0) {
							    		   System.out.println("No Points issued");
									}
							           // String PointsIssued = arr.getJSONObject(j).getString("PointsIssued");
							           // System.out.println(PointsIssued);
							            
							  			  System.out.println("Pass");
							  		    	logger.log(LogStatus.PASS,"TC_02 Response is Success",logger.addScreenCapture("screenshots\\BillRewardDetails\\BillRewardDetails_2_TC_02."+timestamp()+".png")); 
							  		  
							}						
							  		    	}
						} catch (Exception e) {
							System.out.println("No points issued");
						}
				}
						 try {
							  if (XMLresponse.contains("ArrayOfPointsUsed")) {
								  Thread.sleep(3000);
									f=new File(Reuse);
									wb=Workbook.getWorkbook(f);
									s=wb.getSheet(0);
								  JSONArray arr = jsonObj.getJSONArray("ArrayOfPointsUsed");
							       for (int j = 0; i < arr.length(); i++) {
							    	   if (arr.length()==0) {
							    		   System.out.println("No Points Used");
									}
							            String PointsUsed = arr.getJSONObject(j).getString("PointsUsed");
							            System.out.println(PointsUsed);
							            
							  			  System.out.println("Pass");
							  		    	logger.log(LogStatus.PASS,"TC_03 Response is Success",logger.addScreenCapture("screenshots\\BillRewardDetails\\BillRewardDetails_TC_03."+timestamp()+".png")); 
								}
							}
						} catch (Exception e) {
							System.out.println("No points used");
						}
						try {
							 if (XMLresponse.contains("ArrayOfCouponIssued")) {
								 Thread.sleep(3000);
								  f=new File(Reuse);
									wb=Workbook.getWorkbook(f);
									s=wb.getSheet(0);
								  JSONArray arr = jsonObj.getJSONArray("ArrayOfCouponIssued");
							       for (int j = 0; i < arr.length(); i++) {
							    	   if (arr.length()==0) {
							    		   System.out.println("No Coupon issued");
									}
							            String CouponCode = arr.getJSONObject(j).getString("CouponCode");
							            System.out.println(CouponCode);
							            if(CouponCode.contains("s.getCell(1,i).getContents()")) {
							  			  System.out.println("Pass");
							  		    	logger.log(LogStatus.PASS,"TC_04 Response is Success",logger.addScreenCapture("screenshots\\BillRewardDetails\\BillRewardDetails_TC_04."+timestamp()+".png")); 
							  		  }
								}
							  }
						} catch (Exception e) {
							System.out.println("No Coupon issued");
						}
						 try {
							 if (XMLresponse.contains("ArrayOfCouponUsed")) {
								 Thread.sleep(3000);
								  f=new File(Reuse);
									wb=Workbook.getWorkbook(f);
									s=wb.getSheet(0);
								  JSONArray arr = jsonObj.getJSONArray("CouponGVDetails");
							       for (int j = 0; i < arr.length(); i++) {
							    	   System.out.println(arr.length());
							    	   if (arr.length()==0) {
							    		   System.out.println("No Coupon Used");
									}
							            String CouponCode = arr.getJSONObject(j).getString("CouponCode");
							            System.out.println(CouponCode);
							            if(CouponCode.contains("s.getCell(1,i).getContents()")) {
							  			  System.out.println("Pass");
							  		    	logger.log(LogStatus.PASS,"TC_05 Response is Success",logger.addScreenCapture("screenshots\\BillRewardDetails\\BillRewardDetails_TC_05."+timestamp()+".png")); 
							  		  }
								}
							  }
						} catch (Exception e) {
							System.out.println("No Coupon Used");
						}
						 try {
							  if (XMLresponse.contains("ArrayofGVIssued")) {
								  Thread.sleep(3000);
								  f=new File(Reuse);
									wb=Workbook.getWorkbook(f);
									s=wb.getSheet(0);
								  JSONArray arr = jsonObj.getJSONArray("IssuedGVDetails");
							       for (int j = 0; i < arr.length(); i++) {
							            String gvcode = arr.getJSONObject(j).getString("GVCode");
							            System.out.println(gvcode);
							            if(gvcode.contains("s.getCell(3,i).getContents()")) {
							  			  System.out.println("Pass");
							  		    	logger.log(LogStatus.PASS,"TC_06 Response is Success",logger.addScreenCapture("screenshots\\BillRewardDetails\\BillRewardDetails_TC_06."+timestamp()+".png")); 
							  		  }
								}
							  }
						} catch (Exception e) {
							System.out.println("No GV issued");
						}
						 
						  try {
							  if (XMLresponse.contains("ArrayofGVUsed")) {
								  Thread.sleep(3000);
								  f=new File(Reuse);
									wb=Workbook.getWorkbook(f);
									s=wb.getSheet(0);
								  JSONArray arr = jsonObj.getJSONArray("UsedGVDetails");
							       for (int j = 0; i < arr.length(); i++) {
							    	   if (arr.length()==0) {
							    		   System.out.println("No GV Used");
									}
							            String gvcode = arr.getJSONObject(j).getString("GVCode");
							            System.out.println(gvcode);
							            if(gvcode.contains("s.getCell(3,i).getContents()")) {
							  			  System.out.println("Pass");
							  		    	logger.log(LogStatus.PASS,"TC_07 Response is Success",logger.addScreenCapture("screenshots\\BillRewardDetails\\BillRewardDetails_TC_07."+timestamp()+".png")); 
							  		  }
								}
							  }
						} catch (Exception e) {
							System.out.println("No GV Used");
						}
			 
		  if(XMLresponse.contains("Success")){
				    System.out.println("Pass");
			    	logger.log(LogStatus.PASS,"Response is Success",logger.addScreenCapture("screenshots\\BillRewardDetails\\BillRewardDetails."+time+".png"));
			    	
		  }
		  else{
				    System.out.println("Fail");
			    	logger.log(LogStatus.FAIL ,"Failed",logger.addScreenCapture("screenshots\\BillRewardDetails\\BillRewardDetails."+timestamp()+".png")); 
		  } 
			  report.endTest(logger);
			  report.flush();
	    }
		  driver.close();
		  
//    }

  }
}

