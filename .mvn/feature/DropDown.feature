Feature: DropDown functionality

  Background:
    Given user is on the Dashboard page
    When user clicks on Elements
    And user clicks on Dropdown
    And user navigates to the Select component page

    #@smoke
  Scenario Outline: User selects favourite automation tool
    When user selects "<tool>" from automation tools dropdown
    Then the selected tool should be displayed

    Examples:
      | tool       |
      | Selenium   |
      | Playwright |
      | Cypress    |

   #@smoke
  Scenario Outline: User selects preferred country
    When user selects "<country>" from preferred country dropdown
    Then the selected country should be displayed

    Examples:
      | country |
      | Brazil  |
      | Germany |
      | India   |
      | USA     |

   # @smoke
  Scenario Outline: User selects country and corresponding city
    When user selects "<country>" from preferred country dropdown
    And user selects "<city>" from cities dropdown
    Then the selected country and city should be displayed

    Examples:
      | country | city           |
      | Brazil  | Salvador       |
      | Germany | Berlin         |
      | India   | Bengaluru      |
      | USA     | New York       |

  #@smoke
  Scenario Outline: User selects course
    When user selects "<course>" from course dropdown
    Then the selected course should be displayed

    Examples:
      | course              |
      | AWS                 |
      | Appium              |
      | Selenium WebDriver  |
      | Playwright          |
      | ReactJs             |
      | PostMan             |
      | JMeter              |
      | RestAssured         |

  #@smoke
  Scenario Outline: User selects language
    When user selects "<language>" from language dropdown
    Then the selected language should be displayed

    Examples:
      | language  |
      | English   |
      | Tamil     |
      | Telugu    |
      | Kannada   |
      | Malayalam |

  @smoke
  Scenario Outline: User selects values irrespective of language
    When user selects "<language>" from language dropdown
    When user selects "<value>" from multi-select dropdown
    Then the selected values should be displayed

    Examples:
    |language|value|
    |English |One  |
    |English |Three|
    |English |Two  |