package pagedetails.pkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FbLoginPage {
	WebDriver driver;
	
	@FindBy(name="email")
	WebElement username;
	
	@FindBy(name="pass")
	WebElement password;
	
	@FindBy(xpath = "//*[@id=\"login_form\"]/div/div[1]/div/div[3]/div/div/div/div[1]")
	WebElement login;
	
	@FindBy(xpath = "//*[@id=\"login_form\"]/div/div[1]/div/div[4]/div/a/div/div[1]/div/span/span")
	WebElement fbtn;
	
	@FindBy(xpath = "//*[@id=\"login_form\"]/div/div[1]/div/div[5]/div/a/div/div[1]")
	WebElement cbtn;
	
	public FbLoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void setvalues(String UN , String PSWD) throws InterruptedException {
		System.out.println("Login");
		username.sendKeys(UN);
		password.sendKeys(PSWD);
		Thread.sleep(1000);
	}
	
	public void loginbtn() throws InterruptedException {
		login.click();
		Thread.sleep(1000);
		fbtn.click();
		Thread.sleep(1000);
		cbtn.click();
		
	}

}
