package PageObeject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	
	
	WebDriver driver;
	
	public LoginPage(WebDriver driver) {
		this.driver=driver;
	}
	
	By txt_username=By.id("user-name");
	By txt_password=By.id("password");
	By btn_login=By.id("login-button");
	By logo_label=By.xpath("//div[@class='app_logo']");
	 
	
	public void enterusername(String Username) {
		
		driver.findElement(txt_username).sendKeys(Username);
	}
	
	public void enterPassword(String Password) {
		driver.findElement(txt_password).sendKeys(Password);
	}
	
	public void clickLogin() {
		driver.findElement(btn_login).click();
	}
	
	public void AppLogoDisplayed() {
		driver.findElement(logo_label).isDisplayed();
	}
	public void Userlogin(String Username,String Password) {
		driver.findElement(txt_username).sendKeys(Username);
		driver.findElement(txt_password).sendKeys(Password);
		driver.findElement(btn_login).click();
	}



}