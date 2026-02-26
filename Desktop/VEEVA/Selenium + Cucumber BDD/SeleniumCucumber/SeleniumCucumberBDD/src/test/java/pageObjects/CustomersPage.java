package pageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CustomersPage {

public WebDriver ldriver;
	
	public CustomersPage(WebDriver rdriver)
	{
		ldriver=rdriver;
		PageFactory.initElements(rdriver,this);
	}
	
	By lnkCustomers_menu = By.xpath("//a[@href='#']//p[contains(text(),'Customers')]");
	
	By lnkCustomers_menuitem = By.xpath("//a[@href='/Admin/Customer/List']//p[contains(text(),'Customers')]");

	By btnAddnew=By.xpath("//a[normalize-space()='Add new']");

	By txtEmail=By.xpath("//input[@id='Email']");

	By txtPassword=By.xpath("//input[@id='Password']");
	
	By txtcustomerRoles = By.xpath("//span[contains(@class,'select2-selection--multiple')]");

	By lstitemAdministrator=By.xpath("//li[contains(text(),'Administrators')]");

	By lstitemRegistered=By.xpath("//li[contains(text(),'Registered')]");

	By lstitemGuest=By.xpath("//li[contains(text(),'Guests')]");

	By lstitemVendors=By.xpath("//li[contains(text(),'Vendors')]");
	
	By drpmgrOfVendor=By.xpath("//*[@id='VendorId']");
	
	By rdMaleGender=By.xpath("//input[@id='Gender_Male']");
	
	By rdFemaleGender=By.xpath("//input[@id='Gender_Female']");
	
	By txtFirstName=By.xpath("//input[@id='FirstName']");
	
	By txtLastName=By.xpath("//input[@id='LastName']");
	
	By txtCompanyName=By.xpath("//input[@id='Company']");
	
	By txtAdminContent=By.xpath("//textarea[@id='AdminComment']");
	
	By btnSave=By.xpath("//button[@name='save']");
	
	public String getPageTitle()
	{
		return ldriver.getTitle();
	}

	public void clickOnCustomersMenu() {
	    By customersMenu = By.xpath("//a[@href='#']//p[contains(text(),'Customers')]");
	    
	    WebDriverWait wait = new WebDriverWait(ldriver, Duration.ofSeconds(10));
	    WebElement menu = wait.until(ExpectedConditions.visibilityOfElementLocated(customersMenu));
	    
	    JavascriptExecutor js = (JavascriptExecutor) ldriver;
	    js.executeScript("arguments[0].click();", menu);
	}
	
	public void clickOnCustomersMenuItem() {
	    WebElement submenu = ldriver.findElement(By.xpath("//a[@href='/Admin/Customer/List']//p[contains(text(),'Customers')]"));
	    JavascriptExecutor js = (JavascriptExecutor) ldriver;
	    js.executeScript("arguments[0].click();", submenu);
	}
	
	public void clickOnAddnew()
	{
		ldriver.findElement(btnAddnew).click();
	}
	
	public void setEmail(String email)
	{
		ldriver.findElement(txtEmail).sendKeys(email);;
	}
	
	public void setPassword(String password)
	{
		ldriver.findElement(txtPassword).sendKeys(password);
	}
	
	public void setFirstName(String fname)
	{
		ldriver.findElement(txtFirstName).sendKeys(fname);;
	}
	
	public void setLastName(String lname)
	{
		ldriver.findElement(txtLastName).sendKeys(lname);;
	}
	
	public void setGender(String gender)
	{
		if(gender.equals("Male"))
		{
			ldriver.findElement(rdMaleGender).click();
		}
		else if(gender.equals("Female"))
		{
			ldriver.findElement(rdFemaleGender).click();
		}
		else
		{
			ldriver.findElement(rdMaleGender).click();
		}
		
	}
	
	public void setCompanyName(String cname)
	{
		ldriver.findElement(txtCompanyName).sendKeys(cname);
	}
	
	public void setCustomerRoles(String role) {
	    Select roles = new Select(ldriver.findElement(By.id("SelectedCustomerRoleIds")));
	    roles.deselectByVisibleText("Registered"); 
	    roles.selectByVisibleText(role);
	}
	
	public void setManagerOfVendor(String value)
	{
		Select drp=new Select(ldriver.findElement(drpmgrOfVendor));
		drp.selectByVisibleText(value);
	}
	
	public void setAdminContent(String text)
	{
		ldriver.findElement(txtAdminContent).sendKeys(text);
	}
	
	public void clickSave()
	{
		ldriver.findElement(btnSave).click();;
	}
	
}
