package Aug_sprint;

import java.io.IOException;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.xml.xpath.XPath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.lpaas.utils.CommonUtils;

import jxl.read.biff.BiffException;

public class Enrollment_report extends CommonUtils {
	
	
	
	@Test(priority=0)	
	public void Enroll_All_list() throws Exception {
		openbrowser("chrome");
		ProgramLogin();
	//	Enroll_MemberReport();
		driver.get("https://soch.erstaging.com/Partner/ViewEnrollmentReport.aspx");
		 scrolldown(200);
		Thread.sleep(2000);
		driver.findElement(By.xpath("//*[@id=\"ctl00_ContentPlaceHolder1_lbtnSearch\"]")).click();
		 scrolldown(200);
		Thread.sleep(2000);
		/*
		 * thread(); WebElement Error = driver.findElement(By.xpath(
		 * "//*[@id='ctl00_ContentPlaceHolder1_lblAccrualSuccess']")); if
		 * (Error.isDisplayed()) {
		 * PassScreenshot(driver,"Storepanel/Accrual","Success"); } else {
		 * FailScreenshot(driver,"Storepanel/Accrual","Failed"); }
		 */	
		 
		
}
	@Test(priority=0)
	public void Enroll_member_Check() throws Exception {
		Thread.sleep(2000);
		driver.navigate().refresh();
		driver.findElement(By.xpath("//*[@name=\"ctl00$ContentPlaceHolder1$txtEasyId\"]")).sendKeys("9527718788");
		driver.findElement(By.xpath("//*[@id=\\\"ctl00_ContentPlaceHolder1_lbtnSearch\\\"]")).click();
	
	}
	public void date01() throws Exception {
		Thread.sleep(2000);
		driver.navigate().refresh();
		CalenderYesterday();
	
	}


	


}
	
	
