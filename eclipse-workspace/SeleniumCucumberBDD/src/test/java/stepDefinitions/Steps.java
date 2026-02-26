package stepDefinitions;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.CustomersPage;
import pageObjects.LoginPage;
import pageObjects.SearchCustomerPage;

public class Steps extends BaseClass{
	
	
	Logger logger;
	@Before
	public void setup() throws IOException
	{

		logger = Logger.getLogger("nopCommerce");
		PropertyConfigurator.configure("Log4j.properties");
		
	
		Properties configProp = new Properties();
		FileInputStream configPropfile=new FileInputStream("config.properties");
		configProp.load(configPropfile);
		
		String br=configProp.getProperty("browser");
		if(br.equals("chrome"))
		{
			driver=new ChromeDriver();
		}
		
		else if(br.equals("edge"))
		{
			driver=new EdgeDriver();
		}
		
		
		logger.info("*******Launching browser********");
	}
	
	@Given("User launch chrome browser")
	public void user_launch_chrome_browser()
	{
		lp=new LoginPage(driver);
	}
	
	@When("User opens URL {string}")
	public void user_opens_url(String url) 
	{
		logger.info("*******Opening URL********");
		driver.get(url);
		driver.manage().window().maximize();
	}

	@When("User enters Email as {string} and Password as {string}")
	public void user_enters_email_as_and_password_as(String email, String password) {
		logger.info("*******Providing login details********");
	  lp.setUserName(email);
	  lp.setPassword(password);
	}

	@When("click on Login")
	public void click_on_login() {
		logger.info("*******Started login process********");
		 lp.clickLogin();
	}


	@Then("User can view Dashboard")
	public void user_can_view_dashboard() {
	    cp = new CustomersPage(driver);

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.titleContains("Dashboard"));

	    Assert.assertEquals("Dashboard / nopCommerce administration", cp.getPageTitle());
	}

	@Then("Page Title should be {string}")
	public void page_title_should_be(String title) {
	 if(driver.getPageSource().contains("Login was unsuccessfull."))
	 {
		 driver.close();
		 logger.info("*******Login Passed********");
		 Assert.assertTrue(false);
	 }
	 else
	 {
		 logger.info("*******Login Failed********");
		 Assert.assertEquals(title,driver.getTitle());
	 }
	}

	@When("user click on Log out link")
	public void user_click_on_log_out_link() throws InterruptedException {
		logger.info("*******Loggingout********");
		lp.clickLogout();
		Thread.sleep(2000);
	 
	}
	
	@When("User click on Customers Menu")
	public void user_click_on_customers_menu() throws InterruptedException {
		
	   cp.clickOnCustomersMenu();
	}

	@When("click on customers Menu Item")
	public void click_on_customers_menu_item() throws InterruptedException {
	  cp.clickOnCustomersMenuItem();
	}

	@When("click on Add new button")
	public void click_on_add_new_button() throws InterruptedException {
	   cp.clickOnAddnew();
	   Thread.sleep(2000);
	}

	@Then("User can view Add new custmer page")
	public void user_can_view_add_new_custmer_page() {
	   Assert.assertEquals("Add a new customer / nopCommerce administration", cp.getPageTitle());
	}

	@When("User enter cutomer info")
	public void user_enter_cutomer_info() throws InterruptedException {
		logger.info("*******Adding new Customer********");
		String email=randomstring()+"@gmail.com";
		cp.setEmail(email);
		cp.setPassword("test123");
		cp.setFirstName("Rishi");
		cp.setLastName("Valluri");
		cp.setGender("Female");
		cp.setCompanyName("busyQA");
		cp.setCustomerRoles("Guests");
		Thread.sleep(2000);
		cp.setManagerOfVendor("Vendor 2");
		cp.setAdminContent("This is for testing...");
		

	}
	
	@When("click on Save buttton")
	public void click_on_save_buttton() throws InterruptedException {
		logger.info("*******Saving customer data********");
	   cp.clickSave();
	   Thread.sleep(2000);
	}

	@Then("User can view confirmation message {string}")
	public void user_can_view_confirmation_message(String msg) {
	    Assert.assertTrue(driver.findElement(By.tagName("body")).getText().contains("The new customer has been added successfully."));
	}

	@When("Enter customer email")
	public void enter_customer_email() {
		logger.info("*******Searching for customer********");
	    scp=new SearchCustomerPage(driver);
	    scp.setEmail("ddMmt@gmail.com");
	}
	@When("click on Search button")
	public void click_on_search_button() throws InterruptedException {
	    scp.clickSearch();
	    Thread.sleep(3000);
	}
	@Then("User should found Email in the search table")
	public void user_should_found_email_in_the_search_table() {
	    boolean status=scp.searchCustomerByEmail("ddMmt@gmail.com");
	    Assert.assertEquals(true, status);
	}

	@When("Enter customer FirstName")
	public void enter_customer_first_name() {
	    scp=new SearchCustomerPage(driver);
	    scp.setFirstNamefname("Test");
	}

	@When("Enter customer LastName")
	public void enter_customer_last_name() {
	    scp.setLastName("Foo");
	}

	@Then("User should found Name in the search table")
	public void user_should_found_name_in_the_search_table() {
	    boolean status=scp.searchCustomerByName("Test Foo");
	    Assert.assertEquals(true,status);
	}


	
	@Then("close browser")
	public void Close_browser()
	{
		if(driver!=null)
		{
			logger.info("*******Closing browser********");
			BaseClass.driver.quit();
		}
	}

}
