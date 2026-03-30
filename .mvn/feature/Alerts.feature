Feature: Alert Handling

  Background:
    Given user is on Dashboard Page
    When user clicks on Browser
    And user clicks on Alert a new alerts page is displayed

 @simpleDialog
  Scenario: successfully handle the simple dialog alert
    And user clicks on simple Alert btn
    Then user got  You have successfully clicked an alert text

 @ConfirmDialog
  Scenario: successfully handle the Confirm Dialog Alert
    And user clicks on confirm dialog and handle that alert
    Then user got User Clicked : OK text

 @SimpleDialog
  Scenario: successfully handle the Simple Dialog alert
    And user clicks on simple dialog btn
    Then user get dialog pop up and accept successfully

 @SweetModelDialog
  Scenario: successfully handle the Sweet Modal Dialog alert
    And user clicks on sweet modal dialog btn
    Then user got Modal dialog sweet alert pop successfully

 @PromptDialog
  Scenario: Successfully handle Prompt Dialog alert
    And user clicks on prompt Dialog btn
    And user sends text inside the prompt box
    And user clicks on ok btn
    Then user got text  User entered name as:

 @SweetAlert
  Scenario: Successfully handle Sweet Alert Confirmation
    And user clicks on Sweet alert confirmation btn
    And user handle pop up by clicking yes btn

 @MinAndMax
  Scenario: Successfully handle Minimize and Maximize alert
    And user clicks on Minimize and Maximize btn
    And user handle pop up by clicking on Minimize btn