package JanPach;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import com.lpaas.utils.CommonUtils;
import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;

import jxl.Workbook;
import jxl.read.biff.BiffException;
import jxl.write.WriteException;
import jxl.write.biff.RowsExceededException;

public class Getcoupon_offer_details extends CommonUtils {
	public String data = path + "Get Coupon Offer Details.xls";
	public String MasterData = path + "MasterData.xls";

	public ExtentReports report = new ExtentReports("ExtentReports/" + programcode + "/Get Coupon Offer Details.html");
	public ExtentTest logger = report.startTest("Get Coupon Offer Details"); 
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
				dropdown.selectByVisibleText("EasyPointsAccrualEOSS");
				Actions a = new Actions(driver);
				a.sendKeys(Keys.TAB, "<Request>").build().perform();
				a.sendKeys(Keys.ENTER, "<EasyId>").build().perform();
				a.sendKeys(Keys.INSERT, s.getCell(0, i).getContents()).build().perform();
				a.sendKeys(Keys.INSERT, "</EasyId>").build().perform();
}
}}