/*package StepDefination;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import PageObeject.LoginPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class POM_LoginStepDefination {
	
	WebDriver driver;
	LoginPage login;
	
	
	@Given("User is on login page")
	public void user_is_on_login_page() throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
		driver=new ChromeDriver();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(35));
		driver.get("https://www.saucedemo.com/v1/");
		Thread.sleep(3000);
		
	}

	 
	@When("User enters Valid {string} and {string}")
	public void user_enters_valid_and(String Username, String Password) {
	    // Write code here that turns the phrase above into concrete actions
		login=new LoginPage(driver);
		login.enterusername(Username);
		login.enterPassword(Password);
				
	}

	@And("Click on login button")
	public void click_on_login_button() {
	    // Write code here that turns the phrase above into concrete actions
	
		login.clickLogin();
	}

	@Then("User is navigated to Home page")
	public void user_is_navigated_to_home_page() {
	    // Write code here that turns the phrase above into concrete actions
		login.AppLogoDisplayed();
	}

	@And("Close the Browser")
	public void close_the_browser() {
	    // Write code here that turns the phrase above into concrete actions
		driver.close();
	}

}
*/