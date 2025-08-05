package StepDefprod;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Login extends GivenData  {

	
	@Given("navigate to URL")
	public void navigate_to_url() {
driver=new FirefoxDriver();
driver.manage().window().maximize();
driver.get(Prodlink);
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));

	}

	@When("User Enter username and Password")
	public void user_enter_username_and_password() {
		System.out.println("Test");
	}

	@Then("click on login button")
	public void click_on_login_button() {
		System.out.println("Test");
	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
