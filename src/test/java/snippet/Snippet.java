package snippet;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.sikuli.script.Key;

import com.github.dockerjava.api.model.Driver;



public class Snippet {
	//Write the Code Snippet for Explicit Wait?
	WebDriver driver;
	
	public void mujahid() {
		
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	//	WebDriverWait wait1 =new WebDriverWait(driver, Duration.ofSeconds(10));
		
		
		
		WebElement  mujahid = driver.findElement(By.xpath("Mujahid"));
	//	wait1.until(ExpectedConditions.visibilityOfElementLocated(mujahid));
		
		driver.switchTo().alert().accept();
		Actions a=new Actions(driver);
		a.moveToElement(mujahid);
		a.sendKeys(Key.ENTER).perform();
		a.sendKeys(Key.SHIFT).perform();

		
		
		
		
		
		
		
		
	}
	
}
	
		
		
		
		
		
		
		
		
		
		
		
		
		 
	
	
	
	
	
	
	
	
	

	
