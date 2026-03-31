package SpamingRule;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import com.lpaas.utils.CommonUtils;

import jxl.read.biff.BiffException;

public class Add_SpamingRule extends CommonUtils {
	public String Tag_apis="wsResendCouponOTP";
	@Test(priority = 0)
	public void CMS() throws InterruptedException, BiffException, IOException {
		openbrowser(Dynamicbrowser);
		CMSLogin();
		thread();
		
		// scrolldown(1400);
	}

	@Test(priority = 1)
	public void Add_Spamming_Rule() throws BiffException,InterruptedException, IOException {
		
	driver.findElement(By.xpath("//*[@class='inner_small_box_btn']")).click();
	driver.findElement(By.xpath("//*[@name='ctl00$ContentPlaceHolder1$chkPublished']")).click();
	driver.findElement(By.xpath("//*[@name=\"ctl00$ContentPlaceHolder1$txtRuleName\"]")).sendKeys("Soch"); 
	driver.findElement(By.xpath("//*[@name='ctl00$ContentPlaceHolder1$txtTimeInterval']")).sendKeys("3");
	driver.findElement(By.xpath("//*[@name='ctl00$ContentPlaceHolder1$txtCount']")).sendKeys("2");
    driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_imgDropDown']")).click();
    driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_chkSelectAllPolicy']")).click();
  
    Thread.sleep(5000);
    Thread.sleep(5000);
    scrolldown(100);
     
    driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_imgLoyaltyProgramDropDown']")).click();
    driver.findElement(By.xpath("//*[@for='ctl00_ContentPlaceHolder1_cblLoyaltyProgramPolicy_4']")).click();
    scrolldown(100);
    Thread.sleep(5000);
     
     driver.findElement(By.xpath("//*[@title='Save&Close ']")).click();
     }
	@Test(priority = 1) 
	public void GenerateOTP() throws BiffException {
		
	}
   }



	






