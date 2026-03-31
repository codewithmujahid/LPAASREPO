package DailyScriptsAPIs_Lpaas;

import java.io.File;
import java.io.IOException;
import jxl.Workbook;
import jxl.read.biff.BiffException;
import jxl.write.Label;
import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;
import jxl.write.WriteException;
import jxl.write.biff.RowsExceededException;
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

public class EasyPointsAccrual01 extends CommonUtils {
	public String data = path + "EasyPointsAccrualXMLdata.xls";
	public String MasterData = path + "MasterData.xls";
	public String Reuse = path + "Reuse.xls";
	public ExtentReports report = new ExtentReports("ExtentReports/" + programcode + "/EasyPointsAccrual01.html");
	public ExtentTest logger = report.startTest("EasyPointsAccrual");
	@Test
	public void beforeMethod()
			throws BiffException, IOException, RowsExceededException, WriteException, InterruptedException {
		f = new File(data);
		wb = Workbook.getWorkbook(f);
		s = wb.getSheet(0);
		openbrowser(Dynamicbrowser);
		for (int i = 1; i < s.getRows(); i++) {
			driver.get(APIURL);
			Select dropdown = new Select(driver.findElement(By.xpath("//*[@id='ddlSelectMethods']")));
			dropdown.selectByVisibleText("EasyPointsAccrual");
			Actions a = new Actions(driver);
			a.sendKeys(Keys.TAB, "<Request>").build().perform();
			// Reading data from MasterData Excel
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
			f = new File(path + "Reuse.xls");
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
			// Reading data from Reuse Excel
			f = new File(Reuse);
			wb = Workbook.getWorkbook(f);
			s = wb.getSheet(0);
			a.sendKeys(Keys.ENTER, "<TransactionCode>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(0, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</TransactionCode>").build().perform();
			f = new File(data);
			wb = Workbook.getWorkbook(f);
			s = wb.getSheet(0);
			a.sendKeys(Keys.ENTER, "<Amount>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(4, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</Amount>").build().perform();
			a.sendKeys(Keys.ENTER, "<TransactionDate>").build().perform();
			a.sendKeys(Keys.INSERT, time).build().perform();
			a.sendKeys(Keys.INSERT, "</TransactionDate>").build().perform();
			a.sendKeys(Keys.ENTER, "<ActivityCode>").build().perform();
			a.sendKeys(Keys.INSERT, ActivityOffer).build().perform();
			a.sendKeys(Keys.INSERT, "</ActivityCode>").build().perform();
			a.sendKeys(Keys.ENTER, "<TransactionDescription>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(7, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</TransactionDescription>").build().perform();
			a.sendKeys(Keys.ENTER, "<EasyPoints>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(9, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</EasyPoints>").build().perform();
			a.sendKeys(Keys.ENTER, "<Activities>").build().perform();
			a.sendKeys(Keys.ENTER, "<Activity>").build().perform();
			a.sendKeys(Keys.ENTER, "<ActivityName>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(12, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</ActivityName>").build().perform();
			a.sendKeys(Keys.ENTER, "<Quantity>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(13, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</Quantity>").build().perform();
			a.sendKeys(Keys.ENTER, "<ActivityCode>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(14, i).getContents()).build().perform();
			a.sendKeys(Keys.ENTER, "</ActivityCode>").build().perform();
			a.sendKeys(Keys.ENTER, "</Activity>").build().perform();
			a.sendKeys(Keys.ENTER, "</Activities>").build().perform();
			a.sendKeys(Keys.ENTER, "</Request>").build().perform();
			driver.findElement(By.xpath("//*[@id='btnSubmit']")).click();
			File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(src,
					new File(Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+ "/EasyPointsAccrual01." + timestamp() + ".png"));
			String JSONresponse = driver.findElement(By.xpath("//*[@id='txtResponse']")).getText();
			System.out.println(JSONresponse);
			System.out.println("EasyPointsAccrual Api");
			/*
			 * JSONObject jsonObj = new JSONObject(JSONresponse); String JSONtag =
			 * jsonObj.getString("ReturnMessage"); System.out.println(JSONtag);
			 */

			if (JSONresponse.contains("Success")) {
				System.out.println("Pass");
				logger.log(LogStatus.PASS, "Response is Success", logger.addScreenCapture(
						Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+ "/EasyPointsAccrual01." + timestamp() + ".png"));
			} else {
				System.out.println("Fail");
				logger.log(LogStatus.FAIL, "Failed", logger.addScreenCapture(
						Excels.Screenshots+"/"+programcode+"/"+Executiontype+"/"+CalenderToday1()+ "/EasyPointsAccrual01." + timestamp() + ".png"));
			}
			report.endTest(logger);
			report.flush();

		}
		driver.close();
	}
}