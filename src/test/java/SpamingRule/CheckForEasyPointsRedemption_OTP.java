package SpamingRule;

import java.io.File;
import java.io.IOException;
import jxl.Workbook;
import jxl.read.biff.BiffException;
import jxl.write.Label;
import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;
import jxl.write.WriteException;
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

public class CheckForEasyPointsRedemption_OTP extends CommonUtils{
	public String data=path+"Spamming_Rule//CheckForEasyPointsRedemptionXMLdata.xls";
	public String MasterData=path+"Spamming_Rule//MasterData.xls";
	public String Reuse=path+"Spamming_Rule//Reuse.xls";
	public ExtentReports report=new ExtentReports("ExtentReports/"+programcode+"/CheckForEasyPointsRedemption.html");
	public ExtentTest logger =report.startTest("CheckForEasyPointsRedemption");
	@Test
	public void CheckForEasyPointsRedemption() throws BiffException, IOException, Exception, WriteException {
		f=new File(data);
		wb = Workbook.getWorkbook(f);
		s=wb.getSheet(0);
		openbrowser(Dynamicbrowser); 
		for (int i = 1; i < s.getRows(); i++) {
			
			driver.get(APIURL);
			Select dropdown= new Select(driver.findElement(By.xpath("//*[@id='ddlSelectMethods']")));
			dropdown.selectByVisibleText("CheckForEasyPointsRedemption");
			Actions a=new Actions(driver);
			f=new File(data);
			wb = Workbook.getWorkbook(f);
			s=wb.getSheet(0);
			a.sendKeys(Keys.TAB, "<Request>").build().perform();

			//Reading data From MasterData Excel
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
			//Giving data to Reuse Excel
			f=new File(Reuse);
			wb=Workbook.getWorkbook(f);
			s=wb.getSheet(0);
			WritableWorkbook wbb=Workbook.createWorkbook(f,wb);
			WritableSheet ws=wbb.getSheet(0);
			String s4=s.getCell(0,i ).getContents();
			long y = Long.parseLong(s4);
			long l = ++y;
			System.out.println(l);
			s4= Long.toString(l) ;
			Label result=new Label(0, i,s4 ); 
			ws.addCell(result);
			wbb.write();
			wbb.close();
			//Reading data from Reuse Excel
			f=new File(Reuse);
			wb=Workbook.getWorkbook(f);
			s=wb.getSheet(0);
			a.sendKeys(Keys.ENTER,"<TransactionCode>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(0,i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</TransactionCode>").build().perform();
			//Reading data from CheckforEasypointRedemption Excel
			f=new File(data);
			wb=Workbook.getWorkbook(f);
			s=wb.getSheet(0);
			a.sendKeys(Keys.ENTER,"<RedemptionDate>").build().perform();
			a.sendKeys(Keys.INSERT,time).build().perform();
			a.sendKeys(Keys.INSERT,"</RedemptionDate>").build().perform();
			a.sendKeys(Keys.ENTER,"<Amount>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(5,i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</Amount>").build().perform();
			a.sendKeys(Keys.ENTER,"<RedemptionType>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(6,i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</RedemptionType>").build().perform();
			a.sendKeys(Keys.ENTER,"<EasyPoints>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(7,i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</EasyPoints>").build().perform();
			a.sendKeys(Keys.ENTER,"<ActivityCode>").build().perform();
			a.sendKeys(Keys.INSERT,RedemptionOffer).build().perform();
			a.sendKeys(Keys.INSERT,"</ActivityCode>").build().perform();
			a.sendKeys(Keys.ENTER,"<TransactionDescription>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(9,i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT,"</TransactionDescription>").build().perform();
			a.sendKeys(Keys.ENTER,"<Activities>").build().perform();
			a.sendKeys(Keys.INSERT,"</Activities>").build().perform();
			a.sendKeys(Keys.ENTER,"</Request>").build().perform();

			driver.findElement(By.xpath("//*[@id='btnSubmit']")).click();
			File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(src, new File(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+"/CheckForEasyPointsRedemption."+timestamp()+".png"));
			String XMLresponse=driver.findElement(By.xpath("//*[@id='txtResponse']")).getText();
			System.out.println(XMLresponse);
			 System.out.println("CheckForEasyPointsRedemption Api ");
			/*JSONObject jsonObj = new JSONObject(JSONresponse);
	  String JSONtag = jsonObj.getString("ReturnMessage");*/
			// System.out.println(JSONtag);
			if(XMLresponse.contains("Success")){
				System.out.println("Pass");
				logger.log(LogStatus.PASS,"Response is Success",logger.addScreenCapture(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+"/CheckForEasyPointsRedemption."+timestamp()+".png")); 
			}else{
				System.out.println("Fail");
				logger.log(LogStatus.FAIL ,"Failed",logger.addScreenCapture(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+"/CheckForEasyPointsRedemption."+timestamp()+".png")); 
			}
			report.endTest(logger);
			report.flush();

		}
		
		driver.close();
	}

}
