Feature: Customers

	Background:Below are the common steps for each scenario
	Given User launch chrome browser
	When User opens URL "https://admin-demo.nopcommerce.com/login"
	And User enters Email as "admin@yourstore.com" and Password as "admin"
	And click on Login
	Then User can view Dashboard
	
@sanity
Scenario: Add new Customer
	
	When User click on Customers Menu
	And click on customers Menu Item
	And click on Add new button
	Then User can view Add new custmer page
	When User enter cutomer info
	And click on Save buttton
	Then User can view confirmation message "The new customer has been added successfully."
	And close browser
	
@regression
Scenario: Search Customer By EmailId
	
	When User click on Customers Menu
	And click on customers Menu Item 
	And Enter customer email
	When click on Search button
	Then User should found Email in the search table 
	And close browser
	
@regression
Scenario: Search Customer by Name
	
	When User click on Customers Menu
	And click on customers Menu Item 
	And Enter customer FirstName 
	And Enter customer LastName 
	When click on Search button 
	Then User should found Name in the search table 
	And close browser 
