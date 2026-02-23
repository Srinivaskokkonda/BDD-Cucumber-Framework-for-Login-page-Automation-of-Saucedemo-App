
package StepDefination;

import java.time.Duration;
import org.openqa.selenium.By; 
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import PageFactory.HomePageFactory;
import PageFactory.loginPageFactory;
import
io.cucumber.java.en.And; import io.cucumber.java.en.Given; import
io.cucumber.java.en.Then; import io.cucumber.java.en.When;

public class PageFactoryLoginStepDefination {


	static WebDriver driver;
	loginPageFactory login;
	HomePageFactory home;

	@Given("User is on login page")
	public void user_is_on_login_page() throws InterruptedException {
		// Write code here that turns the phrase above into concrete actions 
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(35));
		driver.get("https://www.saucedemo.com/v1/"); 
		//Thread.sleep(3000);

	}


	@When("User enters Valid Username and Password")
	public void user_enters_valid_username_and_password() {
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce"); 
	}

	@When("User enters Valid {string} and {string}")
	public void user_enters_valid_and(String Username, String Password) { 
		// Write code here that turns the phrase above into concrete actions
		login=new loginPageFactory(driver);
		login.enterusername(Username);
		login.enterpassword(Password);
	}

	@And("Click on login button") 
	public void click_on_login_button() {
		// Write code here that turns the phrase above into concrete actions
		login.clickonLoginBotton();
	}

	@Then("User is navigated to Home page") 
	public void user_is_navigated_to_home_page() { 
		
		//Assert.assertTrue(driver.findElements(By.xpath("//div[@class='app_logo']")).
			//	size()>0,"User is navigated to Home page");
		home=new HomePageFactory(driver);
		home.iscartDisplayed();
	}

	@And("Close the Browser")
	public void close_the_browser() { 
		// Write code here that turns the phrase above into concrete actions
		//driver.close(); 
		driver.quit();//to avoid WebSocket$Listener onError we use driver.quite() method
	}

}
