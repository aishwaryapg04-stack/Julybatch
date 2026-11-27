package pagedetails.pkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FBCreateAccount {
WebDriver driver;
	
	@FindBy(xpath = "//*[@id=\"_R_1cl2p4jikacppb6amH1_\"]")
	WebElement firstname;
	
	@FindBy(xpath = "//*[@id=\"_R_1kl2p4jikacppb6amH1_\"]")
	WebElement surname;
	
	@FindBy(xpath = "//*[@id=\"_r_3_\"]/div")
	WebElement date;
	
	@FindBy(xpath = "//*[@id=\"_r_9_\"]/div")
	WebElement month;
	
	@FindBy(xpath = "//*[@id=\"_r_f_\"]/div")
	WebElement year;
	
	@FindBy(xpath = "//*[@id=\"_R_mad6p4jikacppb6amH2_\"]/div")
	WebElement gender;
	
	@FindBy(xpath = "//*[@id=\"_R_6ad8p4jikacppb6amH1_\"]")
	WebElement mobile;
	
	@FindBy(xpath = "//*[@id=\"_R_clap4jikacppb6amH1_\"]")
	WebElement password;
	
	@FindBy(xpath = "//*[@id=\"mount_0_0_pt\"]/div/div[1]/div/div/div/div/div[1]/div/div/div/div[1]/div[1]/div/div/div/div/div/div/div/div/div/div[1]/div[2]/div/div/div/div/div/div/div/div[9]/div/div/div[1]/div/div/div/div[1]")
	WebElement submit;
	
	public FBCreateAccount(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void setValues2(String FN , String SN, String D, String M, String Y, String GEN, String MOB, String PSWD) {
		firstname.sendKeys(FN);
		surname.sendKeys(SN);
		date.sendKeys(D);
		month.sendKeys(M);
		year.sendKeys(Y);
		gender.sendKeys(GEN);
		mobile.sendKeys(MOB);
		password.sendKeys(PSWD);	
	}
	
	public void submitBtn() {
		submit.click();
	}
	
	
	
	
	
	

}
