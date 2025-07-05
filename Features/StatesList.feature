Feature: Retrieve State List from Contact Us Page

  Scenario: Get all states where Policybazaar has offices
    Given user navigate to the Policybazaar homepage
    When user scroll down to the bottom of the page
    And user click on the "Contact Us" link
    Then user should see the list of states where Policybazaar has offices
    And user store the state names in a list
    And user display the list and the total count of states
