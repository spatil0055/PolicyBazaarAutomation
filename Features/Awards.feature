Feature: Retrieve Awards Won by Policybazaar in 2024

  Scenario: Get the number of awards won in 2024
    Given user navigate to the Policybazaar homepage
    When user scroll down to the bottom of the page
    And user click on the "Awards" link
    Then user should be redirected to the Awards page
    And user retrieve all award entries listed for the year 2024
    And user store the award titles in a list
    And user display the list of awards and the total count
