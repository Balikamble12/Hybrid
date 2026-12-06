package Apputils;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;

import PageObjectModule.Login_page;
import io.cucumber.java.Before;

public class Baseclass extends  readconfig {

  
  

    protected WebDriver driver;
    Login_page lp;

    @BeforeMethod
    @Parameters("Browser")
    
    public void LaunchApp(String Browser) {

        if (Browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        }
        else if (Browser.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        }
        else {
            throw new IllegalArgumentException(
                "Browser not supported: " + Browser
            );
        }

        driver.manage().deleteAllCookies();
        driver.manage().window().maximize();

        driver.get(Geturl());

        lp = new Login_page(driver);

        lp.UserEnterUsername();
        lp.userEnterpassword();
        lp.clickOnLogin();
    }

  @BeforeClass
	
	public void Beforeclassmethod(){
		System.out.println("Before class Executed");
	}
	
	
	@BeforeSuite
	public void BeforeSuitmehtod() {
		System.out.println("BeforSuiteRun");
	}

    @AfterMethod
    public void close(ITestResult sc) throws IOException {

        if (driver != null) {
           Screenshot(sc);
            driver.close();
        }
    }
    
    

	public void dropdowntext(WebElement element, String text) {
		Select obj= new Select(element);
		obj.selectByVisibleText(text);
	}
	public void dropdownIndex(WebElement element, int number) {
	Select obj= new Select(element);
	obj.selectByIndex(number);
	}
	public void dropdownVisibleValue(WebElement element, String value) {
		Select obj= new Select(element);
		obj.selectByValue(value);
	}

	
	public void Screenshot( ITestResult result) throws IOException {
		   if (result.getStatus() == ITestResult.FAILURE) {

			String scenarioName= result.getName();
					System.out.println(scenarioName);
				
		String filename =scenarioName.replaceAll("[^a-zA-Z0-9]", "_");
		String uniquestring= new SimpleDateFormat("HH_mm_ss").format(new Date());
		
		
		TakesScreenshot ts= (TakesScreenshot)driver;
		File src= ts.getScreenshotAs(OutputType.FILE);
		File destfile= new File("D:\\Automation\\HybridFramework\\Screenshot\\"+filename+"_"+uniquestring+".png");
		FileUtils.copyFile(src, destfile);
	}
}

    
}
