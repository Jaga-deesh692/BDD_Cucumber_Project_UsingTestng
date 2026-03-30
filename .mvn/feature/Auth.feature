Feature: Authentication Functionality

  @smoke
  Scenario: Successful login with valid credentials
    Given user is on LeafGround Dashboard Page
    When user clicks on HomePage
    And user clicks on Auth
    And user enters basic authentication new window and clicks BasicAuth btn
    And user enters valid username and password
    And user clicks on Submit button
    Then user should see Your authentication is successful