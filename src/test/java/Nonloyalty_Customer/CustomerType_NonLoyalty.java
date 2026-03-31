package Nonloyalty_Customer;

import org.testng.annotations.Test;

import com.elements.NonLoyalty_Customer_Elements;
import com.lpaas.utils.CommonUtils;

import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import org.openqa.selenium.By;



public class CustomerType_NonLoyalty extends CommonUtils {
    public NonLoyalty_Customer_Elements elements;
	@Test
	public void Login_Admin() throws Exception {
		openbrowser("chrome");
		ProgramLogin();
		driver.get("https://soch.erstaging.com/Partner/AddCustomerType.aspx");
		thread();
		elements.Publish.click();
		elements.CustomerType.sendKeys("RegisteredCustomer");
		elements.Action.click();
		elements.Registered.click();
		
	
	
	
	
	
	
	
	

	
	
	
	
	
	

}
}