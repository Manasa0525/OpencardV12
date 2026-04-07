#I was created for the testing 
@SmokeScenario
Feature: Login functionality

Scenario: Valid login
  Given user is on login page
  When user enters <username> and <password>
  And click on login button
  Then user navigated to home page
  Examples:
  |username|password|
  |user1|manasa|
  |user2|mounika|
  
