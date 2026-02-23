Feature:This is background demo
Scenario:Test menu items

Given User access the saucedemo app login page
When User enter valid creds
And click on breadcrum icon
Then User should be able to see the menu items


Scenario:Verify add to cart functionality

Given User access the saucedemo app login page
When Users enters valid creds
And Click on Add to button
Then Item should be added to the cart