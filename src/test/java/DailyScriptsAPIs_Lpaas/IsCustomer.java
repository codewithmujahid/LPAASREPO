package DailyScriptsAPIs_Lpaas;

import java.io.File;
import java.io.IOException;
import java.io.StringReader;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.apache.commons.io.FileUtils;
import org.json.JSONException;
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

public class IsCustomer extends CommonUtils {
	public String data = path + "IsCustomerXMLdata.xls";
	public String MasterData = path + "MasterData.xls";
	public ExtentReports report = new ExtentReports("ExtentReports/" + programcode + "/IsCustomer.html");
	public ExtentTest logger = report.startTest("IsCustomer API");

	@Test(priority = 0)
	public void isCustomer() throws IOException, BiffException, JSONException, InterruptedException, SAXException,
			ParserConfigurationException {
		// Reading SecurityToken,store code and user name From Excel
		f = new File(data);
		wb = Workbook.getWorkbook(f);
		s = wb.getSheet(0);
		openbrowser(Dynamicbrowser);
		for (int i = 1; i < s.getRows(); i++) {
			driver.get(APIURL);
			Select dropdown = new Select(driver.findElement(By.xpath("//*[@id='ddlSelectMethods']")));
			dropdown.selectByVisibleText("IsCustomer");
			Actions a = new Actions(driver);
			a.sendKeys(Keys.TAB, "<Request>").build().perform();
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
			a.sendKeys(Keys.INSERT, s.getCell(0, 1).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</UserName>").build().perform();
			a.sendKeys(Keys.ENTER, "<StoreCode>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(2, 1).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</StoreCode>").build().perform();
			a.sendKeys(Keys.ENTER, "<EasyId>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(4, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</EasyId>").build().perform();
			a.sendKeys(Keys.ENTER, "</Request>").build().perform();

			driver.findElement(By.xpath("//*[@id='btnSubmit']")).click();
			File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(src, new File(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+ "/IsCustomer." + timestamp() + ".png"));
			String XMLresponse = driver.findElement(By.xpath("//*[@id='txtResponse']")).getText();
			System.out.println(XMLresponse);
			System.out.println("IsCustomer API");
			DocumentBuilder builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
			  InputSource sr = new InputSource();
			  sr.setCharacterStream(new StringReader(XMLresponse));
			  org.w3c.dom.Document doc = builder.parse(sr);
			  try {
				  String Email = doc.getElementsByTagName("Email").item(0).getTextContent();
				  System.out.println("Email:"+Email);
				  String Mobile = doc.getElementsByTagName("Mobile").item(0).getTextContent();
				  System.out.println("Mobile NO:"+Mobile);
				  String ClientID = doc.getElementsByTagName("ClientID").item(0).getTextContent();
				  System.out.println("ClientID:"+ClientID);
				  String MembershipCardNumber = doc.getElementsByTagName("MembershipCardNumber").item(0).getTextContent();
				  System.out.println("MembershipCardNumber:"+MembershipCardNumber);
			} catch (Exception e) {
				// TODO: handle exception
			}
			if (XMLresponse.contains("Success")) {
				System.out.println("Pass");
				logger.log(LogStatus.PASS, "Success",
						logger.addScreenCapture(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+ "/IsCustomer." + timestamp() + ".png"));
			} else {
				System.out.println("Fail");
				logger.log(LogStatus.FAIL, "Failed",
						logger.addScreenCapture(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+ "/IsCustomer." + timestamp() + ".png"));
			}
			report.endTest(logger);
			report.flush();
		}
		driver.close();
	}
}