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

public class UpdateMemberProfile extends CommonUtils{
	public String data=path+"UpdateMemberProfile.xls";
	public String MasterData=path+"MasterData.xls";
	public ExtentReports report=new ExtentReports("ExtentReports/"+programcode+"/UpdateMemberProfile.html");
	public ExtentTest logger =report.startTest("UpdateMemberprofile");
	@Test
	public void UpdateMemberprofile() throws BiffException, IOException, InterruptedException {
		f=new File(data);
		wb = Workbook.getWorkbook(f);
		s=wb.getSheet(0);
		openbrowser(Dynamicbrowser);
		for (int i = 1; i < s.getRows(); i++) { //s.getRows(
			driver.get(APIURL);
			Select dropdown= new Select(driver.findElement(By.xpath("//*[@id='ddlSelectMethods']")));
			dropdown.selectByVisibleText("UpdateMemberProfile");
			Actions a=new Actions(driver);
			a.sendKeys(Keys.TAB,"<Request>").build().perform();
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

			a.sendKeys(Keys.ENTER,"<EasyId>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(4,i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</EasyId>").build().perform();	
			//Reading data from RegisterAccount Excel
			f=new File(data);
			wb = Workbook.getWorkbook(f);
			s=wb.getSheet(0);
			//Reading data from RegisterAccount Excel
			f=new File(data);
			wb = Workbook.getWorkbook(f);
			s=wb.getSheet(0);
			a.sendKeys(Keys.ENTER,"<MobileNo>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(7,i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</MobileNo>").build().perform();
			a.sendKeys(Keys.ENTER,"<FirstName>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(1,i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</FirstName>").build().perform();
			a.sendKeys(Keys.ENTER,"<LastName>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(2,i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</LastName>").build().perform();
			a.sendKeys(Keys.ENTER,"<DateOfBirth>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(3,i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</DateOfBirth>").build().perform();
			a.sendKeys(Keys.ENTER,"<NumberOfChildren>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(5,i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</NumberOfChildren>").build().perform();
			a.sendKeys(Keys.ENTER,"<EmailId>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(6,i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</EmailId>").build().perform();

			a.sendKeys(Keys.ENTER,"<EasyPin>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(8,i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</EasyPin>").build().perform();
			a.sendKeys(Keys.ENTER,"<Gender>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(10,i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</Gender>").build().perform();  
			a.sendKeys(Keys.ENTER,"<Address1>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(14,i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</Address1>").build().perform();
			a.sendKeys(Keys.ENTER,"<Address2>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(15,i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</Address2>").build().perform();
			a.sendKeys(Keys.ENTER,"<MemberShipCardNumber>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(11,i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</MemberShipCardNumber>").build().perform();
			a.sendKeys(Keys.ENTER,"<AssignMembershipCard>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(16,i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</AssignMembershipCard>").build().perform();
			a.sendKeys(Keys.ENTER,"<EasyPinTypeId>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(18,i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</EasyPinTypeId>").build().perform();
			a.sendKeys(Keys.ENTER,"<ChildName>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(20,i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</ChildName>").build().perform();
			a.sendKeys(Keys.ENTER,"<ChildGender>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(21,i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</ChildGender>").build().perform();
			a.sendKeys(Keys.ENTER,"<ChildDOB>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(22,i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</ChildDOB>").build().perform();	   

			a.sendKeys(Keys.ENTER,"<ClientCustomerID>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(33,i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</ClientCustomerID>").build().perform();
			a.sendKeys(Keys.ENTER,"</Request>").build().perform();

			driver.findElement(By.xpath("//*[@id='btnSubmit']")).click();
			File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(src, new File(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+"/UpdateMemberProfile."+timestamp()+".png"));
			String JSONresponse=driver.findElement(By.xpath("//*[@id='txtResponse']")).getText();
			System.out.println(JSONresponse);
			System.out.println("UpdateMemberprofile Api ");

			if(JSONresponse.contains("Success")){
				System.out.println("Pass");
				logger.log(LogStatus.PASS,"Response is Success",logger.addScreenCapture(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+"/UpdateMemberProfile."+timestamp()+".png")); 
			}else{
				System.out.println("Fail");
				logger.log(LogStatus.FAIL ,"Failed",logger.addScreenCapture(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+"/UpdateMemberProfile."+timestamp()+".png")); 
			}
			report.endTest(logger);
			report.flush();
		}
	driver.close();
	}
}
