package Consent_Collection;

import java.io.File;
import java.io.IOException;
import java.util.List;

import javax.xml.parsers.ParserConfigurationException;

import org.apache.hc.core5.reactor.Command.Priority;
import org.json.JSONException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;
import org.xml.sax.SAXException;

import com.elements.Consentalert_Element;
import com.lpaas.utils.CommonUtils;
import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;


import jxl.Workbook;
import jxl.read.biff.BiffException;
import org.testng.annotations.Test;

public class create_consent_alert extends CommonUtils {

	public Consentalert_Element elements;
    public String data=path+"Consent/CreatingConsentAlert.xls";
	public ExtentReports report=new ExtentReports("ExtentReports/consent/"+programcode+"/Consent.html");
	public ExtentTest logger =report.startTest("Consent");
	@Test
	public void beforeMethod() throws BiffException, IOException, JSONException, InterruptedException, SAXException, ParserConfigurationException {

		f=new File(data);
		wb = Workbook.getWorkbook(f);
		s=wb.getSheet(0);    
		openbrowser(Dynamicbrowser);
		ProgramLogin();
		for (int i = 1; i < s.getRows(); i++) {
			
			elements = PageFactory.initElements(driver, Consentalert_Element.class);
			elements.SKIP_STORE.click();
			elements.COMMUNICATION.click();
			thread();
			elements.CONSENT_ALERT.click();
			thread();
			elements.SerachAlert.sendKeys(getExcelData(0, 1, s));
			elements.SEARCH_BUTTON.click();
			List<WebElement> AllAlertName=driver.findElements(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_divCommunicationTemplates']//tbody//tr[2]"));
			
			System.out.println("List of all Alert :" + AllAlertName.size());
			thread();
			for (int j = 1; j <= 1; j++) {
				String AlertName = driver
						.findElement(
								By.xpath("//*[@id='ctl00_ContentPlaceHolder1_divCommunicationTemplates']//tbody//tr[2]//td[1]"))
						.getText();
				System.out.println("Alert name:" + AlertName);
			//String AlertName=	
			
			//	if(AlertName) {
					
					
					
					
				}
			}
			
			
			
			
		/*	elements.ADD_ALERT.click();
			elements.PUBLISH.click();
			elements.ALERT_NAME_FIELD.sendKeys(getExcelData(0, 1, s));
			elements.ALERT_NAME_CODE.sendKeys(getExcelData(1, 1, s));
			CommonUtils.Thread_Sleep(2);
			driver.findElement(By.xpath("//*[@name=\"ctl00$ContentPlaceHolder1$ddlAlertType\"]")).click();
            elements.ALERT_TYPE.click();
            //Selecting Language 
            CommonUtils.Thread_Sleep(2);
            elements.LANGUAGE.click();
            //Selecting TouchPoint
            CommonUtils.Thread_Sleep(2);
            driver.findElement(By.xpath("//*[@name='ctl00$ContentPlaceHolder1$ddlTouchpoints']")).click();
            driver.findElement(By.xpath("//*[@name='ctl00$ContentPlaceHolder1$ddlTouchpoints']//option[text()='POS']")).click(); 
        	Thread.sleep(1000);
    		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_imgModeDropDown']")).click(); 
    		Thread.sleep(1000);
    		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_chkSelectAllModes']")).click();  
    		Thread.sleep(1000);
    		driver.findElement(By.linkText("Close")).click();
    		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lbtnSaveBottom']")).click();  
    		
		*/
		}

		}
//	}






















