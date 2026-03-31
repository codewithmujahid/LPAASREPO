package google;

import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import com.google.common.io.Files;
import com.lpaas.utils.CommonUtils;

import jxl.read.biff.BiffException;

public class screenshot extends CommonUtils{
	String Path="H:\\ScreenShot\\sample.png";
	String Path1="H:\\ScreenShot\\sample.png";
	

	@Test

	public void screenshots() throws BiffException, InterruptedException, IOException {
		
		
//       openbrowser(Dynamicbrowser);
//       
//       driver.get("https://www.amazon.in");
//       
//       File f=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
//       Files.copy(f, new File(Path));
//       
//       driver.findElement(By.xpath("(//*[@class='a-size-small a-color-base truncate-2line'])[1]")).click();
//       Files.copy(f, new File(Path1));
//       
//       driver.close();
		
		System.setProperty("Webdriver.chrome.driver", "path");
		ChromeDriver driver= new ChromeDriver();
		driver.get("http//:www.google.com");
		
		driver.manage().window().maximize();
		
		//implicitily wait
		
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		
		
		WebDriverWait wait=new WebDriverWait(driver,10);
		//WebElement element=wait.until(ExpectedConditions.elementToBeClickable("Xpath"));
		
		//input[@contain(src,'submit')]
		
		Alert a=driver.switchTo().alert();
		a.dismiss();
		
		
		
	}
	

	
	
	
	
	
		
			
			
		
		 
		
	

}
