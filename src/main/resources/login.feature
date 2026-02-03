Feature: SauceDemo Login Scenarios

  Scenario: Valid login
    Given user opens the SauceDemo website
    When user logs in with username "standard_user" and password "secret_sauce"
    Then user should see home page

  Scenario: Invalid username
    Given user opens the SauceDemo website
    When user logs in with username "wrong_user" and password "secret_sauce"
    Then error message should be displayed

  Scenario: Invalid password
    Given user opens the SauceDemo website
    When user logs in with username "standard_user" and password "wrong_pass"
    Then error message should be displayed

  Scenario: Empty username
    Given user opens the SauceDemo website
    When user logs in with username "" and password "secret_sauce"
    Then error message should be displayed

  Scenario: Empty password
    Given user opens the SauceDemo website
    When user logs in with username "standard_user" and password ""
    Then error message should be displayed

  Scenario: Both username and password empty
    Given user opens the SauceDemo website
    When user logs in with username "" and password ""
    Then error message should be displayed

  Scenario: Locked out user
    Given user opens the SauceDemo website
    When user logs in with username "locked_out_user" and password "secret_sauce"
    Then locked out message should be displayed

  Scenario: Logout after successful login
    Given user opens the SauceDemo website
    When user logs in with username "standard_user" and password "secret_sauce"
    And user logs out
    Then user should see login page
