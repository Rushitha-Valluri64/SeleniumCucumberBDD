package stepDefinitions;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class OrangeHRMSteps {
	
	WebDriver driver;
	
	@Given("I launch chrome browser")
	public void i_launch_chrome_browser() {
		driver=new ChromeDriver();
	}
	
	@When("I open Orange hrm open page")
	public void i_open_orange_hrm_open_page() throws InterruptedException {
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(3000);
	}
	
	@Then("I verify that the logo present on the page")
	public void i_verify_that_the_logo_present_on_the_page() {
		boolean status=driver.findElement(By.xpath("//div[@class='orangehrm-login-logo']//img[@alt='orangehrm-logo']")).isDisplayed();
		Assert.assertEquals(true, status);
	}
	

	@Then("Close Browser")
	public void close_browser() {
	    if (driver != null) {
	        driver.quit();
	    }
	}


}
