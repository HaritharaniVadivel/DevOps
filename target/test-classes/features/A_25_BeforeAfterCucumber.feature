Feature: This file holds to validate double click functionality

Scenario: To validate double click functionality
Given User lunch the URL 
When User double click the button
When User get the text from alert
And User accept the alert
Then User close the browser