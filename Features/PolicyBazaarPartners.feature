Feature: Retrieve Partner Count from Policybazaar Homepage

  Scenario: Get the number of listed partners
    Given user navigate to the Policybazaar homepage
    When user scroll to the "Our Partners" section
    Then user should retrieve all partner elements displayed
    And user store the partner elements in a list
    And user display the total number of partners listed

#Completed MAyank