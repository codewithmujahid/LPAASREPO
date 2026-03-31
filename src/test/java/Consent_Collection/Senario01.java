package Consent_Collection;

import java.io.File;
import java.io.IOException;
import java.io.StringReader;
import java.util.List;

import javax.swing.JOptionPane;
import javax.xml.crypto.dsig.XMLObject;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.RandomStringUtils;
import org.json.JSONException;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

import com.elements.Consentalert_Element;
import com.elements.Tier_Spilt_Elements;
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

public class Senario01 extends CommonUtils {
	public String data = path + "Consent/ConsentRequest.xls";
	public String MasterData = path + "Consent/MasterData.xls";
	public String Reuse = path + "Consent/Reuse.xls";
	public ExtentReports report = new ExtentReports("ExtentReports/" + programcode + "/CaptureConsentRequest.html");
	public ExtentTest logger = report.startTest("CaptureConsentRequest");
	public ExtentReports report1 = new ExtentReports("ExtentReports/" + programcode + "/ConsentRespon.html");
	public ExtentTest logger1 = report1.startTest("ConsentRespon");
	public Consentalert_Element elements;
	//Before executing this Script Please Execute RegisterAccount01 Api and Check from Cms All consent Check box are selected and Alert are created or not 
	@Test(priority = 0)
	public void Setting() throws IOException, BiffException, JSONException, InterruptedException, ParserConfigurationException, SAXException {
		openbrowser(Dynamicbrowser);
		CMSLogin();
		thread();
		elements = PageFactory.initElements(driver, Consentalert_Element.class);
		elements.Program_Search.sendKeys(ProgramCode);
		elements.Loyaltyserach.click();
		thread();
		thread();
		driver.findElement(By.xpath("//*[@name='ctl00$ContentPlaceHolder1$btnSearch']")).click();
		thread();
		elements.Selecting_Program.click();
		thread();
		scrollIntoView(elements.Consent_Collection);
		if (elements.Consent_Collection.isSelected()) {
			System.out.println("Consnet is Selected");
			}else {
				elements.Consent_Collection.click();
				driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlConsentIdentifier']")).click();
				driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_chkSelectAllPolicy']")).click();
				for (int i =1; i <= 5; i++) {
					
					
					List<WebElement> All_identifier =driver.findElements(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_cblConsentModulePoints']/tbody//td"));
					System.out.println(All_identifier);
				}
				driver.findElement(By.xpath("//*[@for='ctl00_ContentPlaceHolder1_cblConsentModulePoints_0']")).click();
				
				
				
			
				
				
				
			}
		
		
		
		
		
		
		
		
		
		
		
		
	}

   //   @Test(priority = 1)
	public void ConsentRequest() throws IOException, BiffException, JSONException, InterruptedException, ParserConfigurationException, SAXException {

		f = new File(data);
		wb = Workbook.getWorkbook(f);
		s = wb.getSheet(0);
		openbrowser(Dynamicbrowser);
		for (int i = 1; i < s.getRows(); i++) {
			driver.get(APIURL);
			Select dropdown = new Select(driver.findElement(By.xpath("//*[@id='ddlSelectMethods']")));
			dropdown.selectByVisibleText("CaptureConsentRequest");
			Actions a = new Actions(driver);
			f = new File(data);
			wb = Workbook.getWorkbook(f);
			s = wb.getSheet(0);
			a.sendKeys(Keys.TAB, "<Request>").build().perform();
			f = new File(MasterData);
			wb = Workbook.getWorkbook(f);
			s = wb.getSheet(0);
			a.sendKeys(Keys.ENTER, "<SecurityToken>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(1, 1).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</SecurityToken>").build().perform();
			a.sendKeys(Keys.ENTER, "<UserName>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(0, 1).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</UserName>").build().perform();
			f = new File(Reuse);
			wb = Workbook.getWorkbook(f);
			s1 = wb.getSheet(0);
			a.sendKeys(Keys.ENTER, "<MobileNo>").build().perform();
			a.sendKeys(Keys.INSERT,s1.getCell(1,1).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</MobileNo>").build().perform();
			f = new File(MasterData);
			wb = Workbook.getWorkbook(f);
			s = wb.getSheet(0);
			a.sendKeys(Keys.ENTER, "<StoreCode>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(2, 1).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</StoreCode>").build().perform();
			a.sendKeys(Keys.ENTER, "<CountryCode>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(3, 1).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</CountryCode>").build().perform();
			a.sendKeys(Keys.ENTER, "<ConsentDateTime>").build().perform();
			a.sendKeys(Keys.INSERT, ConsentDateTime).build().perform();
			a.sendKeys(Keys.INSERT, "</ConsentDateTime>").build().perform();
			f = new File(data);
			wb = Workbook.getWorkbook(f);
			s = wb.getSheet(0);
			a.sendKeys(Keys.ENTER, "<TouchPoint>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(0, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</TouchPoint>").build().perform();
			a.sendKeys(Keys.ENTER, "</Request>").build().perform();
			driver.findElement(By.xpath("//*[@id='btnSubmit']")).click();
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(src, new File(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+ "/CaptureConsentRequest." + timestamp() + ".png"));
			String XMLresponse = driver.findElement(By.xpath("//*[@id='txtResponse']")).getText();
			System.out.println(XMLresponse);
			//JSONObject jsonObj = new JSONObject(XMLresponse);
			  DocumentBuilder builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
			  InputSource sr = new InputSource();
			  sr.setCharacterStream(new StringReader(XMLresponse));
			  org.w3c.dom.Document doc = builder.parse(sr);
			  String RequestID = doc.getElementsByTagName("RequestID").item(0).getTextContent();
			  System.out.println(RequestID);
			  System.out.println("MobileNumber"+s1.getCell(1,1));
			  System.out.println("CaptureConsentRequest Api ");
			try {
//				String Requestid = RequestID.getString("RequestID");
//				System.out.println(Requestid);
				File f1 = new File(Reuse);
				Workbook wb1 = Workbook.getWorkbook(f1);
				WritableWorkbook wbb1 = Workbook.createWorkbook(f1, wb1);
				WritableSheet ws1 = wbb1.getSheet(0);
				Label result = new Label(0, i, RequestID);
				ws1.addCell(result);
				wbb1.write();
				wbb1.close();
			} catch (Exception e) {
				// TODO: handle exception
			}
			if (XMLresponse.contains("Success")) {
				System.out.println("Pass");
				logger.log(LogStatus.PASS, "Response is Success",
						logger.addScreenCapture(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+ "/CaptureConsentRequest." + timestamp() + ".png"));
			} else {
				System.out.println("Fail");
				logger.log(LogStatus.FAIL, "Failed",
						logger.addScreenCapture(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+ "/CaptureConsentRequest." + timestamp() + ".png"));
			}
			report.endTest(logger);
			report.flush();
		}
		driver.close();
	}
//	@Test(priority = 2)
	public void wsConsentRespons() throws IOException, BiffException, JSONException, InterruptedException, ParserConfigurationException, SAXException {

		f = new File(MasterData);
		wb = Workbook.getWorkbook(f);
		s = wb.getSheet(0);
		openbrowser(Dynamicbrowser);
		for (int i = 1; i < s.getRows(); i++) {
			driver.get(APIURL);
			Select dropdown = new Select(driver.findElement(By.xpath("//*[@id='ddlSelectMethods']")));
			dropdown.selectByVisibleText("CaptureConsentResponse");
			Actions a = new Actions(driver);
			f = new File(MasterData);
			wb = Workbook.getWorkbook(f);
			s = wb.getSheet(0);
			a.sendKeys(Keys.TAB, "<Request>").build().perform();
			a.sendKeys(Keys.ENTER, "<SecurityToken>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(1, 1).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</SecurityToken>").build().perform();
			a.sendKeys(Keys.ENTER, "<UserName>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(0, 1).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</UserName>").build().perform();
			a.sendKeys(Keys.ENTER,"<CountryCode>").build().perform();
			a.sendKeys(Keys.INSERT,s.getCell(3,1).getContents()).build().perform();
	        a.sendKeys(Keys.INSERT,"</CountryCode>").build().perform();
	        
			f = new File(Reuse);
			wb = Workbook.getWorkbook(f);
			s1 = wb.getSheet(0);
			a.sendKeys(Keys.ENTER, "<MobileNo>").build().perform();
			a.sendKeys(Keys.INSERT,s1.getCell(1,1).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</MobileNo>").build().perform();
			a.sendKeys(Keys.ENTER, "<RequestID>").build().perform();
			a.sendKeys(Keys.INSERT,s1.getCell(0, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</RequestID>").build().perform();
			f = new File(MasterData);
			wb = Workbook.getWorkbook(f);
			s = wb.getSheet(0);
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
			FileUtils.copyFile(src, new File(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+ "/CaptureConsentResponse." + timestamp() + ".png"));
			String XMLresponse = driver.findElement(By.xpath("//*[@id='txtResponse']")).getText();
			System.out.println(XMLresponse);
			 System.out.println("CaptureConsentResponse Api");
			
			
              if (XMLresponse.contains("Thank you. Your consent has been captured")) {
				System.out.println("Pass");
				logger.log(LogStatus.PASS, "Thank you. Your consent has been captured",
						logger.addScreenCapture(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+ "/CaptureConsentResponse." + timestamp() + ".png"));
			} else {
				System.out.println("Fail");
				logger.log(LogStatus.FAIL, "Failed",
						logger.addScreenCapture(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+ "/CaptureConsentResponse." + timestamp() + ".png"));
			}
			report1.endTest(logger1);
			report1.flush();
		}
		
		driver.close();
	}
}