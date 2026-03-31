package DailyScriptsAPIs_Lpaas;

import java.io.File;
import java.io.IOException;
import java.io.StringReader;

import javax.swing.JOptionPane;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import jxl.Workbook;

import jxl.read.biff.BiffException;
import jxl.write.Label;
import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;
import jxl.write.WriteException;
import jxl.write.biff.RowsExceededException;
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
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

import com.lowagie.text.Element;
import com.lpaas.utils.CommonUtils;
import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

import Excels.Excels;

public class GetValidRedemptionTransaction extends CommonUtils {
	public String data = path + "CheckForEasyPointsRedemptionXMLdata.xls";
	public String MasterData = path + "MasterData.xls";
	public String Reuse = path + "Reuse.xls";
	public ExtentReports report = new ExtentReports(
			"ExtentReports/" + programcode + "/GetValidRedemptionTransaction.html");
	public ExtentTest logger = report.startTest("GetValidRedemptionTransaction");

	@Test(priority = 1)
	public void CheckForEasyPointsRedemption() throws BiffException, IOException, RowsExceededException, WriteException,
			JSONException, InterruptedException, Exception {

		f = new File(data);
		wb = Workbook.getWorkbook(f);
		s = wb.getSheet(0);
		openbrowser(Dynamicbrowser);
		for (int i = 1; i < s.getRows(); i++) {
			driver.get(APIURL);
			Select dropdown = new Select(driver.findElement(By.xpath("//*[@id='ddlSelectMethods']")));
			dropdown.selectByVisibleText("CheckForEasyPointsRedemption");
			Actions a = new Actions(driver);
			a.sendKeys(Keys.TAB, "<Request>").build().perform();
			f = new File(MasterData);
			wb = Workbook.getWorkbook(f);
			s = wb.getSheet(0);
			a.sendKeys(Keys.ENTER, "<UserName>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(0, 1).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</UserName>").build().perform();
			a.sendKeys(Keys.ENTER, "<SecurityToken>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(1, 1).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</SecurityToken>").build().perform();
			a.sendKeys(Keys.ENTER, "<StoreCode>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(2, 1).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</StoreCode>").build().perform();
			a.sendKeys(Keys.ENTER, "<CountryCode>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(3, 1).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</CountryCode>").build().perform();
			a.sendKeys(Keys.ENTER, "<EasyId>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(4, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</EasyId>").build().perform();
			f = new File(Reuse);
			wb = Workbook.getWorkbook(f);
			s = wb.getSheet(0);
			WritableWorkbook wbb = Workbook.createWorkbook(f, wb);
			WritableSheet ws = wbb.getSheet(0);
			String s4 = s.getCell(0, i).getContents();
			long y = Long.parseLong(s4);
			long l = ++y;
			System.out.println(l);
			s4 = Long.toString(l);
			Label result = new Label(0, i, s4);
			ws.addCell(result);
			wbb.write();
			wbb.close();
			f = new File(Reuse);
			wb = Workbook.getWorkbook(f);
			s = wb.getSheet(0);
			a.sendKeys(Keys.ENTER, "<TransactionCode>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(0, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</TransactionCode>").build().perform();
			f = new File(data);
			wb = Workbook.getWorkbook(f);
			s = wb.getSheet(0);
			a.sendKeys(Keys.ENTER, "<RedemptionDate>").build().perform();
			a.sendKeys(Keys.INSERT, time).build().perform();
			a.sendKeys(Keys.INSERT, "</RedemptionDate>").build().perform();
			a.sendKeys(Keys.ENTER, "<Amount>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(5, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</Amount>").build().perform();
			a.sendKeys(Keys.ENTER, "<RedemptionType>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(6, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</RedemptionType>").build().perform();
			a.sendKeys(Keys.ENTER, "<EasyPoints>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(7, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</EasyPoints>").build().perform();
			a.sendKeys(Keys.ENTER, "<ActivityCode>").build().perform();
			a.sendKeys(Keys.INSERT, RedemptionOffer).build().perform();
			a.sendKeys(Keys.INSERT, "</ActivityCode>").build().perform();
			a.sendKeys(Keys.ENTER, "<TransactionDescription>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(9, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</TransactionDescription>").build().perform();
			a.sendKeys(Keys.ENTER, "<UserName>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(10, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</UserName>").build().perform();
			a.sendKeys(Keys.ENTER, "<Activities>").build().perform();
			a.sendKeys(Keys.INSERT, "</Activities>").build().perform();
			a.sendKeys(Keys.ENTER, "</Request>").build().perform();
			driver.findElement(By.xpath("//*[@id='btnSubmit']")).click();
			String JSONresponse = driver.findElement(By.xpath("//*[@id='txtResponse']")).getText();
			System.out.println(JSONresponse);
			JSONObject jsonObj =	XML.toJSONObject(JSONresponse);
			//JSONObject jsonObj = new JSONObject(JSONresponse);
//			String JSONtag = jsonObj.getString("ReturnMessage>");
//			System.out.println(JSONtag);
			DocumentBuilder builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
			  InputSource sr = new InputSource();
			  sr.setCharacterStream(new StringReader(JSONresponse));
			  org.w3c.dom.Document doc = builder.parse(sr);
			  String msg = doc.getElementsByTagName("ReturnMessage").item(0).getTextContent();
			  System.out.println(msg);
			if (msg.contains("Success")) {
				System.out.println("Pass");
			} else {
				System.out.println("Fail");
			}
			try {
				 String Points = doc.getElementsByTagName("EasyPoints").item(0).getTextContent();
				  System.out.println(Points);

				File f = new File(Reuse);
				Workbook wb = Workbook.getWorkbook(f);
				WritableWorkbook wbb1 = Workbook.createWorkbook(f, wb);
				WritableSheet ws1 = wbb1.getSheet(0);
				Label result2 = new Label(7, 1, Points);
				ws1.addCell(result2);
				wbb1.write();
				wbb1.close();
			} catch (Exception e) {
				System.out.println(e);
			}
		}
	}

	@Test(priority = 2)
	public void ConfirmEasyPointsRedemption() throws Exception {
		f = new File(data);
		wb = Workbook.getWorkbook(f);
		s = wb.getSheet(0);
		for (int i = 1; i < s.getRows(); i++) {
			driver.get(APIURL);
			Select dropdown = new Select(driver.findElement(By.xpath("//*[@id='ddlSelectMethods']")));
			dropdown.selectByVisibleText("ConfirmEasyPointsRedemption");
			Actions a = new Actions(driver);
			a.sendKeys(Keys.TAB, "<Request>").build().perform();
			f = new File(MasterData);
			wb = Workbook.getWorkbook(f);
			s = wb.getSheet(0);
			a.sendKeys(Keys.ENTER, "<UserName>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(0, 1).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</UserName>").build().perform();
			a.sendKeys(Keys.ENTER, "<SecurityToken>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(1, 1).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</SecurityToken>").build().perform();
			a.sendKeys(Keys.ENTER, "<StoreCode>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(2, 1).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</StoreCode>").build().perform();
			a.sendKeys(Keys.ENTER, "<CountryCode>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(3, 1).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</CountryCode>").build().perform();
			a.sendKeys(Keys.ENTER, "<EasyId>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(4, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</EasyId>").build().perform();
			// Takes TransactionCode from Reuse file
			f = new File(Reuse);
			wb = Workbook.getWorkbook(f);
			s = wb.getSheet(0);
			a.sendKeys(Keys.ENTER, "<TransactionCode>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(0, i).getContents()).build().perform();
			// Takes data from ConfirmEasyPointsRedemption file
			f = new File(data);
			wb = Workbook.getWorkbook(f);
			s = wb.getSheet(0);
			a.sendKeys(Keys.INSERT, "</TransactionCode>").build().perform();
			try {
				// To open a input box
				otp = JOptionPane.showInputDialog("Enter CODE Here");
				Thread.sleep(1000);
				Thread.sleep(2000);
			} catch (Exception e) {
				// TODO: handle exception
			}
			a.sendKeys(Keys.ENTER, "<RedemptionCode>").build().perform();
			a.sendKeys(Keys.INSERT, otp).build().perform();
			a.sendKeys(Keys.INSERT, "</RedemptionCode>").build().perform();
			a.sendKeys(Keys.ENTER, "</Request>").build().perform();
			driver.findElement(By.xpath("//*[@id='btnSubmit']")).click();
			String JSONresponse = driver.findElement(By.xpath("//*[@id='txtResponse']")).getText();
			System.out.println(JSONresponse);
			
			JSONObject jsonObj = XML.toJSONObject(JSONresponse);
//			JSONObject jsonObj = new JSONObject(JSONresponse);
//			String JSONtag = jsonObj.getString("ReturnMessage");
//			System.out.println(JSONtag);
			DocumentBuilder builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
			  InputSource sr = new InputSource();
			  sr.setCharacterStream(new StringReader(JSONresponse));
			  org.w3c.dom.Document doc = builder.parse(sr);
			  String msg = doc.getElementsByTagName("ReturnMessage").item(0).getTextContent();
			  System.out.println(msg);
			  System.out.println("GetValidRedemptionTransaction");
			if (msg.contains("Success")) {
				System.out.println("Pass");
			} else {
				System.out.println("Fail");
			}
		}
	}

	@Test(priority = 3)
	public void VerifyRedeemptionTransaction() throws BiffException, IOException, JSONException,Exception {
		f = new File(data);
		wb = Workbook.getWorkbook(f);
		s = wb.getSheet(0);
		for (int i = 1; i < s.getRows(); i++) {
			driver.get(APIURL);
			Select dropdown = new Select(driver.findElement(By.xpath("//*[@id='ddlSelectMethods']")));
			dropdown.selectByVisibleText("GetValidRedemptionTransaction");
			Actions a = new Actions(driver);
			a.sendKeys(Keys.TAB, "<Request>").build().perform();
			f = new File(MasterData);
			wb = Workbook.getWorkbook(f);
			s = wb.getSheet(0);
			a.sendKeys(Keys.ENTER, "<UserName>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(0, 1).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</UserName>").build().perform();
			a.sendKeys(Keys.ENTER, "<SecurityToken>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(1, 1).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</SecurityToken>").build().perform();
			a.sendKeys(Keys.ENTER, "<StoreCode>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(2, 1).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</StoreCode>").build().perform();
			a.sendKeys(Keys.ENTER, "<CountryCode>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(3, 1).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</CountryCode>").build().perform();
			a.sendKeys(Keys.ENTER, "<MemberId>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(4, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</MemberId>").build().perform();
			f = new File(data);
			wb = Workbook.getWorkbook(f);
			s = wb.getSheet(0);
			a.sendKeys(Keys.ENTER, "<BillDate>").build().perform();
			a.sendKeys(Keys.INSERT, time).build().perform();
			a.sendKeys(Keys.INSERT, "</BillDate>").build().perform();
			a.sendKeys(Keys.ENTER, "<Points>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(5, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</Points>").build().perform();
			a.sendKeys(Keys.ENTER, "</Request>").build().perform();
			driver.findElement(By.xpath("//*[@id='btnSubmit']")).click();
			File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(src,
					new File(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+ "/GetValidRedemptionTransaction." + timestamp() + ".png"));
			String JSONresponse = driver.findElement(By.xpath("//*[@id='txtResponse']")).getText();
			System.out.println(JSONresponse);
			System.out.println("GetValidRedemptionTransaction Api ");
			
			JSONObject jsonObj=XML.toJSONObject(JSONresponse);
//			JSONObject jsonObj = new JSONObject(JSONresponse);
			try {
				JSONArray arr = jsonObj.getJSONArray("<ArrayOfRedemptionResponse>");
						
				  System.out.println(arr);
				for (int j = 0; j < arr.length(); j++) {
					
					String retnmsg = arr.getJSONObject(j).getString("<ReturnMessage>");
					System.out.println("Return Message:"+retnmsg);
					String validotp = arr.getJSONObject(j).getString("<IsOTPValid>");
					System.out.println("OTP:"+validotp);
					
					String OldBillID = arr.getJSONObject(j).getString("<OldBillID>");
					System.out.println("Old Bill ID:"+OldBillID);
					if (retnmsg.contains("Success")) {
						System.out.println("Pass");
						logger.log(LogStatus.PASS, "Response is Success", logger.addScreenCapture(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+ "/GetValidRedemptionTransaction." + timestamp() + ".png"));
					} else {
						System.out.println("Fail");
						logger.log(LogStatus.FAIL, " Failed", logger.addScreenCapture(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+ "/GetValidRedemptionTransaction." + timestamp() + ".png"));
					}
				}
			} catch (Exception e) {
				System.out.println(e);
			}
			report.endTest(logger);
			report.flush();
		}
		driver.close();
	}
}
