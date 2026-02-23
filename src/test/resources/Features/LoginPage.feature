Feature:Login page Automation of Saucedemo App

Scenario Outline: check login is Successful with Valid Credential
#Scenario:Check login is Successful with Valid Credentials
Given User is on login page
#When User enters Valid Username and Password
When User enters Valid "<Username>" and "<Password>"
And Click on login button
Then User is navigated to Home page
And Close the Browser

Examples:
|	Username	|	Password	|
|	standard_user	|	secret_sauce	|
#|	locked_out_user	|	secret_sauce	|
#|	problem_user	|	secret_sauce	|
#|	performance_glitch_user	|	secret_sauce	|

