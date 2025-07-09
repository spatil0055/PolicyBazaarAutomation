Feature: Contact Us Page Validation and State List Retrieval

  Scenario: Verify navigation to Contact Us page and retrieve state list
    Given user navigates to the Policybazaar homepage
    When user scrolls down to the bottom of the page
    And user clicks on the Contact Us link using Actions
    Then user should be redirected to the Contact Us page
    And the page title should contain Contact Details
    And user should see the list of states where Policybazaar has offices
    And user stores the state names in a list
    And user displays the list and the total count of states

#Completed Mayank