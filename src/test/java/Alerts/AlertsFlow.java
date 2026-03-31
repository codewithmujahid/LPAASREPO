package Alerts;

import java.io.IOException;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import com.lpaas.utils.CommonUtils;

import jxl.read.biff.BiffException;
import jxl.write.WriteException;
import jxl.write.biff.RowsExceededException;

public class AlertsFlow extends CommonUtils
{
	//First you have to execute all apis then execute this script.
	public Select AlertType ;	

	@Test(priority = 1)
	public void Req_006() throws BiffException, InterruptedException, IOException, RowsExceededException, WriteException {
	    
		openbrowser(Dynamicbrowser);
		ProgramLogin();
		//Skip stores
		driver.findElement(By.id("ctl00_ContentPlaceHolder1_ucStorePopup_a2")).click();
		thread();
		//click on ProgramSettings tab
		driver.findElement(By.xpath("//*[@title='Program setting']")).click();
		thread();
		driver.findElement(By.xpath("//*[text()='Communication Alert Log']")).click();
		thread();
		Select Comm=new Select(driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlCommunicationType']")));
		Comm.selectByVisibleText("SMS");
		thread();
		driver.findElement(By.xpath("//*[@name='ctl00$ContentPlaceHolder1$txtStartDate']")).sendKeys(timed);
		AlertType = new Select(driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlAlertTypes']")));	
	    //Get all options
	    List<WebElement> dd = AlertType.getOptions();
	    //Get the length
	    System.out.println(dd.size());
	    // Loop to print one by one
	    for (int j = 1; j < dd.size(); j++) {
	   	System.out.println(j);
		AlertType = new Select(driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlAlertTypes']")));	
	    AlertType.selectByIndex(j);
	   String value = driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlAlertTypes']/option["+j+"]")).getText();
	    System.out.println("Alert Value:"+value);
	    thread();
	    driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtSearchWord']")).click();
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lbtnSearch']")).click();
		thread();
		try {
		WebElement response=driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_divCommunicationLog']/table/tbody/tr[2]/td[3]"));
		
		System.out.println(response);
		System.out.println(" AlertType.selectByIndex(j);");
		
		if(response.isDisplayed()){
			  PassScreenshot(driver, "AlertFlow/Req008"+j+"","Success");				  
		}	
		} catch (Exception e) {
			// TODO: handle exception
		      FailScreenshot(driver, "AlertFlow/Req008"+j+"","Failed");		  
		}	
	    }	
	}
	@AfterClass(alwaysRun = true)
	public void quitbrowser() {
		if (driver != null)
			driver.quit();
	}
}
