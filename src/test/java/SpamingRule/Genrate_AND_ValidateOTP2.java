package SpamingRule;
import java.io.File;
import java.io.IOException;
import java.io.StringReader;

import javax.swing.JOptionPane;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.apache.commons.io.FileUtils;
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

public class Genrate_AND_ValidateOTP2 extends CommonUtils {
	public String MasterData = path + "Spamming_Rule//MasterData.xls";
	public String Reuse = path + "Spamming_Rule//Reuse.xls";
	public ExtentReports report = new ExtentReports("ExtentReports/" + programcode + "/ValidateOTP.html");
	public ExtentTest logger = report.startTest("ValidateOTP");

	@Test
	public void wsValidateOTP() throws IOException, BiffException, InterruptedException, ParserConfigurationException, SAXException {
		f = new File(MasterData);
		wb = Workbook.getWorkbook(f);
		s = wb.getSheet(0);
		openbrowser(Dynamicbrowser);
		
			for (int j = 1; j <=3; j++) {
			driver.get(APIURL);
			Select dropdown = new Select(driver.findElement(By.xpath("//*[@id='ddlSelectMethods']")));
			dropdown.selectByVisibleText("ValidateOTP");
			Actions a = new Actions(driver);
			a.sendKeys(Keys.TAB, "<Request>").build().perform();
			f = new File(Reuse);
			wb = Workbook.getWorkbook(f);
			s = wb.getSheet(0);
			a.sendKeys(Keys.ENTER, "<RequestID>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(5, 1).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</RequestID>").build().perform();
			f = new File(MasterData);
			wb = Workbook.getWorkbook(f);
			s = wb.getSheet(0);
			a.sendKeys(Keys.ENTER, "<SecurityToken>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(1, 1).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</SecurityToken>").build().perform();
			a.sendKeys(Keys.ENTER, "<CountryCode>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(3, 1).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</CountryCode>").build().perform();
			a.sendKeys(Keys.ENTER, "<UserName>").build().perform();
			a.sendKeys(Keys.INSERT,  s.getCell(0, 1).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</UserName>").build().perform();
			a.sendKeys(Keys.ENTER, "<MemberID>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(4, 2).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</MemberID>").build().perform();


			try {
				otp = JOptionPane.showInputDialog("Enter OTP");
			} catch (Exception e) {
				// TODO: handle exception
			}
			a.sendKeys(Keys.ENTER, "<OTP>").build().perform();
			a.sendKeys(Keys.INSERT,  otp).build().perform();
			a.sendKeys(Keys.INSERT, "</OTP>").build().perform();
			a.sendKeys(Keys.ENTER, "</Request>").build().perform();
			driver.findElement(By.xpath("//*[@id='btnSubmit']")).click();

			File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(src, new File(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+ "/ValidateOTP." + timestamp() + ".png"));
			String XMLresponse = driver.findElement(By.xpath("//*[@id='txtResponse']")).getText();
			System.out.println(XMLresponse);
			 System.out.println("ValidateOTP Api");


			if (XMLresponse.contains("Success")||XMLresponse.contains("Your attempt limit has been exhausted")) {
				System.out.println("Pass");
				logger.log(LogStatus.PASS, "Response is Success",
						logger.addScreenCapture(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+ "/ValidateOTP." + timestamp() + ".png"));
			} else {
				System.out.println("Fail");
				logger.log(LogStatus.FAIL, "Failed",
						logger.addScreenCapture(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+ "/ValidateOTP." + timestamp() + ".png"));
			}
			report.endTest(logger);
			report.flush();
			}
			driver.close();
		}
		
		
}
