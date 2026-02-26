package stepDefinitions;

import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;

import pageObjects.CustomersPage;
import pageObjects.LoginPage;
import pageObjects.SearchCustomerPage;

public class BaseClass {


	public static WebDriver driver;
	public LoginPage lp;
	public CustomersPage cp;
	public SearchCustomerPage scp;
	public org.apache.log4j.Logger logger;
	public Properties configProp;
	
	public static String randomstring()
	{
		String generatedstring=RandomStringUtils.randomAlphabetic(5);
		return generatedstring;
	}
}
