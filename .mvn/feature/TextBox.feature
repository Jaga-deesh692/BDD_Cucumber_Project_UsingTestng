Feature: TextBox Functionality


  Background:
    Given user present on Dashboard Page
    When user clicks on Element
    And user clicks on textbox
 #@smoke
  Scenario: Enter name in textbox
    And user enters name in name field
    Then user should see the entered name in the input field
 #@smoke
  Scenario: Append text to the existing value
    And user append country to the city field
    Then user should see the city append with country
 #@smoke
  Scenario: verify the textbox is disabled
    Then user should see the textbox is disabled

# @smoke
  Scenario: Clear the text in the input field
    When user clears the text field
    Then user should see empty text field
 #@smoke
  Scenario: Retrieve the text present in the input field
    When user gets the text from input field
    Then user should see the text "My learning is superb so far."
 #@smoke
  Scenario: Type email in input field and press tab
    When user enter email in input field and presses tab
    Then user should see the cursor moves into next field
  #@smoke
  Scenario: Enter something in about yourself field
    When user enter some text in about field
    Then user should see the entered text in about field
  #@smoke
  Scenario: Enter text in text field
    When user enter text in text field
    Then user should see the text in text field
  #@smoke
  Scenario: Click Enter and check error message
    When user clicks on enter button in input field
    Then user Should see the error message
  #@smoke
  Scenario: Click and confirm the label position
    When user is clicking on the input field
    Then user should see the changes of label position
  #@smoke
  Scenario: Enter your name in input field and select third option
    When user enter the name in input field and selects the third option
    Then user should see the selected option in the input field
  #@smoke
  Scenario: Enter number in input field and spin it and check the number is changing or not
    When user enter number in input field and spins the number
    Then user should see the changed number in the input field
  #@smoke
  Scenario: Enter random number between 1to100 and check slider position
    When user enter the random number between 1to100 inside input field
    Then user should see the position of the slider changes
  #@smoke
  Scenario: click and confirm keyboard appears
    When user click on input field
    Then user should see the appearance of keyboard
  @smoke
  Scenario: click the options and check the custom toolbar
    When user enters text inside custom toolbar and check the text changed by clicking on toolbar options
    Then user should see the changes of text inside custom toolbar





























  Scenario: Enter name in textbox
    When user enters "Babu Manickam" in name field
    Then user should see the entered name "Babu Manickam"


  Scenario: Append text to existing value
    When user appends " India" to city field
    Then user should see city value contains "Chennai India"


  Scenario: Verify textbox is disabled
    Then user should see the textbox is disabled


  Scenario: Clear the typed text
    When user clears the text field
    Then text field should be empty


  Scenario: Retrieve typed text
    When user gets the text from input field
    Then user should see the retrieved text "My learning is superb so far."


  Scenario: Verify tab functionality moves to next field
    When user enters email and presses tab
    Then cursor should move to next field


  Scenario: Enter text in about yourself field
    When user enters "I am learning Selenium BDD" in about field
    Then user should see the entered about text

