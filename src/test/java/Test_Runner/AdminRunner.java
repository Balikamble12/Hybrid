package Test_Runner;

import org.openqa.selenium.WebDriver;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Apputils.Baseclass;
import Apputils.TestNgListnerer;
import PageObjectModule.Admin_page;
import PageObjectModule.Leave_page;
import PageObjectModule.Login_page;

@Listeners(Apputils.TestNgListnerer.class)
public class AdminRunner extends Baseclass {
	
	 Admin_page ad;
	 
	 @BeforeMethod
	  public void initPage() {
	   ad = new Admin_page(driver);  // driver is already initialized in Baseclass
	    }
	 
	@Test(enabled= true, groups= "smoke")
	public void ValidateAdminFunctionlity() throws InterruptedException {
		
		ad.userClickOnAdminButton();
		ad.UserEnterAdminUserName();
		ad.userSelectUserRole();
		ad.userEnterEmpName();
		ad.UserSelectStatus();
		ad.UserClickOnSearch();
		ad.userValidateaAdminRecord();
		System.out.println("adminrunner run priority =2");
				}
		
		
	@Test(enabled= true, groups= "smoke")
public void UservalidateusernameClear() throws InterruptedException {
ad.userClickOnAdminButton();
ad.UserEnterAdminUserName();
ad.UserClearAdminUsername();
ad.UserValidateUsernameblank();
System.out.println("adminrunner run priority=1");
		
	
}
	
}
