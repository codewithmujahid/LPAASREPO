
package com.lpaas.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.StringReader;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.RandomStringUtils;
import org.json.JSONException;
import org.json.JSONObject;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Parameters;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

import io.github.bonigarcia.wdm.WebDriverManager;
import jxl.Sheet;
import jxl.Workbook;
import jxl.read.biff.BiffException;
import jxl.write.Label;
import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;
import jxl.write.WriteException;
import jxl.write.biff.RowsExceededException;

public class CommonUtils {
	/*
	 * Before executing scripts ,need to change below steps
	 * 
	 * reportSavingPath & screenshotSavingPath value to be changed based on
	 * available location
	 */

	// If you want to Execute Script in Different Instances just You need to change, the PROGRAM CODE and uncomment the API URL Whatever you need

	   public String programcode = "Bata";
 	// Based on the Requirement you have uncomment the below Execution Type

      public String Executiontype= "Mobile";
    // public String Executiontype= "Email";
     //public String Executiontype= "MembershipCard";
    // public String Executiontype= "ClientID";
    // public String Executiontype= "Mobile+ClientID";
   //  public String Executiontype= "CommonExcles\\Shoppingoffer";
      // public String Executiontype= "CommonExcles";

	// Production API URL's

    // public String APIURL = "https://apacdemo.erlpaas.com/apiui/";
      // public String APIURL ="https://demo.erlpaas.com/apiui/";
   //    public String APIURL="https://demoloyalty.erlpaas.com/apiui";

	// UAT API URL's

    // public String APIURL = "https://soch.erstaging.com/apiui/";
	// public String APIURL = "https://looksclub.erstaging.com/apiui/";
   //  public String APIURL ="https://batasfdemo.erstaging.com/apiui/";
   
       
	// Preprod API URL's

        public String APIURL = "https://bataprod.erstaging.com/apiui/";
	//  public String APIURL = "https://philipsprod.erstaging.com/apiui";
	//  public String APIURL = "https://lenovoprod.erstaging.com/apiui";   
	 
       
	// Dev API URL
	  //public String APIURL=" http://lpaasdev.revalweb.com/apiui/";

	// Excel data

	// Production
    //   public String path ="E://Automation//LpaasXML//Production//" + programcode +"//" + Executiontype+"//";

	// UAT
      //public String path = "E://Automation//LpaasXML//uat//" + programcode + "//" + Executiontype+"//";

	// Pre-Prod
     	public String path ="E://Automation//LpaasXML//PreProd//" + programcode +"//"+ Executiontype+"//";

	// Dev
   //  public String path = "E://Automation//LpaasXML//" + programcode + "//"+ Executiontype+"//";

     
     //Admin Pannel URL(While executing UI Script then Use this )
  
       public static String ProgramUrl = "https://Soch.erstaging.com";
    // public static String ProgramUrl = "https://bataprod.erstaging.com";
     //public static String ProgramUrl = "https://demo.erlpaas.com";
     //public static String ProgramUrl = "https://apacdemo.erlpaas.com";

	public FileInputStream ip;
	public String Dynamicbrowser = "chrome";
	public String IssueCoupon = "CommonExcels/IssueCouponJSONdata.xls";
	public String RedeemCoupon = "CommonExcels/RedeemCouponJSONdata.xls";
	public String IssueGV = "CommonExcels/IssueGVJSONdata.xls";
	public String RedeemGV = "CommonExcels/RedeemGVJSONdata.xls";
	public String UseCoupon = "CommonExcels/UseCouponJSONdata.xls";
	public String UpdateCouponStatus = "CommonExcels/UpdateCouponStatusJSONdata.xls";
	public String UseGV = "CommonExcels/UseGVJSONdata.xls";
	public String UpdateGVStatus = "CommonExcels/UpdateGVStatusJSONdata.xls";
	public String CheckGVAvailability = "CommonExcels/CheckGVAvailabilityJSONdata.xls";
	public String EasyPointsAccrual = "CommonExcels/EasyPointsAccrualEOSSJSONdata.xls";
	public String SaveSKU = "CommonExcels/SaveSKUBillDetailsXMLdata.xls";
	public String EasyPointsAccrual1 = "CommonExcels/EasyPointsAccrualEOSSJSONdata1.xls";
	public String GetCustomerTransactionDetails = "CommonExcels/GetCustomerTransactionDetails.xls";
	public String SaveSKUBillDetails = "CommonExcels/SaveSKUBillDetailsXMLdata.xls";
	public String SaveSKUBillDetails1 = "CommonExcels/SaveSKUBillDetailsXMLdata1.xls";
	public String CheckForEasyPointsRedemption = "CommonExcels/CheckForEasyPointsRedemptionJSONdata.xls";
	public String ConfirmEasyPointsRedemption = "CommonExcels/ConfirmEasyPointsRedemptionJSONdata.xls";
	public String Reuse = "CommonExcels/Reuse.xls";
	public String GetAvailableCoupon = "CommonExcels/GetAvailableCouponJSONdata.xls";
	public String RegisterEasyAccount = "CommonExcels/RegisterAccountJSONdata.xls";
	public String ReleaseRedemptionPoints = "CommonExcels/ReleaseRedemptionPointsJSONdata.xls";
	// FKDIIssuance
	public String ConfirmOTP = "FKDirectIssuance/ConfirmOTPJSONdata.xls";
	public String CustomerAvailablePoints = "FKDirectIssuance/CustomerAvailablePointsJSONdata.xls";
	public String EasyPointRefund = "FKDirectIssuance/EasyPointRefund.xls";
	public String EasyPointsAccrual2 = "FKDirectIssuance/EasyPointsAccrualJSONdata.xls";
	public String FlatEasyPointsAccrual = "FKDirectIssuance/FlatEasyPointsAccrualJSONdata.xls";
	public String RegisterAccount = "FKDirectIssuance/RegisterAccountJSONdata.xls";
	// PatchSeptember2020
	public String IssueGV1 = "CommonExcels/IssueGVJSONdata1.xls";
	public String RedeemGV1 = "CommonExcels/RedeemGVJSONdata1.xls";
	public String IssueCoupon1 = "CommonExcels/IssueCouponJSONdata1.xls";
	public String RedeemCoupon1 = "CommonExcels/RedeemCouponJSONdata1.xls";
	public String UseCoupon1 = "CommonExcels/UseCouponJSONdata1.xls";
	public String UpdateCouponStatus1 = "CommonExcels/UpdateCouponStatusJSONdata1.xls";
	public String UseGV1 = "CommonExcels/UseGVJSONdata1.xls";
	public String UpdateGVStatus1 = "CommonExcels/UpdateGVStatusJSONdata1.xls";
	// PatchSeptember2019
	public String data = "CommonExcels/TC17001.xls";
	public String data1 = "CommonExcels/TC17002.xls";
	public String data2 = "CommonExcels/TC17003.xls";
	public String data3 = "CommonExcels/TC17005.xls";
	public String data4 = "CommonExcels/TC17005_1 .xls";
	public String data5 = "CommonExcels/TC17006.xls";
	public String data6 = "CommonExcels/TC17006_1.xls";
	public String data7 = "CommonExcels/TC19001.xls";
	public String data8 = "CommonExcels/TC19002.xls";
	public String Tcst001 = "CommonExcels/Tcst001.xls";
	public String Tcst002 = "CommonExcels/Tcst002.xls";
	public String Tcst003 = "CommonExcels/Tcst003.xls";
	public String Tcst004 = "CommonExcels/Tcst004.xls";
	public String Tcst005_1 = "CommonExcels/Tcst005.1.xls";
	public String Tcst005_2 = "CommonExcels/Tcst005.2.xls";
	public static String url = "https://bataprod.erstaging.com/";
	public String Tcst006_1 = "CommonExcels/Tcst006.1.xls";
	public String Tcst006_2 = "CommonExcels/Tcst006.2.xls";
	public String Tcst007_1 = "CommonExcels/Tcst007.1.xls";
	public String Tcst007_2 = "CommonExcels/Tcst007.2.xls";
	public String Tcst008_1 = "CommonExcels/Tcst008.1.xls";
	public String Tcst008_2 = "CommonExcels/Tcst008.2.xls";
	public String Tcst009_1 = "CommonExcels/Tcst009.1.xls";
	public String Tcst009_2 = "CommonExcels/Tcst009.2.xls";
	public String Tcst010_1 = "CommonExcels/Tcst0010.1.xls";
	public String Tcst010_2 = "CommonExcels/Tcst0010.xls";
	public String Tcst010_3 = "CommonExcels/Tcst0010.2.xls";
	public String Tcst016 = "CommonExcels/Tcst0016.xls";
	public String Tcst017_1 = "CommonExcels/Tcst0017.xls";
	public String Tcst017_2 = "CommonExcels/Tcst0017.1.xls";
	// Excels paths
	public String ActivityRedemption = "APIExcels_Membership+ClientID/ActivityRedemptionChangesJSONdata.xls";
	public String MasterData = "APIExcels_Membership+ClientID/MasterData.xls";
	public String ConfirmOTP1 = "APIExcels_Membership+ClientID/ConfirmOTPJSONdata.xls";
	public String Reuse1 = "APIExcels_Membership+ClientID/Reuse.xls";

	// PatchDecember2019
	public String GVCouponExpiryDate = "CommonExcels/GVCouponExpiryDate.xls";
	public String ModeOfAuthentication = "CommonExcels/ModeOfAuthentication.xls";
	public String GvPrefixCode = "CommonExcels/GvPrefixCode script.xls";
	public String RedemptionDate = "CommonExcels/GvPrefixCode script.xls";
	public String CouponOfferPrefixCodeScript = "CommonExcels/CouponOfferPrefixCodeScript.xls";
	public String ExchangeOffers = "CommonExcels/ExchangeOffers.xls";
	public String Memberlist = "CommonExcels/Memberslist.xls";
	public String GenerateOTP = "CommonExcels/GenerateOTP.xls";
	public String OfferCreation = "LpaasOffers.xls";
	public String CustomTag = "Executiontype/CustomTag.xls";
	public String AlternateChannel = "CommonExcels/AlternateChannel.xls";
	public String CouponOfferCreation = "E:\\Automation\\LpaasXML\\UAT\\Soch\\CommonExcles\\CouponOfferCreation.xls";
	public String EMPCouponOfferCreation = "couponoffer.xls";
	public String BandCreation = "Band.xls";
	public String CouponCodes = "Band.xls";
	// Reports and screenshots
	public static ExtentTest logger;
	public static ExtentReports report;
	public static String ReportSavingPath = "ExtentReports/";
	public static String ScreenshotSavingPath = "Screenshots/";
	// CustomerType
	public String rantext = RandomStringUtils.randomAlphabetic(8);
	public String rannum = RandomStringUtils.randomNumeric(5);
	public String Mobilenum = 96408 + rannum;
	public String BillNo = 7 + rannum;
	public String BillNo1 = 8 + rannum;

	// updateBillNoApi ->
	public String rantext1 = RandomStringUtils.randomAlphabetic(5);
	public String UpdateBillNo = rantext1;

	public String textInsideInputBox;
	public String AccrualActivityOffer = "Act1Offer";
	public String ActivityName = "test123";
	public String RedemptionActivityOffer = "ActivityRedeem";
	public String RedemptionActivityName = "test123";
	// PatchNovember2019
	// First we need to create shopping offer with amount 500 and reward rule as
	// coupon based
	// First we need to create CouponOffer and check OfferEnrollment tag from
	// Filters tab and Select below AccrualOffer from Offer Tab.
	 //public String CouponOffer = "TestCoupnOffer";
	public String CouponOffer = "TestCoupnOffer03";
	//public String AccrualOffer = "TestingAccrual";
	public String ActivityOffer = "TestActivityOffe";
	// Take the GV offer which is selected AplliedOn as None
	//public String GVOffer = "MultiUseGVOffer1";
	public String GVOffer = "MultiUseGVOffer3";
	public String RedemptionOffer = "TestRedemption";
	// Please give unpublished Exchange Offers
	public String ExchangeDebit = "ExchangeDebit";
	public String ExchangeCredit = "CreditOffer";
	// First we need to create NonUnique CouponOffer and select below AccrualOffer
	// from Offers tab
	public String NonUniqCouponOffer = "NewCoupon17";
	public String BulkCompaginCouponOffer = "BulkCampaign";
	// Store code which we will use
	public String Store = "Bata Demo";
	public String Brand = "itcinfotech";
	// Customer number who is already registered
	public String EasyID = "8688051737";
	// Please register a new number and give according to retro accrual
	public static String Mobile = "8617050131";
	// ReferralCode of above Customer
	public String ReferalCode = "BATWS8XUOY";
	// Country code as per program configurtion
	public String CountryCode = "91-India";
	public String MultiCountryCode = "91";
	public String SKUOffer = "";
	public String Empty_SKUOffer = "";
	// Please Change lapse policy(which is selected in above offers) duaration as
	// monthly and give lapse end date in below.
	public String Expirydate = "15 Feb 2021";
	// PatchJuly2020
	// ProgramCode which is Mobile+ClientId based
	public static String ProgramCode = "Soch";
	// ProgramCode which is Membership+ClientId based
	public static String ProgramCode1 = "philips";
	// TierCode present in program
	public static String Tier = "Base";
	// TierCode present in program
	public static String Tier1 = "Gold";

	// public String MultiUseGVOffer = "09AugCouponOff";
	// ApplyTogether store
	public static String ApplyTogStore = "ApplyTogether";
	// Accrual offer present in program
	public static String AccrualOffer1 = "TestingAccrual";
	// Accrual offer present in program
	public static String AccrualOffer2 = "AccrualOffer21";
	// Take the Coupon offer which is selected AplliedOn as None
	public String CouponOffer1 = "TestCoupnOffer";
	// Take the Coupon offer which is selected AplliedOn as M
	public String MCouponOffer = "NewCoupon21";
	// Take the Coupon offer which is selected AplliedOn as G
	public String GCouponOffer = "NewCoupon17";
	// Take the GV offer which is selected AplliedOn as M
	public String MGVOffer = "TestSingleGVOpen";
	// Take the GV offer which is selected AplliedOn as G
	public String GGVOffer = "TestSaleGV";
	// PatchSeptember2020
	// Please select Redeem by AnyMember and give that CouponOffer
	public String RedByAnyMemberCouponOffer = "NewCoupon17";
	// Please select Redeem by AnyOne and give that CouponOffer
	public String RedByAnyOneCouponOffer = "NewCoupon17";
	// Please give CouponOffer with Use per user >1
	public String UsePUser2CouponOffer = "NewCoupon17";
	// Please select Redeem by SameMember and give that CouponOffer
	public String SameMemCouponOffer = "NewCoupon17";
	// Please select Redeem by AnyMember and give that GVOffer
	public String RedByAnyMemberGVOffer = "TestRedByAnyMem";
	// Please select Redeem by AnyOne and give that GVOffer
	public String RedByAnyOneGVOffer = "TestRedByAnyOne";
	// Please give GVOffer with Use per user >1
	// testing for future and i have commented
	public String MultiUseGVOffer = "MultiUseGVOffer";
	// Please select Redeem by SameMember and give that GVOffer
	public String SameMemGVOffer = "TestSingleGVOpen";
	//ConSent API 
	public String ConsentDateTime ="03 Apr 2024 04:00:00";
	
	public static WebDriver driver;
	public static File f;
	public static FileInputStream fi;
	public static Workbook w;
	public static Sheet s1;
	public int j;
	public int c;
	public int x;
	public int y;
	public int z;
	public String x1;
	public String y1;
	public String z1;
	public String JSONtag;
	public String otp;
	public String AppliedOn;
	public static Workbook wb;
	public Sheet s;
	public int i;
	public String newDateC;
	public static String newDateF;
	public String newDateP;
	public String s4;
	public String str1;

	// Generating new mobile number
	public String s5 = "9" + RandomStringUtils.randomNumeric(10);
	public String abcdef;
	// Storepanel and adminpanel url
	public static String ModuleName;
	
	
	public static String ProgramUrl_UAT = "Soch.erstaging.com";
	public static String ProgramUrlMemBased = ProgramUrl;
	public static String ProgramUrlNonTierBased = ProgramUrl;
	public static String ProgramUsername = "Mujahid@revalsys.in";
	public static String ProgramPassword = "P@ssw0rd";
	public String AdminpanelUrl = "Partner/ViewEnrollmentReport.aspx";
	public String StorepanelUrl = ProgramUrl + "/StorePanel/Dashboard.aspx";
	public String TagsUrl = ProgramUrl + "/Partner/ViewTags.aspx";
	public String AddCustomTagUrl = ProgramUrl + "/Partner/AddCustomTag.aspx";
	public String ApiLogUrl = ProgramUrl + "/Partner/ViewAPILog.aspx";
	public String SettingsTabUrl = ProgramUrl + "/Partner/AddSettings.aspx";
	public String AddMemberUrl = ProgramUrl + "/StorePanel/AddMember.aspx";
	public String UploadMemberUrl = ProgramUrl + "/Partner/AddUserFile.aspx";
	public String AddCouponOfferrUrl = ProgramUrl + "/Partner/AddCouponOffer.aspx";
	public String ViewCouponOfferrUrl = ProgramUrl + "/Partner/ViewCouponOffer.aspx";
	public String TierMasterUrl = "";
	public String WalletUrl = "";
	public String ViewExchangeOfferUrl = "";
	public String AddExchangeOfferUrl = "";
	public String AlertURL = ProgramUrl + "/Partner/ViewCommunicationAlertLog.aspx";
	public String CommunicationAlertsUrl = ProgramUrl + "/Partner/ViewCommunicationAlert.aspx";
	public String ViewBandsUrl = ProgramUrl + "/Partner/ViewBands.aspx";
	
	
	// CMS url
	public static String CMSUrl = "https://lpaasadmin.erstaging.com/admin/AdminLogin.aspx";
	public static String CMSUsername = "tester";
	public static String CMSPassword = "Revalsys123";
	public static String CMSUrlLP = "https://lpaasadmin.erstaging.com/admin/ViewLoyaltyProgram.aspx";
	public static String CMSSpam ="https://lpaasadmin.erstaging.com/admin/ViewSpammingRule.aspx";
	public static String SpammingRule ="https://lpaasadmin.erstaging.com/admin/ViewSpammingRule.aspx";
	public static String CMSUrlViewRoles = "http://lpaasadminprod.erstaging.com/admin/ViewRoles.aspx";
	public String CMSCitiesUrl = "http://lpaasadminprod.erstaging.com/admin/ViewCities.aspx";
	public String CMSStatesUrl = "http://lpaasadminprod.erstaging.com/admin/ViewStates.aspx";
	//
	public String MembershipAPIURL = "https://philipsprod.erstaging.com/apiui/";
	public String Login = "https://soch.erstaging.com";
	// ProfileURL
	// ProfileURL
	public String ProfileURL = "https://demonewmember.erlpaas.com/ProfileUpdate/ProfileUpdate.aspx?mobile=";
	// MemberPanelURL

	// TimeForFuture
	/*
	 * public String MemberPanelURL; DateFormat df = new
	 * SimpleDateFormat("dd/MMM/YYYY"); Date d = new Date(new Date().getTime() +
	 * 86400000); public String timed = df.format(d); DateFormat dff = new
	 * SimpleDateFormat("dd MMM YYYY"); Date d1 = new Date(new Date().getTime() +
	 * 86400000); public String time = dff.format(d1); DateFormat df11 = new
	 * SimpleDateFormat("ddMMYYYY"); Date d11 = new Date(new Date().getTime() +
	 * 86400000); public String timef = df11.format(d11); DateFormat df2 = new
	 * SimpleDateFormat("mm/dd/YYYY"); Date d2 = new Date(new Date().getTime() +
	 * 86400000); public String time2 = df2.format(d2); public static String
	 * Currenttime;
	 */

	public String MemberPanelURL;
	DateFormat df = new SimpleDateFormat("dd/MMM/YYYY");
	Date d = new Date();
	public String timed = df.format(d);
	DateFormat dff = new SimpleDateFormat("dd MMM YYYY");
	Date d1 = new Date();
	public String time = dff.format(d1);
	DateFormat df11 = new SimpleDateFormat("ddMMyyyy");
	// ddMMYYYY
	Date d11 = new Date();
	public String timef = df11.format(d11);
	DateFormat df2 = new SimpleDateFormat("mm/dd/YYYY");
	Date d2 = new Date();
	public String time2 = df2.format(d2);
	public static String Currenttime;

	public static WebElement publish, pointexpiry, wallet, brands, list, listTiers, listchanels, customers, segmentall,
	none, tenders, Selettenders, success, accrual, pointsquntity, quantity, unittype, unitdrop, CouponOfferSKu,
	grid;
	public static String Str1, brandsnames, storeslist, Tiernames, chanelnames, types, tendersnames, names,
	successmessage, type, unitvalues, listofdepart, skuids, successmessages, acrualtype, amounttype, couponname,
	Error;

	// TimestampMethod For Screenshot
	public String timestamp() {
		return new SimpleDateFormat("yyyy-MM-dd HH-mm-ss").format(new Date());
	}

	@Parameters("browser")
	// Open browser
	public void openbrowser(String browsername) throws InterruptedException, BiffException, IOException {
		
		
	//	ChromeOptions options = new ChromeOptions();
		// //WebDriverManager.chromedriver().setup();
		  System.setProperty("webdriver.chrome.driver","H:\\AUTOMATION TESTER\\DRIVER\\chromedriver.exe"); 
		driver =  new ChromeDriver(); 
	//	  driver = new ChromeDriver(options);
	//	driver.manage().timeouts().implicitlyWait(20l, TimeUnit.SECONDS);
	//	driver.manage().window().maximize();
		  //return driver;
		
    if (browsername.equalsIgnoreCase("chrome")) {
			// WebDriverManager.chromedriver().setup();
    	 System.setProperty("webdriver.chrome.driver","H:\\AUTOMATION TESTER\\DRIVER\\chromedriver.exe"); 
 	//	driver =  new ChromeDriver();
		 ChromeOptions options =new ChromeOptions();
		 driver.manage().window().maximize();

		}else if (browsername.equalsIgnoreCase("firefox")) {
			WebDriverManager.chromedriver().setup();
			driver = new FirefoxDriver();	
		driver.manage().window().maximize();

		} else if (browsername.equalsIgnoreCase("InternetExplorer")) {
			WebDriverManager.chromedriver().setup();
			driver = new InternetExplorerDriver();
			driver.manage().window().maximize();
		}

	}
	
	
	
	public void ProgramLogin11() throws BiffException, IOException, InterruptedException
	{
		  driver.get(ProgramUrl);
		  Thread.sleep(2000);
		  driver.findElement(By.name("txtMerchantID")).sendKeys(ProgramUsername);
		  driver.findElement(By.name("txtPassword")).sendKeys(ProgramPassword);	
		    JFrame f = new JFrame();
		   f.setAlwaysOnTop(true);
		String captcha = JOptionPane.showInputDialog(f, "Enter Captcha");
	    //Enter Captcha code
			driver.findElement(By.xpath("//*[@value='Enter the code']")).sendKeys(captcha);
			Thread.sleep(2000);
		  driver.findElement(By.id("lnkbtrnLogin")).click();
		  thread();		
	}
	

	public void thread() throws InterruptedException {
		Thread.sleep(5000);
	}

	// ProgramLogin
	public void ProgramLogin_AdminPannel() throws BiffException, IOException, InterruptedException
	{
		  driver.get(ProgramUrl);
		  Thread.sleep(2000);
		  driver.findElement(By.name("txtMerchantID")).sendKeys(ProgramUsername);
		  driver.findElement(By.name("txtPassword")).sendKeys(ProgramPassword);	
		    JFrame f = new JFrame();
		   f.setAlwaysOnTop(true);
		String captcha = JOptionPane.showInputDialog(f, "Enter Captcha");
	    //Enter Captcha code
			driver.findElement(By.xpath("//*[@value='Enter the code']")).sendKeys(captcha);
			Thread.sleep(2000);
		  driver.findElement(By.id("lnkbtrnLogin")).click();
		  thread();		
	}
	
	public void ProgramLogin() throws BiffException, IOException, InterruptedException
	{
		  driver.get(ProgramUrl);
		  Thread.sleep(2000);
		  driver.findElement(By.name("txtMerchantID")).sendKeys(ProgramUsername);
		  driver.findElement(By.name("txtPassword")).sendKeys(ProgramPassword);	
		    JFrame f = new JFrame();
		   f.setAlwaysOnTop(true);
		String captcha = JOptionPane.showInputDialog(f, "Enter Captcha");
	    //Enter Captcha code
			driver.findElement(By.xpath("//*[@value='Enter the code']")).sendKeys(captcha);
			Thread.sleep(2000);
		  driver.findElement(By.id("lnkbtrnLogin")).click();
		  thread();		
	}
	
	
	public void ProgramLogin1() throws BiffException, IOException, InterruptedException {
		driver.get(ProgramUrl);
		Thread.sleep(2000);
		driver.findElement(By.name("txtMerchantID")).sendKeys(ProgramUsername);
		driver.findElement(By.name("txtPassword")).sendKeys(ProgramPassword);
		driver.findElement(By.id("lnkbtrnLogin")).click();
		thread();
	}

	// CMSLogin(PatchJuly2020)
	public void CMSLogin() throws BiffException, IOException, InterruptedException {
		driver.get(CMSUrl);
		Thread.sleep(2000);
		driver.findElement(By.name("txtUserName")).sendKeys(CMSUsername);
		driver.findElement(By.name("txtPassword")).sendKeys(CMSPassword);
		driver.findElement(By.id("lnkbtnLogin")).click();
		driver.get(CMSUrlLP);
		 Thread.sleep(5000);
		//driver.get(CMSSpam);
		
		
		
	}

	public void CMSLogin2() throws BiffException, InterruptedException, IOException {
		openbrowser(Dynamicbrowser);
		driver.get(CMSUrl);
		Thread.sleep(2000);
		driver.findElement(By.name("txtUserName")).sendKeys(CMSUsername);
		driver.findElement(By.name("txtPassword")).sendKeys(CMSPassword);
		driver.findElement(By.id("lnkbtnLogin")).click();
		driver.get(CMSUrlLP);
		driver.findElement(By.xpath("//*[@class='textfield_tfsearch']")).sendKeys(ProgramCode);
		driver.findElement(By.xpath("//*[@name='ctl00$ContentPlaceHolder1$btnSearch']")).click();
		thread();
		driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_gvLoyaltyProgram_ctl02_lnkbtnTitle']")).click();
		thread();
		thread();
		WebElement ClientIDEnroll = driver
				.findElement(By.xpath("//*[@name='ctl00$ContentPlaceHolder1$chkIsClientIDBasedEnroll']"));
		scrollIntoView(ClientIDEnroll);
		thread();
	}

	public Sheet Excel(String FileName) throws BiffException, IOException {
		f = new File(FileName);
		wb = Workbook.getWorkbook(f);
		s = wb.getSheet(0);
		return s;
	}
	public static void Captch() throws InterruptedException {
		//To open a input box
		String otp= JOptionPane.showInputDialog("Enter CODE Here");
		Thread.sleep(5000);
	}
	
	// Pass screenshot method
	public void PassScreenshot(WebDriver driver, String screenshotname, String data) throws IOException {
		report = new ExtentReports(ReportSavingPath + screenshotname + ".html");
		logger = report.startTest("PatchJuly2020");
		File f1 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(f1, new File(ScreenshotSavingPath + screenshotname + ".png"));
		System.out.println("Pass");
		logger.log(LogStatus.PASS, "snapshot below:",
				logger.addScreenCapture(ScreenshotSavingPath + screenshotname + ".png"));
		logger.log(LogStatus.PASS, data);
		report.endTest(logger);
		report.flush();
	}

	// Fail screenshot method
	public void FailScreenshot(WebDriver driver, String screenshotname, String data) throws IOException {
		report = new ExtentReports(ReportSavingPath + screenshotname + ".html");
		logger = report.startTest("PatchJuly2020");
		File f1 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		System.out.println("Fail");
		FileUtils.copyFile(f1, new File(ScreenshotSavingPath + screenshotname + ".png"));
		logger.log(LogStatus.FAIL, "snapshot below:",
				logger.addScreenCapture(ScreenshotSavingPath + screenshotname + ".png"));
		logger.log(LogStatus.FAIL, data);
		report.endTest(logger);
		report.flush();
	}
	public void Login() throws BiffException, IOException, InterruptedException
	{
		  driver.get(ProgramUrl);
		  Thread.sleep(2000);
		  driver.findElement(By.name("txtMerchantID")).sendKeys(ProgramUsername);
		  driver.findElement(By.name("txtPassword")).sendKeys(ProgramPassword);	
		    JFrame f = new JFrame();
		   f.setAlwaysOnTop(true);
		String captcha = JOptionPane.showInputDialog(f, "Enter Captcha");
	    //Enter Captcha code
			driver.findElement(By.xpath("//*[@value='Enter the code']")).sendKeys(captcha);
			Thread.sleep(2000);
		  driver.findElement(By.id("lnkbtrnLogin")).click();
		  thread();		
	}

	
	// scroll down to click
	public void scrolldownElement(String string) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0," + string + ")", "");
	}

	// scroll up to click
	public void scrollup(int n) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,-" + n + ")", "");
	}
	public void scrolldown(int n)
	{			  
		  JavascriptExecutor js=(JavascriptExecutor)driver;
		  js.executeScript("window.scrollBy(0,"+n+")","");
	}
	 public void Enroll_MemberReport() throws Exception, IOException{
		    try {
			driver.get("https://soch.erstaging.com/Partner/ViewEnrollmentReport.aspx");
		    } catch (Exception e) {
			System.out.println(e);
		    }
		    if (driver.findElement(By.xpath("//*[@id='ctl00_rptParentModule_ctl07_rptChild_ctl04_ancModuleName']")).isDisplayed()) {
			driver.findElement(By.xpath("//*[@id='ctl00_rptParentModule_ctl07_rptChild_ctl04_ancModuleName']\")).")).click();
			new Select(driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlType']"))).selectByValue("1");
			driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtEasyId']")).sendKeys(EasyID);
			driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lbtnSearch']")).click();
			thread();
		    }else {
			try {
			//Reports module
			driver.findElement(By.xpath("//*[@title='Reports']")).click();
			thread();
			driver.findElement(By.xpath("//*[@title='Member Report']")).click();
			new Select(driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_ddlType']"))).selectByValue("1");
			thread();
			driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_txtEasyId']")).sendKeys(EasyID);
			driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_lbtnSearch']")).click();
			thread();
			thread();
			} catch (Exception e) {
				System.out.println(e);
			}}
		    }
	 public void scrolldownin(int n)
		{			  
			  JavascriptExecutor js=(JavascriptExecutor)driver;
			  js.executeScript("window.scrollBy(0,"+n+")","");
		}

	public void scrollIntoView(WebElement element) throws InterruptedException {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
		thread();
	}

	public void CalenderToday() {
		DateFormat dff = new SimpleDateFormat("dd-MMM-yyyy");
		Calendar cal = Calendar.getInstance();
		cal.setTime(new Date());
		newDateC = dff.format(cal.getTime());
		System.out.println(newDateC);
	}
	public String CalenderToday1() {
		DateFormat dff = new SimpleDateFormat("dd-MMM-yyyy");
		Calendar cal = Calendar.getInstance();
		cal.setTime(new Date());
		newDateC = dff.format(cal.getTime());
		System.out.println(newDateC);
		return newDateC;
	}

	public void CalenderTom() {
		DateFormat dff = new SimpleDateFormat("dd/MMM/yyyy");
		Calendar cal = Calendar.getInstance();
		cal.setTime(new Date());
		cal.add(Calendar.DATE, 1);
		newDateF = dff.format(cal.getTime());
		System.out.println(newDateF);
	}
	public static Sheet readExcelSheet(String fileLocation, int sheetNumber) {
		f = new File(fileLocation);
		try {
			wb = Workbook.getWorkbook(f);
		} catch (BiffException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		return wb.getSheet(sheetNumber);
	}



	public static String getDate(int day, String dateFormat) {
		DateFormat dff = new SimpleDateFormat(dateFormat);
		Calendar cal = Calendar.getInstance();
		cal.setTime(new Date());
		cal.add(Calendar.DATE, day);
		newDateF = dff.format(cal.getTime());
		return (newDateF);
	}



	public static String getExcelData(int postion1, int postion2, Sheet sheet) {
		return sheet.getCell(postion1, postion2).getContents();
	}

	public void CalenderYesterday() {
		DateFormat dff = new SimpleDateFormat("dd/MMM/yyyy");
		Calendar cal = Calendar.getInstance();
		cal.setTime(new Date());
		cal.add(Calendar.DATE, -1);
		newDateP = dff.format(cal.getTime());
		System.out.println(newDateP);
	}

	public void CurTime()
			throws BiffException, InterruptedException, IOException, RowsExceededException, WriteException {
		DateFormat df = new SimpleDateFormat("HH:mm:ss");
		Date d = new Date();
		Currenttime = df.format(d);
		System.out.println(Currenttime);
	}

	public void quitbrowser() {
		if (driver != null)
			driver.quit();
	}

	public void IncreaseBillNo()
			throws BiffException, InterruptedException, IOException, RowsExceededException, WriteException {
		// Giving data to Reuse Excel
		f = new File(Reuse);
		wb = Workbook.getWorkbook(f);
		s = wb.getSheet(0);
		WritableWorkbook wbb = Workbook.createWorkbook(f, wb);
		WritableSheet ws = wbb.getSheet(0);
		String s4 = s.getCell(0, 1).getContents();
		long y = Long.parseLong(s4);
		long l = ++y;
		System.out.println(l);
		s4 = Long.toString(l);
		Label result = new Label(0, 1, s4);
		ws.addCell(result);
		wbb.write();
		wbb.close();
		// Reading data from Reuse Excel
		f = new File(Reuse);
		wb = Workbook.getWorkbook(f);
		s = wb.getSheet(0);

	}

	// IssueCoupon Method
	public void Issuecoupon(String CouponOffer) throws BiffException, IOException, JSONException {

		f = new File(IssueCoupon);
		wb = Workbook.getWorkbook(f);
		s = wb.getSheet(0);
		driver.manage().timeouts().implicitlyWait(10l, TimeUnit.SECONDS);
		for (int i = 1; i < s.getRows(); i++) {
			driver.get(APIURL);
			driver.manage().window().maximize();
			Select dropdown = new Select(driver.findElement(By.xpath("//*[@id='ddlSelectMethods']")));
			dropdown.selectByVisibleText("wsIssueCoupon");
			Actions a = new Actions(driver);
			a.sendKeys(Keys.TAB, "{").build().perform();
			a.sendKeys(Keys.ENTER, "\"Request\":").build().perform();
			a.sendKeys(Keys.INSERT, "{").build().perform();
			a.sendKeys(Keys.ENTER, "\"MemberID\":").build().perform();
			a.sendKeys(Keys.INSERT, "\"" + EasyID + "\"").build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "\"Date\":").build().perform();
			a.sendKeys(Keys.INSERT, "\"" + time + "\"").build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "\"CouponOfferCode\":").build().perform();
			a.sendKeys(Keys.INSERT, "\"" + CouponOffer + "\"").build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "\"ThirdParty\":").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(4, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "\"SegmentCode\":").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(5, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "\"TierCode\":").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(6, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "\"CategoryCode\":").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(7, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			// Reading data from MasterDta Excel
			f = new File(MasterData);
			wb = Workbook.getWorkbook(f);
			s = wb.getSheet(0);
			a.sendKeys(Keys.ENTER, "\"UserName\":").build().perform();
			a.sendKeys(Keys.INSERT, "\"" + s.getCell(0, 1).getContents() + "\"").build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "\"SecurityToken\":").build().perform();
			a.sendKeys(Keys.INSERT, "\"" + s.getCell(1, 1).getContents() + "\"").build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "\"StoreCode\":").build().perform();
			a.sendKeys(Keys.INSERT, "\"" + s.getCell(2, 1).getContents() + "\"").build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "\"CountryCode\":").build().perform();
			a.sendKeys(Keys.INSERT, "\"" + s.getCell(3, 1).getContents() + "\"").build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			// Reading data from IssueCoupon Excel
			f = new File(IssueCoupon);
			wb = Workbook.getWorkbook(f);
			s = wb.getSheet(0);
			a.sendKeys(Keys.ENTER, "\"Communicate\":").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(10, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "\"TotalPaidAmount\":").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(11, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "\"TransactionId\":").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(12, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "\"OfferTransactionID\":").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(13, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "\"OfferCode\":").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(14, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "}").build().perform();
			a.sendKeys(Keys.ENTER, "}").build().perform();
			driver.findElement(By.xpath("//*[@id='btnSubmit']")).click();
			String JSONresponse = driver.findElement(By.xpath("//*[@id='txtResponse']")).getText();
			System.out.println(JSONresponse);
			JSONObject jsonObj = new JSONObject(JSONresponse);
			JSONtag = jsonObj.getString("ReturnMessage");
			System.out.println(JSONtag);
			try {
				String CouponCode = jsonObj.getString("CouponCode");
				System.out.println(CouponCode);
				File f = new File(Reuse);
				Workbook wb = Workbook.getWorkbook(f);
				WritableWorkbook wbb1 = Workbook.createWorkbook(f, wb);
				WritableSheet ws1 = wbb1.getSheet(0);
				Label result = new Label(1, i, CouponCode);
				ws1.addCell(result);
				wbb1.write();
				wbb1.close();
			} catch (Exception e) {
				// TODO: handle exception
			}
		}
	}

	public void RedeemCoupon() throws BiffException, IOException, JSONException {

		f = new File(RedeemCoupon);
		wb = Workbook.getWorkbook(f);
		s = wb.getSheet(0);
		driver.manage().timeouts().implicitlyWait(20l, TimeUnit.SECONDS);
		for (int i = 1; i < s.getRows(); i++) {
			driver.get(APIURL);
			driver.manage().window().maximize();
			Select dropdown = new Select(driver.findElement(By.xpath("//*[@id='ddlSelectMethods']")));
			dropdown.selectByVisibleText("wsRedeemCoupon");
			Actions a = new Actions(driver);
			a.sendKeys(Keys.TAB, "{").build().perform();
			a.sendKeys(Keys.ENTER, "\"Request\":").build().perform();
			a.sendKeys(Keys.INSERT, "{").build().perform();
			a.sendKeys(Keys.ENTER, "\"MemberID\":").build().perform();
			a.sendKeys(Keys.INSERT, "\"" + EasyID + "\"").build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "\"Date\":").build().perform();
			a.sendKeys(Keys.INSERT, "\"" + time + "\"").build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "\"PayableAmount\":").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(3, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			// Reading coupon code from reuse file
			File f = new File(Reuse);
			Workbook wb = Workbook.getWorkbook(f);
			Sheet s = wb.getSheet(0);
			a.sendKeys(Keys.ENTER, "\"CouponCode\":").build().perform();
			a.sendKeys(Keys.INSERT, "\"" + s.getCell(1, i).getContents() + "\"").build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			// Reading data from MasterData Excel
			f = new File(MasterData);
			wb = Workbook.getWorkbook(f);
			s = wb.getSheet(0);
			a.sendKeys(Keys.ENTER, "\"UserName\":").build().perform();
			a.sendKeys(Keys.INSERT, "\"" + s.getCell(0, 1).getContents() + "\"").build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "\"SecurityToken\":").build().perform();
			a.sendKeys(Keys.INSERT, "\"" + s.getCell(1, 1).getContents() + "\"").build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "\"StoreCode\":").build().perform();
			a.sendKeys(Keys.INSERT, "\"" + s.getCell(2, 1).getContents() + "\"").build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "\"CountryCode\":").build().perform();
			a.sendKeys(Keys.INSERT, "\"" + s.getCell(3, 1).getContents() + "\"").build().perform();
			a.sendKeys(Keys.ENTER, "}").build().perform();
			a.sendKeys(Keys.ENTER, "}").build().perform();
			driver.findElement(By.xpath("//*[@id='btnSubmit']")).click();
			String JSONresponse = driver.findElement(By.xpath("//*[@id='txtResponse']")).getText();
			System.out.println(JSONresponse);
			try {
				JSONObject jsonObj = new JSONObject(JSONresponse);
				AppliedOn = jsonObj.getString("AppliedOn");
				System.out.println(AppliedOn);
				String Requestid = jsonObj.getString("RequestID");
				System.out.println(Requestid);
				File f1 = new File(Reuse);
				Workbook wb1 = Workbook.getWorkbook(f1);
				WritableWorkbook wbb1 = Workbook.createWorkbook(f1, wb1);
				WritableSheet ws1 = wbb1.getSheet(0);
				Label result = new Label(2, i, Requestid);
				ws1.addCell(result);
				wbb1.write();
				wbb1.close();
			} catch (Exception e) {
				// TODO: handle exception
			}
		}
	}

	public void IssueGV(String GVOffer) throws BiffException, IOException, JSONException {

		f = new File(IssueGV);
		wb = Workbook.getWorkbook(f);
		s = wb.getSheet(0);
		for (int i = 1; i < s.getRows(); i++) {
			driver.get(APIURL);
			Select dropdown = new Select(driver.findElement(By.xpath("//*[@id='ddlSelectMethods']")));
			dropdown.selectByVisibleText("IssueGV");
			Actions a = new Actions(driver);
			a.sendKeys(Keys.TAB, "{").build().perform();
			a.sendKeys(Keys.ENTER, "\"Request\":").build().perform();
			a.sendKeys(Keys.INSERT, "{").build().perform();
			// Reading data from MasterData Excel
			f = new File(MasterData);
			wb = Workbook.getWorkbook(f);
			s = wb.getSheet(0);
			a.sendKeys(Keys.ENTER, "\"UserName\":").build().perform();
			a.sendKeys(Keys.INSERT, "\"" + s.getCell(0, 1).getContents() + "\"").build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "\"SecurityToken\":").build().perform();
			a.sendKeys(Keys.INSERT, "\"" + s.getCell(1, 1).getContents() + "\"").build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "\"StoreCode\":").build().perform();
			a.sendKeys(Keys.INSERT, "\"" + s.getCell(2, 1).getContents() + "\"").build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "\"CountryCode\":").build().perform();
			a.sendKeys(Keys.INSERT, "\"" + s.getCell(3, 1).getContents() + "\"").build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			// Reading data from IssueGV Excel
			f = new File(IssueGV);
			wb = Workbook.getWorkbook(f);
			s = wb.getSheet(0);
			a.sendKeys(Keys.ENTER, "\"GVOfferCode\":").build().perform();
			a.sendKeys(Keys.INSERT, "\"" + GVOffer + "\"").build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "\"PointsRedeemed\":").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(2, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "\"MemberID\":").build().perform();
			a.sendKeys(Keys.INSERT, "\"" + EasyID + "\"").build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "\"IssueToEmailId\":").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(4, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "\"IssueToMobile\":").build().perform();
			a.sendKeys(Keys.INSERT, "\"" + EasyID + "\"").build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "\"Category\":").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(7, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "\"GVAmount\":").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(8, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "}").build().perform();
			a.sendKeys(Keys.ENTER, "}").build().perform();
			driver.findElement(By.xpath("//*[@id='btnSubmit']")).click();
			String JSONresponse = driver.findElement(By.xpath("//*[@id='txtResponse']")).getText();
			System.out.println(JSONresponse);
			JSONObject jsonObj = new JSONObject(JSONresponse);
			JSONtag = jsonObj.getString("ReturnMessage");
			System.out.println(JSONtag);
			try {
				String GVCode = jsonObj.getString("GVCode");
				System.out.println(GVCode);
				File f = new File(Reuse);
				Workbook wb = Workbook.getWorkbook(f);
				WritableWorkbook wbb1 = Workbook.createWorkbook(f, wb);
				WritableSheet ws1 = wbb1.getSheet(0);
				Label result = new Label(3, i, GVCode);
				ws1.addCell(result);
				wbb1.write();
				wbb1.close();
			} catch (Exception e) {
				// TODO: handle exception
			}
		}
	}

	public void RedeemGV() throws IOException, BiffException, JSONException {

		f = new File(RedeemGV);
		wb = Workbook.getWorkbook(f);
		s = wb.getSheet(0);
		for (int i = 1; i < s.getRows(); i++) {
			driver.get(APIURL);
			Select dropdown = new Select(driver.findElement(By.xpath("//*[@id='ddlSelectMethods']")));
			dropdown.selectByVisibleText("RedeemGV");
			Actions a = new Actions(driver);
			a.sendKeys(Keys.TAB, "{").build().perform();
			a.sendKeys(Keys.ENTER, "\"Request\":").build().perform();
			a.sendKeys(Keys.INSERT, "{").build().perform();
			a.sendKeys(Keys.ENTER, "\"MemberID\":").build().perform();
			a.sendKeys(Keys.INSERT, "\"" + EasyID + "\"").build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			// Reading GV code from Reuse file
			File f = new File(Reuse);
			Workbook wb = Workbook.getWorkbook(f);
			Sheet s = wb.getSheet(0);
			a.sendKeys(Keys.ENTER, "\"GVCode\":").build().perform();
			a.sendKeys(Keys.INSERT, "\"" + s.getCell(3, i).getContents() + "\"").build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			// Reading data from MasterData Excel
			f = new File(MasterData);
			wb = Workbook.getWorkbook(f);
			s = wb.getSheet(0);
			a.sendKeys(Keys.ENTER, "\"UserName\":").build().perform();
			a.sendKeys(Keys.INSERT, "\"" + s.getCell(0, 1).getContents() + "\"").build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "\"SecurityToken\":").build().perform();
			a.sendKeys(Keys.INSERT, "\"" + s.getCell(1, 1).getContents() + "\"").build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "\"StoreCode\":").build().perform();
			a.sendKeys(Keys.INSERT, "\"" + s.getCell(2, 1).getContents() + "\"").build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "\"CountryCode\":").build().perform();
			a.sendKeys(Keys.INSERT, "\"" + s.getCell(3, 1).getContents() + "\"").build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			// Reading data from RedeemGV Excel
			f = new File(RedeemGV);
			wb = Workbook.getWorkbook(f);
			s = wb.getSheet(0);
			a.sendKeys(Keys.ENTER, "\"Date\":").build().perform();
			a.sendKeys(Keys.INSERT, "\"" + time + "\"").build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "\"PIN\":").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(5, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "\"OTP\":").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(6, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "\"Amount\":").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(7, i).getContents()).build().perform();
			a.sendKeys(Keys.ENTER, "}").build().perform();
			a.sendKeys(Keys.ENTER, "}").build().perform();
			driver.findElement(By.xpath("//*[@id='btnSubmit']")).click();
			String JSONresponse = driver.findElement(By.xpath("//*[@id='txtResponse']")).getText();
			System.out.println(JSONresponse);
			JSONObject jsonObj = new JSONObject(JSONresponse);
			try {
				String Requestid = jsonObj.getString("RequestID");
				AppliedOn = jsonObj.getString("AppliedOn");
				System.out.println(AppliedOn);
				System.out.println(Requestid);
				File f1 = new File(Reuse);
				Workbook wb1 = Workbook.getWorkbook(f1);
				WritableWorkbook wbb1 = Workbook.createWorkbook(f1, wb1);
				WritableSheet ws1 = wbb1.getSheet(0);
				Label result = new Label(4, i, Requestid);
				ws1.addCell(result);
				wbb1.write();
				wbb1.close();
			} catch (Exception e) {
				// TODO: handle exception
			}
		}
	}

	public void UseGV() throws IOException, BiffException, InterruptedException, JSONException {
		f = new File(UseGV);
		wb = Workbook.getWorkbook(f);
		s = wb.getSheet(0);
		for (int i = 1; i < 2; i++) {
			driver.get(APIURL);
			Select dropdown = new Select(driver.findElement(By.xpath("//*[@id='ddlSelectMethods']")));
			dropdown.selectByVisibleText("UseGV");
			Actions a = new Actions(driver);
			a.sendKeys(Keys.TAB, "{").build().perform();
			a.sendKeys(Keys.ENTER, "\"Request\":").build().perform();
			a.sendKeys(Keys.INSERT, "{").build().perform();
			f = new File(MasterData);
			wb = Workbook.getWorkbook(f);
			s = wb.getSheet(0);
			a.sendKeys(Keys.ENTER, "\"UserName\":").build().perform();
			a.sendKeys(Keys.INSERT, "\"" + s.getCell(0, 1).getContents() + "\"").build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "\"SecurityToken\":").build().perform();
			a.sendKeys(Keys.INSERT, "\"" + s.getCell(1, 1).getContents() + "\"").build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "\"StoreCode\":").build().perform();
			a.sendKeys(Keys.INSERT, "\"" + s.getCell(2, 1).getContents() + "\"").build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "\"CountryCode\":").build().perform();
			a.sendKeys(Keys.INSERT, "\"" + s.getCell(3, 1).getContents() + "\"").build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			f = new File(UseGV);
			wb = Workbook.getWorkbook(f);
			s = wb.getSheet(0);
			a.sendKeys(Keys.ENTER, "\"MemberID\":").build().perform();
			a.sendKeys(Keys.INSERT, "\"" + EasyID + "\"").build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "\"Date\":").build().perform();
			a.sendKeys(Keys.INSERT, "\"" + time + "\"").build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "\"BillNo\":").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(6, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			try {
				// To open a input box
				otp = JOptionPane.showInputDialog("Enter CODE Here");
				Thread.sleep(1000);
				Thread.sleep(2000);
			} catch (Exception e) {
				// TODO: handle exception
			}
			a.sendKeys(Keys.ENTER, "\"OTP\":").build().perform();
			a.sendKeys(Keys.INSERT, "\"" + otp + "\"").build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "\"AppliedAmount\":").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(8, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "\"PaidAmount\":").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(9, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			// Reading GVCode from Reuse file
			File f = new File(Reuse);
			Workbook wb = Workbook.getWorkbook(f);
			Sheet s = wb.getSheet(0);
			a.sendKeys(Keys.ENTER, "\"GVCode\":").build().perform();
			a.sendKeys(Keys.INSERT, "\"" + s.getCell(3, i).getContents() + "\"").build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "\"RequestID\":").build().perform();
			a.sendKeys(Keys.INSERT, "\"" + s.getCell(4, i).getContents() + "\"").build().perform();
			a.sendKeys(Keys.ENTER, "}").build().perform();
			a.sendKeys(Keys.ENTER, "}").build().perform();
			driver.findElement(By.xpath("//*[@id='btnSubmit']")).click();
			String JSONresponse = driver.findElement(By.xpath("//*[@id='txtResponse']")).getText();
			System.out.println(JSONresponse);
		}
	}

	public void EasyPointsAccrualEOSS(String Offer, String EOSS, String NonEOSS, String Amount)
			throws BiffException, IOException, RowsExceededException, WriteException, JSONException {

		f = new File(EasyPointsAccrual);
		wb = Workbook.getWorkbook(f);
		s = wb.getSheet(0);
		for (int i = 1; i < s.getRows(); i++) {
			driver.get(APIURL);
			driver.manage().window().maximize();
			Select dropdown = new Select(driver.findElement(By.xpath("//*[@id='ddlSelectMethods']")));
			dropdown.selectByVisibleText("EasyPointsAccrualEOSS");
			Actions a = new Actions(driver);
			a.sendKeys(Keys.TAB, "{").build().perform();
			a.sendKeys(Keys.ENTER, "\"Request\":").build().perform();
			a.sendKeys(Keys.INSERT, "{").build().perform();
			a.sendKeys(Keys.ENTER, "\"EasyId\":").build().perform();
			a.sendKeys(Keys.INSERT, "\"" + EasyID + "\"").build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			// Reading data from MasterData Excel
			f = new File(MasterData);
			wb = Workbook.getWorkbook(f);
			s = wb.getSheet(0);
			a.sendKeys(Keys.ENTER, "\"UserName\":").build().perform();
			a.sendKeys(Keys.INSERT, "\"" + s.getCell(0, 1).getContents() + "\"").build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "\"SecurityToken\":").build().perform();
			a.sendKeys(Keys.INSERT, "\"" + s.getCell(1, 1).getContents() + "\"").build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "\"StoreCode\":").build().perform();
			a.sendKeys(Keys.INSERT, "\"" + s.getCell(2, 1).getContents() + "\"").build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "\"CountryCode\":").build().perform();
			a.sendKeys(Keys.INSERT, "\"" + s.getCell(3, 1).getContents() + "\"").build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			f = new File(Reuse);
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
			a.sendKeys(Keys.ENTER, "\"TransactionCode\":").build().perform();
			a.sendKeys(Keys.INSERT, "\"" + s.getCell(0, i).getContents() + "\"").build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			f = new File(EasyPointsAccrual);
			wb = Workbook.getWorkbook(f);
			s = wb.getSheet(0);
			a.sendKeys(Keys.ENTER, "\"Amount\":").build().perform();
			a.sendKeys(Keys.INSERT, "\"" + Amount + "\"").build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "\"TransactionDate\":").build().perform();
			a.sendKeys(Keys.INSERT, "\"" + time + "\"").build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "\"ActivityCode\":").build().perform();
			a.sendKeys(Keys.INSERT, "\"" + Offer + "\"").build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "\"TransactionDescription\":").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(7, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "\"EasyPoints\":").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(9, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "\"Activities\":").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(10, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "\"EOSSAmount\":").build().perform();
			a.sendKeys(Keys.INSERT, "\"" + EOSS + "\"").build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "\"NONEOSSAmount\":").build().perform();
			a.sendKeys(Keys.INSERT, "\"" + NonEOSS + "\"").build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "\"BillCount\":").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(13, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "\"BillCounter\":").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(14, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "\"TotalAmount\":").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(15, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "\"TotalPoints\":").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(16, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "\"BillTime\":").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(17, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, ",").build().perform();
			a.sendKeys(Keys.ENTER, "}").build().perform();
			driver.findElement(By.xpath("//*[@id='btnSubmit']")).click();
			String JSONresponse = driver.findElement(By.xpath("//*[@id='txtResponse']")).getText();
			System.out.println(JSONresponse);
			JSONObject jsonObj = new JSONObject(JSONresponse);
			JSONtag = jsonObj.getString("ReturnMessage");
			System.out.println(JSONtag);

		}
	}

	public void SaveSKUBillDetail(String ItemName, String ItemSize) throws BiffException, IOException,
	ParserConfigurationException, SAXException, RowsExceededException, WriteException {
		f = new File(SaveSKU);
		wb = Workbook.getWorkbook(f);
		s = wb.getSheet(0);
		for (int i = 1; i < 2; i++) {
			driver.get(APIURL);
			driver.manage().window().maximize();
			Select dropdown = new Select(driver.findElement(By.xpath("//*[@id='ddlSelectMethods']")));
			dropdown.selectByVisibleText("SaveSKUBillDetails");
			Actions a = new Actions(driver);
			f = new File(MasterData);
			wb = Workbook.getWorkbook(f);
			s = wb.getSheet(0);
			a.sendKeys(Keys.TAB, "<Request> ").build().perform();
			a.sendKeys(Keys.ENTER, "<SecurityToken>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(1, 1).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</SecurityToken>").build().perform();
			a.sendKeys(Keys.ENTER, "<UserName>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(0, 1).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</UserName>").build().perform();
			a.sendKeys(Keys.ENTER, "<StoreCode>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(2, 1).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</StoreCode>").build().perform();
			a.sendKeys(Keys.ENTER, "<CountryCode>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(3, 1).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</CountryCode>").build().perform();
			a.sendKeys(Keys.ENTER, "<TransactionDate>").build().perform();
			a.sendKeys(Keys.INSERT, time).build().perform();
			a.sendKeys(Keys.INSERT, "</TransactionDate>").build().perform();
			f = new File(Reuse);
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
			a.sendKeys(Keys.ENTER, "<BillNo>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(0, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</BillNo>").build().perform();
			f = new File(SaveSKU);
			wb = Workbook.getWorkbook(f);
			s = wb.getSheet(0);
			a.sendKeys(Keys.ENTER, "<EasyId>").build().perform();
			a.sendKeys(Keys.INSERT, EasyID).build().perform();
			a.sendKeys(Keys.INSERT, "</EasyId>").build().perform();

			a.sendKeys(Keys.ENTER, "<Channel>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(6, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</Channel>").build().perform();
			a.sendKeys(Keys.ENTER, "<CustomerType>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(7, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</CustomerType>").build().perform();
			a.sendKeys(Keys.ENTER, "<BillValue>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(8, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</BillValue>").build().perform();
			a.sendKeys(Keys.ENTER, "<PointsRedeemed>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(9, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</PointsRedeemed>").build().perform();
			a.sendKeys(Keys.ENTER, "<PointsValueRedeemed>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(10, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</PointsValueRedeemed>").build().perform();
			a.sendKeys(Keys.ENTER, "<SKUOfferCode>").build().perform();
			a.sendKeys(Keys.INSERT, SKUOffer).build().perform();
			a.sendKeys(Keys.INSERT, "</SKUOfferCode>").build().perform();
			a.sendKeys(Keys.ENTER, "<TransactionItems>").build().perform();
			a.sendKeys(Keys.ENTER, "<TransactionItem>").build().perform();
			a.sendKeys(Keys.ENTER, "<ItemType>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(15, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</ItemType>").build().perform();
			a.sendKeys(Keys.ENTER, "<ItemQty>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(16, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</ItemQty>").build().perform();
			a.sendKeys(Keys.ENTER, "<Unit>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(17, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</Unit>").build().perform();
			a.sendKeys(Keys.ENTER, "<ItemTax>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(18, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</ItemTax>").build().perform();
			a.sendKeys(Keys.ENTER, "<ItemName>").build().perform();
			a.sendKeys(Keys.INSERT, ItemName).build().perform();
			a.sendKeys(Keys.INSERT, "</ItemName>").build().perform();
			a.sendKeys(Keys.ENTER, "<Size>").build().perform();
			a.sendKeys(Keys.INSERT, ItemSize).build().perform();
			a.sendKeys(Keys.INSERT, "</Size>").build().perform();
			a.sendKeys(Keys.ENTER, "<TotalPrice>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(19, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</TotalPrice>").build().perform();
			a.sendKeys(Keys.ENTER, "<BilledPrice>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(20, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</BilledPrice>").build().perform();
			a.sendKeys(Keys.ENTER, "<PointsAccrued>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(28, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</PointsAccrued>").build().perform();
			a.sendKeys(Keys.ENTER, "<Department>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(21, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</Department>").build().perform();
			a.sendKeys(Keys.ENTER, "<Category>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(22, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</Category>").build().perform();
			a.sendKeys(Keys.ENTER, "<Group>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(24, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</Group>").build().perform();
			a.sendKeys(Keys.ENTER, "<ItemId>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(23, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</ItemId>").build().perform();
			a.sendKeys(Keys.ENTER, "</TransactionItem>").build().perform();
			a.sendKeys(Keys.ENTER, "</TransactionItems>").build().perform();
			a.sendKeys(Keys.ENTER, "<PaymentMode>").build().perform();
			a.sendKeys(Keys.ENTER, "<TenderItem>").build().perform();
			a.sendKeys(Keys.ENTER, "<TenderCode>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(25, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</TenderCode>").build().perform();
			a.sendKeys(Keys.ENTER, "<TenderID>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(26, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</TenderID>").build().perform();
			a.sendKeys(Keys.ENTER, "<TenderValue>").build().perform();
			a.sendKeys(Keys.INSERT, s.getCell(27, i).getContents()).build().perform();
			a.sendKeys(Keys.INSERT, "</TenderValue>").build().perform();
			a.sendKeys(Keys.ENTER, "</TenderItem>").build().perform();
			a.sendKeys(Keys.ENTER, "</PaymentMode>").build().perform();
			a.sendKeys(Keys.ENTER, "</Request>").build().perform();
			driver.findElement(By.xpath("//*[@id='btnSubmit']")).click();
			String XMLresponse = driver.findElement(By.xpath("//*[@id='txtResponse']")).getText();
			System.out.println(XMLresponse);
			DocumentBuilder builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
			InputSource sr = new InputSource();
			sr.setCharacterStream(new StringReader(XMLresponse));
			org.w3c.dom.Document doc = builder.parse(sr);
			JSONtag = doc.getElementsByTagName("ReturnMessage").item(0).getTextContent();
			System.out.println(JSONtag);
		}
	}

	public void ExecutesTestcases() {
		x1 = s1.getCell(0, j).getContents();
		x = Integer.parseInt(x1);
		System.out.println(x);
		y1 = s1.getCell(1, j).getContents();
		y = Integer.parseInt(y1);
		System.out.println(y);
		z1 = s1.getCell(2, j).getContents();
		z = Integer.parseInt(z1);
		System.out.println(z);
	}
	public void CommonTypes() throws IOException, InterruptedException {
		if (s.getCell(2, i).getContents().equalsIgnoreCase("dropdown")) {
			new Select(driver.findElement(By.xpath(s.getCell(3, i).getContents())))
					.selectByVisibleText(s.getCell(4, i).getContents());
		} else if (s.getCell(2, i).getContents().equalsIgnoreCase("textbox1")) {
			String abcdef = RandomStringUtils.randomAlphabetic(6);
			System.out.println(abcdef);
			driver.findElement(By.xpath(s.getCell(3, i).getContents())).sendKeys(abcdef);
		} else if (s.getCell(2, i).getContents().equalsIgnoreCase("date")) {
			driver.findElement(By.xpath(s.getCell(3, i).getContents())).sendKeys(timed);
		} else if (s.getCell(2, i).getContents().equalsIgnoreCase("refresh")) {
			driver.navigate().refresh();
		} else if (s.getCell(2, i).getContents().equalsIgnoreCase("textbox")) {
			driver.findElement(By.xpath(s.getCell(3, i).getContents())).sendKeys(s.getCell(4, i).getContents());
		} else if (s.getCell(2, i).getContents().equalsIgnoreCase("alert")) {
			if (s.getCell(c, i).getContents().equalsIgnoreCase("ok")) {
				driver.switchTo().alert().accept();
			} else {
				driver.switchTo().alert().dismiss();
			}
		} else if (s.getCell(2, i).getContents().equalsIgnoreCase("button")
				|| s.getCell(2, i).getContents().equalsIgnoreCase("radiobutton")
				|| s.getCell(2, i).getContents().equalsIgnoreCase("checkbox")) {
			driver.findElement(By.xpath(s.getCell(3, i).getContents())).click();
		} else if (s.getCell(2, i).getContents().equalsIgnoreCase("link")) {
			driver.findElement(By.linkText(s.getCell(0, i).getContents())).click();
		} else if (s.getCell(2, i).getContents().equalsIgnoreCase("url")) {
			driver.get(ProgramUrl);
		} else if (s.getCell(2, i).getContents().equalsIgnoreCase("clear")) {
			driver.findElement(By.xpath(s.getCell(3, i).getContents())).clear();
		} else if (s.getCell(2, i).getContents().equalsIgnoreCase("backspace")) {
			driver.findElement(By.xpath(s.getCell(3, i).getContents())).sendKeys(Keys.BACK_SPACE);
		} else if (s.getCell(2, i).getContents().equalsIgnoreCase("delete")) {
			driver.findElement(By.xpath(s.getCell(3, i).getContents())).sendKeys(Keys.DELETE);
		} else if (s.getCell(2, i).getContents().equalsIgnoreCase("DragandDrop")) {
			Actions act = new Actions(driver);
			WebElement From = driver.findElement(By.xpath(s.getCell(3, i).getContents()));
			WebElement To = driver.findElement(By.xpath(s.getCell(4, i).getContents()));
			// Dragged and dropped.
			act.dragAndDrop(From, To).build().perform();
		} else if (s.getCell(2, i).getContents().equalsIgnoreCase("scrolldown")) {
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("window.scrollBy(0," + s.getCell(4, i).getContents() + ")", "");
		} else if (s.getCell(2, i).getContents().equalsIgnoreCase("scrollup")) {
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("window.scrollBy(0,-" + s.getCell(4, i).getContents() + ")", "");
		} else if (s.getCell(2, i).getContents().equalsIgnoreCase("scrollIntoView")) {
			WebElement element = driver.findElement(By.xpath(s.getCell(3, i).getContents()));
			JavascriptExecutor je = (JavascriptExecutor) driver;
			je.executeScript("arguments[0].scrollIntoView(true);", element);
		} else if (s.getCell(2, i).getContents().equalsIgnoreCase("wait")) {
			Thread.sleep(9000);
		} else if (s.getCell(2, i).getContents().equalsIgnoreCase("ExplicitWait")) {
			WebDriverWait wait = new WebDriverWait(driver, 60);
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(s.getCell(3, i).getContents())));
		} else if (s.getCell(2, i).getContents().equalsIgnoreCase("Mouseover")) {
			Actions action = new Actions(driver);
			action.moveToElement(driver.findElement(By.xpath(s.getCell(3, i).getContents()))).click().perform();
		} else if (s.getCell(2, i).getContents().equalsIgnoreCase("otp")) {
			try {
				// To open a input box
				String otp = JOptionPane.showInputDialog("Enter CODE Here");
				Thread.sleep(5000);
				driver.findElement(By.xpath(s.getCell(3, i).getContents())).sendKeys(otp);
			} catch (Exception e) {
				// TODO: handle exception
			}
		} else if (s.getCell(2, i).getContents().equalsIgnoreCase("Success")) {
			WebElement msg = driver.findElement(By.xpath(s.getCell(3, i).getContents()));
			String SuccessMessage = msg.getText();
			System.out.println(SuccessMessage);
			if (msg.isDisplayed()) {
				System.out.println("pass");
				PassScreenshot(driver, s.getCell(0, i).getContents(), s.getCell(5, i).getContents());
			} else {
				System.out.println("fail");
				FailScreenshot(driver, s.getCell(0, i).getContents(), s.getCell(5, i).getContents());
			}
		} else if (s.getCell(2, i).getContents().equalsIgnoreCase("SuccessF")) {
			WebElement msg = driver.findElement(By.xpath(s.getCell(3, i).getContents()));
			if (msg.isDisplayed()) {
				System.out.println("fail");
				FailScreenshot(driver, s.getCell(0, i).getContents(), s.getCell(5, i).getContents());
			} else {
				System.out.println("pass");
				PassScreenshot(driver, s.getCell(0, i).getContents(), s.getCell(5, i).getContents());
			}
		} else if (s.getCell(2, i).getContents().equalsIgnoreCase("Selected")) {
			WebElement msg = driver.findElement(By.xpath(s.getCell(3, i).getContents()));
			if (msg.isSelected()) {
				System.out.println("pass");
				PassScreenshot(driver, s.getCell(0, i).getContents(), s.getCell(5, i).getContents());
			} else {
				System.out.println("fail");
				FailScreenshot(driver, s.getCell(0, i).getContents(), s.getCell(5, i).getContents());
			}
		} else if (s.getCell(2, i).getContents().equalsIgnoreCase("deselected")) {
			WebElement msg = driver.findElement(By.xpath(s.getCell(3, i).getContents()));
			if (msg.isSelected()) {
				System.out.println("fail");
				FailScreenshot(driver, s.getCell(0, i).getContents(), s.getCell(5, i).getContents());
			} else {
				System.out.println("pass");
				PassScreenshot(driver, s.getCell(0, i).getContents(), s.getCell(5, i).getContents());
			}
		} else if (s.getCell(2, i).getContents().equalsIgnoreCase("Contains")) {
			WebElement msg = driver.findElement(By.xpath(s.getCell(3, i).getContents()));
			String SuccessMessage = msg.getText();
			System.out.println(SuccessMessage);
			if (SuccessMessage.contains(s.getCell(4, i).getContents())) {
				System.out.println("pass");
				PassScreenshot(driver, s.getCell(0, i).getContents(), s.getCell(5, i).getContents());
			} else {
				System.out.println("fail");
				FailScreenshot(driver, s.getCell(0, i).getContents(), s.getCell(5, i).getContents());
			}
		} else if (s.getCell(2, i).getContents().equalsIgnoreCase("ContainsF")) {
			WebElement msg = driver.findElement(By.xpath(s.getCell(3, i).getContents()));
			String SuccessMessage = msg.getText();
			System.out.println(SuccessMessage);
			if (SuccessMessage.contains(s.getCell(4, i).getContents())) {
				System.out.println("fail");
				FailScreenshot(driver, s.getCell(0, i).getContents(), s.getCell(5, i).getContents());
			} else {
				System.out.println("pass");
				PassScreenshot(driver, s.getCell(0, i).getContents(), s.getCell(5, i).getContents());
			}
		} else if (s.getCell(2, i).getContents().equalsIgnoreCase("datevalidation")) {
			WebElement msg = driver.findElement(By.xpath(s.getCell(3, i).getContents()));
			String SuccessMessage = msg.getText();
			System.out.println(SuccessMessage);
			if (SuccessMessage.contains(timed)) {
				System.out.println("pass");
				PassScreenshot(driver, s.getCell(0, i).getContents(), s.getCell(5, i).getContents());
			} else {
				System.out.println("fail");
				FailScreenshot(driver, s.getCell(0, i).getContents(), s.getCell(5, i).getContents());
			}
		} else if (s.getCell(2, i).getContents().equalsIgnoreCase("Enabled")) {
			WebElement msg = driver.findElement(By.xpath(s.getCell(3, i).getContents()));
			if (msg.isEnabled()) {
				System.out.println("pass");
				PassScreenshot(driver, s.getCell(0, i).getContents(), s.getCell(5, i).getContents());
			} else {
				System.out.println("fail");
				FailScreenshot(driver, s.getCell(0, i).getContents(), s.getCell(5, i).getContents());
			}
		} else if (s.getCell(2, i).getContents().equalsIgnoreCase("ClickableF")) {
			WebElement button = driver.findElement(By.xpath(s.getCell(3, i).getContents()));
			if (button.isDisplayed()) {
				System.out.println("fail");
				FailScreenshot(driver, s.getCell(0, i).getContents(), s.getCell(5, i).getContents());
			} else {
				System.out.println("pass");
				PassScreenshot(driver, s.getCell(0, i).getContents(), s.getCell(5, i).getContents());
			}
		} else if (s.getCell(2, i).getContents().equalsIgnoreCase("equals")) {
			WebElement msg = driver.findElement(By.xpath(s.getCell(3, i).getContents()));
			String SuccessMessage = msg.getAttribute("value");
			System.out.println(SuccessMessage);
			if (SuccessMessage.equalsIgnoreCase(s.getCell(4, i).getContents())) {
				System.out.println("pass");
				PassScreenshot(driver, s.getCell(0, i).getContents(), s.getCell(5, i).getContents());
			} else {
				System.out.println("fail");
				FailScreenshot(driver, s.getCell(0, i).getContents(), s.getCell(5, i).getContents());
			}
		} else if (s.getCell(2, i).getContents().equalsIgnoreCase("getsize")) {
			List<WebElement> all = driver.findElements(By.xpath(s.getCell(3, i).getContents()));
			int n = all.size();
			System.out.println(n);
			String number = s.getCell(4, i).getContents();
			int Number = Integer.parseInt(number);
			if (n == Number) {
				System.out.println("pass");
				PassScreenshot(driver, s.getCell(0, i).getContents(), s.getCell(5, i).getContents());
			} else {
				System.out.println("fail");
				FailScreenshot(driver, s.getCell(0, i).getContents(), s.getCell(5, i).getContents());
			}
		} else if (s.getCell(2, i).getContents().equalsIgnoreCase("validateselecteddropdown")) {
			Select select = new Select(driver.findElement(By.xpath(s.getCell(3, i).getContents())));
			WebElement option = select.getFirstSelectedOption();
			String defaultItem = option.getText();
			System.out.println(defaultItem);
			if (defaultItem.contains(s.getCell(4, i).getContents())) {
				System.out.println("pass");
				PassScreenshot(driver, s.getCell(0, i).getContents(), s.getCell(5, i).getContents());
			} else {
				System.out.println("fail");
				FailScreenshot(driver, s.getCell(0, i).getContents(), s.getCell(5, i).getContents());
			}

		} else if (s.getCell(2, i).getContents().equalsIgnoreCase("validateselecteddropdownvalue")) {
			Select select = new Select(driver.findElement(By.xpath(s.getCell(3, i).getContents())));
			WebElement option = select.getFirstSelectedOption();
			String defaultItem = option.getText();
			System.out.println(defaultItem);
			if (defaultItem.equals(s.getCell(4, i).getContents())) {
				select.selectByIndex(2);
				WebElement option1 = select.getFirstSelectedOption();
				String defaultItem1 = option1.getText();
				System.out.println(defaultItem1);
				if (!defaultItem.equals(s.getCell(4, i).getContents())) {
					FailScreenshot(driver, s.getCell(0, i).getContents(), s.getCell(5, i).getContents());
					System.out.println("fail");
				} else {
					System.out.println("pass");
					PassScreenshot(driver, s.getCell(0, i).getContents(), s.getCell(5, i).getContents());
				}
			}
		} else if (s.getCell(2, i).getContents().equalsIgnoreCase("notequals")) {
			WebElement msg = driver.findElement(By.xpath(s.getCell(3, i).getContents()));
			String SuccessMessage = msg.getAttribute("value");
			System.out.println(SuccessMessage);
			if (!SuccessMessage.equals(s.getCell(4, i).getContents())) {
				System.out.println("pass");
				PassScreenshot(driver, s.getCell(0, i).getContents(), s.getCell(5, i).getContents());
			} else {
				System.out.println("fail");
				FailScreenshot(driver, s.getCell(0, i).getContents(), s.getCell(5, i).getContents());
			}
		} else if (s.getCell(2, i).getContents().equalsIgnoreCase("SuccessFail")) {
			try {
				WebElement msg = driver.findElement(By.xpath(s.getCell(3, i).getContents()));
				msg.isDisplayed();
				System.out.println("fail");
				FailScreenshot(driver, s.getCell(0, i).getContents(), s.getCell(5, i).getContents());
			} catch (Exception e) {
				System.out.println("pass");
				PassScreenshot(driver, s.getCell(0, i).getContents(), s.getCell(5, i).getContents());
			}
		} else if (s.getCell(2, i).getContents().equalsIgnoreCase("Successpass")) {
			try {
				WebElement msg = driver.findElement(By.xpath(s.getCell(3, i).getContents()));
				msg.isDisplayed();
				System.out.println("pass");
				PassScreenshot(driver, s.getCell(0, i).getContents(), s.getCell(5, i).getContents());
			} catch (Exception e) {
				System.out.println("fail");
				FailScreenshot(driver, s.getCell(0, i).getContents(), s.getCell(5, i).getContents());
			}
		} else if (s.getCell(2, i).getContents().equalsIgnoreCase("getcurrenturl")) {
			String url = driver.getCurrentUrl();
			if (url.contains(s.getCell(3, i).getContents())) {
				System.out.println("pass");
				PassScreenshot(driver, s.getCell(0, i).getContents(), s.getCell(5, i).getContents());
			} else {
				System.out.println("fail");
				FailScreenshot(driver, s.getCell(0, i).getContents(), s.getCell(5, i).getContents());
			}
		} else if (s.getCell(2, i).getContents().equalsIgnoreCase("popup")) {
			try {
				Alert alertDialog = driver.switchTo().alert();
				// Get the alert text
				String alertText = alertDialog.getText();
				System.out.println(alertText);
				// Click the OK button on the alert.
				alertDialog.accept();
				alertText.equalsIgnoreCase(s.getCell(3, i).getContents());
				System.out.println("pass");
				PassScreenshot(driver, s.getCell(0, i).getContents(), s.getCell(5, i).getContents());
			} catch (Exception e) {
				System.out.println("fail");
				FailScreenshot(driver, s.getCell(0, i).getContents(), s.getCell(5, i).getContents());
			}
		} else if (s.getCell(2, i).getContents().equalsIgnoreCase("findelement")) {
			for (int j = 1; j <= 5; j++) {
				try {
					if (driver.findElement(By.xpath((s.getCell(3, i).getContents()))).isDisplayed()) {
						System.out.println("pass");
						PassScreenshot(driver, s.getCell(0, i).getContents(), s.getCell(5, i).getContents());
						break;
					}
				} catch (Exception e) {
					driver.findElement(By.xpath((s.getCell(4, i).getContents()))).click();
				}
			}
		} else if (s.getCell(2, i).getContents().equalsIgnoreCase("findelementFail")) {
			for (int j = 1; j <= 5; j++) {
				try {
					if (driver.findElement(By.xpath((s.getCell(3, i).getContents()))).isDisplayed()) {
						System.out.println("pass");
						FailScreenshot(driver, s.getCell(0, i).getContents(), s.getCell(5, i).getContents());
					} else {
						driver.findElement(By.xpath((s.getCell(4, i).getContents()))).click();
					}
				} catch (Exception e) {
					System.out.println("pass");
					PassScreenshot(driver, s.getCell(0, i).getContents(), s.getCell(5, i).getContents());
				}
			}
		} else if (s.getCell(2, i).getContents().equalsIgnoreCase("switchtowindow")) {
			Set<String> windows = driver.getWindowHandles();
			Iterator<String> itr = windows.iterator();
			String ID1 = itr.next();
			System.out.println(ID1);
			String ID2 = itr.next();
			System.out.println(ID2);
			Thread.sleep(5000);
			driver.switchTo().window(ID2);
		}
		if (s.getCell(2, i).getContents().equalsIgnoreCase("paginationcompare")) {
			String msg = driver.findElement(By.xpath(s.getCell(3, i).getContents())).getText();
			System.out.println(msg);
			String msg1 = driver.findElement(By.xpath(s.getCell(4, i).getContents())).getAttribute("value");
			System.out.println(msg1);
			String twoChars = "";
			if (msg.length() > 4) {
				twoChars = msg.substring(3, 4);
			} else {
				twoChars = msg;
			}
			System.out.println(twoChars);
			if (twoChars.equalsIgnoreCase(msg1)) {
				System.out.println("pass");
				PassScreenshot(driver, s.getCell(0, i).getContents(), s.getCell(5, i).getContents());
			} else {
				System.out.println("fail");
				FailScreenshot(driver, s.getCell(0, i).getContents(), s.getCell(5, i).getContents());
			}
		}
	}

	
	
	public void thread1() throws InterruptedException {
		Thread.sleep(5000);
	}

	public static void set_flag_checkTimeStamp(WebDriver _OpenBrowserDriver) {
		// TODO Auto-generated method stub

	}
	 public static native void sleep(long millis) throws InterruptedException;

	
		// TODO Auto-generated method stub
		public static void Thread_Sleep(int k) throws InterruptedException {
			Thread.sleep(k*1000);
		}
		public static int getHours() {
			Date d= new Date();
			 int hour = d.getHours();
			return hour;
		}
		public static int getMins() {
			Date d= new Date();
			 @SuppressWarnings("deprecation")
			int min = d.getMinutes();
			return min;
		}
		public static int getSeconds() {
			Date d= new Date();
			 int sec = d.getSeconds();
			return sec;
		}

	}

