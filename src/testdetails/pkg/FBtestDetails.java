package testdetails.pkg;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pagedetails.pkg.FBCreateAccount;
import pagedetails.pkg.FbForgotPassword;
import pagedetails.pkg.FbLoginPage;

public class FBtestDetails {
	WebDriver driver;
	
	@BeforeTest
	public void browsersetup() {
		 driver = new ChromeDriver();
	}
	
	@BeforeMethod
	public void pageload() {
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}
	
	@Test
	public void test() throws InterruptedException {
		FbLoginPage ob = new FbLoginPage(driver);
		ob.setvalues("Anu", "23");
		ob.loginbtn();
		
		FbForgotPassword ob1 = new FbForgotPassword(driver);
		ob1.setValues1("2345");
		ob1.continuebtn();
		
		FBCreateAccount ob2 = new FBCreateAccount(driver);
		ob2.setValues2("Riya", "Raj", "04", "August", "2001", "Female", "67857", "r123");
		ob2.submitBtn();
		
	}

}
