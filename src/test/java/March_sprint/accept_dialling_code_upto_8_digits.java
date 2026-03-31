package March_sprint;

import java.io.IOException;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import com.lpaas.utils.CommonUtils;

import jxl.Workbook;
import jxl.read.biff.BiffException;


public class accept_dialling_code_upto_8_digits extends CommonUtils {
	
	@Test(priority=1)
  public void accept_dialling_code_upto_8_digit () throws InterruptedException, BiffException, IOException{
	
		openbrowser(Dynamicbrowser);
		CMSLogin();
		//thread();
	driver.findElement(By.xpath("//*[contains(text(),'Masters')]")).click();
	thread();
	driver.findElement(By.xpath("//*[@name='ctl00$ContentPlaceHolder1$txtSearch']")).sendKeys("RevalOmin");
	thread();
	driver.findElement(By.xpath("//*[@value='Search']")).click();	
	thread();
	driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_gvCountries_ctl02_lnkbtnEdit']")).click();	
	wb = Workbook.getWorkbook(f);
	s=wb.getSheet(0);
	for (int i = 1; i <=2; i++){
		
		
		
		
		
		
		
	}
	
//	
	}
	
}
	
	
	


