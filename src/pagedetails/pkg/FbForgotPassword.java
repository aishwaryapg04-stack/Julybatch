package pagedetails.pkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FbForgotPassword {
WebDriver driver;
	
	@FindBy(xpath = "//*[@id=\"_r_2_\"]")
	WebElement txt;
	
	@FindBy(xpath = "//*[@id=\"mount_0_0_T+\"]/div/div[1]/div/div[2]/div/div/div[1]/div[1]/div/div/div/div[1]/div[1]/div/div/div/div/div/div[1]/div[3]/div/div/div/div/div/div/div/div")
	WebElement cbtn;
	
    public FbForgotPassword(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
    
    public void setValues1(String PH) throws InterruptedException {
    	txt.sendKeys(PH);
    	Thread.sleep(1000);
    }
    
    public void continuebtn() {
    	cbtn.click();
    }
    

	
	

}
