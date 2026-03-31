package Tier_Rollback;
import java.io.File;
import java.io.IOException;
import jxl.Workbook;
import jxl.read.biff.BiffException;
import jxl.write.Label;
import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.RandomStringUtils;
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

public class RegisterAccount01 extends CommonUtils {
	public String data=path+"TierRollBack//RegisterAccountXMLdata.xls";
	public String MasterData=path+"TierRollBack//MasterData.xls";
	public ExtentReports report=new ExtentReports("ExtentReports/TierRollback"+programcode+"/RegisterAccount01.html");
	public ExtentTest logger =report.startTest("RegisterEasyAccount");
	public String s7= "9" + RandomStringUtils.randomNumeric(9);
	public String num= "9" + RandomStringUtils.randomNumeric(9);
	public String Id= RandomStringUtils.randomAlphabetic(4);
	public String email = Id+num+"gmail.com";
	public String Reuse = path + "TierRollBack//Reuse.xls";
  @Test
 
  public void beforeMethod() throws BiffException, IOException, InterruptedException {
	  
	  f=new File(data);
	  wb = Workbook.getWorkbook(f);
	  s=wb.getSheet(0);
	  openbrowser(Dynamicbrowser);
	  for (int i = 1; i < s.getRows(); i++) { 
	  driver.get(APIURL);
	  Select dropdown= new Select(driver.findElement(By.xpath("//*[@id='ddlSelectMethods']")));
	  dropdown.selectByVisibleText("RegisterEasyAccount");
	  Actions a=new Actions(driver);
	  a.sendKeys(Keys.TAB,"<Request>").build().perform();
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
      //Reading data from RegisterAccount Excel
      f=new File(data);
	  wb = Workbook.getWorkbook(f);
	  s=wb.getSheet(0);
	  a.sendKeys(Keys.ENTER,"<FirstName>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(1,i).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</FirstName>").build().perform();
	  a.sendKeys(Keys.ENTER,"<LastName>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(2,i).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</LastName>").build().perform();
	  a.sendKeys(Keys.ENTER,"<DateOfBirth>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(3,i).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</DateOfBirth>").build().perform();
	  a.sendKeys(Keys.ENTER,"<PinCode>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(4,i).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</PinCode>").build().perform();
	  a.sendKeys(Keys.ENTER,"<NumberOfChildren>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(5,i).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</NumberOfChildren>").build().perform();
	  a.sendKeys(Keys.ENTER,"<EmailId>").build().perform();
	  a.sendKeys(Keys.INSERT,email).build().perform();
	  a.sendKeys(Keys.INSERT,"</EmailId>").build().perform();
	  a.sendKeys(Keys.ENTER,"<MobileNo>").build().perform();
	  a.sendKeys(Keys.INSERT, s7).build().perform();
	  a.sendKeys(Keys.INSERT,"</MobileNo>").build().perform();
	  a.sendKeys(Keys.ENTER,"<EasyPin>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(8,i).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</EasyPin>").build().perform();
	  a.sendKeys(Keys.ENTER,"<Gender>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(10,i).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</Gender>").build().perform();
	  a.sendKeys(Keys.ENTER,"<MemberShipCardNumber>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(11,i).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</MemberShipCardNumber>").build().perform();
	  a.sendKeys(Keys.ENTER,"<ServicePersonNo>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(13,1).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</ServicePersonNo>").build().perform();
	  a.sendKeys(Keys.ENTER,"<Address1>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(14,i).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</Address1>").build().perform();
	  a.sendKeys(Keys.ENTER,"<Address2>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(15,i).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</Address2>").build().perform();
	  a.sendKeys(Keys.ENTER,"<AssignMembershipCard>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(16,i).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</AssignMembershipCard>").build().perform();
	  a.sendKeys(Keys.ENTER,"<CCIPolicyNo>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(17,i).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</CCIPolicyNo>").build().perform();
	  a.sendKeys(Keys.ENTER,"<EasyPinTypeId>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(18,i).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</EasyPinTypeId>").build().perform();
	  a.sendKeys(Keys.ENTER,"<ReferralCode>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(19,i).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</ReferralCode>").build().perform();
	  a.sendKeys(Keys.ENTER,"<ChildName>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(20,i).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</ChildName>").build().perform();
	  a.sendKeys(Keys.ENTER,"<ChildGender>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(21,i).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</ChildGender>").build().perform();
	  a.sendKeys(Keys.ENTER,"<ChildDOB>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(22,i).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</ChildDOB>").build().perform();
	  a.sendKeys(Keys.ENTER,"<AnniversaryDate>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(23,i).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</AnniversaryDate>").build().perform();
	  a.sendKeys(Keys.ENTER,"<ExpectedDateDelivery>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(24,i).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</ExpectedDateDelivery>").build().perform();
	  a.sendKeys(Keys.ENTER,"<Twin>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(25,i).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</Twin>").build().perform();
	  a.sendKeys(Keys.ENTER,"<EasyId>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(26,i).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</EasyId>").build().perform();
	  a.sendKeys(Keys.ENTER,"<TierName>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(27,i).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</TierName>").build().perform();
	  a.sendKeys(Keys.ENTER,"<Remarks>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(28,i).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</Remarks>").build().perform();
	  a.sendKeys(Keys.ENTER,"<Migratedvisit>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(29,i).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</Migratedvisit>").build().perform();
	  a.sendKeys(Keys.ENTER,"<MigratedDate>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(30,i).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</MigratedDate>").build().perform();
	  a.sendKeys(Keys.ENTER,"<ClientCustomerID>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(33,i).getContents()).build().perform();
	  a.sendKeys(Keys.INSERT,"</ClientCustomerID>").build().perform();
	  a.sendKeys(Keys.ENTER,"<Migratedspent>").build().perform();
	  a.sendKeys(Keys.INSERT,s.getCell(31,i).getContents()).build().perform();	
	  a.sendKeys(Keys.ENTER,"</Migratedspent>").build().perform();
	   a.sendKeys(Keys.ENTER,"</Request>").build().perform();
	  driver.findElement(By.xpath("//*[@id='btnSubmit']")).click();
	   File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	   FileUtils.copyFile(src, new File(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+"/RegisterAccount01."+timestamp()+".png"));
	   String XMLresponse=driver.findElement(By.xpath("//*[@id='txtResponse']")).getText();
	   System.out.println(XMLresponse);
	   System.out.println("RegisterEasyAccount Api");
	   System.out.println(email);
	   System.out.println(s7);
	   try {
			String MobileNo = String.valueOf(s7);
			File f1 = new File(Reuse);
			Workbook wb1 = Workbook.getWorkbook(f1);
			WritableWorkbook wbb1 = Workbook.createWorkbook(f1, wb1);
			WritableSheet ws1 = wbb1.getSheet(0);
			Label result = new Label(1, 1, MobileNo);
			ws1.addCell(result);
			wbb1.write();
			wbb1.close();
		} catch (Exception e) {
			// TODO: handle exception
		}	
		 /* JSONObject jsonObj = new JSONObject(JSONresponse);
		  String JSONtag = jsonObj.getString("ReturnMessage");
		  System.out.println(JSONtag);*/
		  if(XMLresponse.contains("Success")){
			  System.out.println("Pass");
		    	logger.log(LogStatus.PASS,"Response is Success",logger.addScreenCapture(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+"/TierRollback/RegisterAccount01."+timestamp()+".png")); 
		  }else{
			  System.out.println("Fail");
		    	 logger.log(LogStatus.FAIL ,"Failed",logger.addScreenCapture(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+"/RegisterAccount01."+timestamp()+".png")); 
		  }
		  report.endTest(logger);
			report.flush();
	   
    }
	  driver.close();
  }
}
