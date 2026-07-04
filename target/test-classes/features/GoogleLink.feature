@Alltest
Feature: This file hold demo of tag scenarios

@Gmail
Scenario: Validate Gmail link
Given User lunch google page "https://google.co.in"
When  user click on gmail
Then  user validate gmail page
When user close the browser


@Image
Scenario: Validate image link
Given User lunch google page "https://google.co.in"
When User click image link
Then User validate image page
When user close the browser

@Advertising
Scenario: Validate Advartising link
Given User lunch google page "https://google.co.in"
When User click Advartising link
Then User validate Advartising page
When user close the browser

 
