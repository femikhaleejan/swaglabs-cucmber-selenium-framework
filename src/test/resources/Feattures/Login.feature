Feature:Swag Labs Login Functionality
	
  Background: 
  Given user is on the Swag Labs login page
    
  Scenario: Valid user login
    When user enters valid username and password
    And clicks the login button
    Then user should be redirected to the products page

 Scenario: Invalid user login
    When user enters invalid username or password
    And clicks the login button
    Then an error message should be displayed
