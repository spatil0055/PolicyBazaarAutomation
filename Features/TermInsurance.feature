Feature: Retrieve Term Insurance Menu Items

  Scenario: Get all Term Insurance menu items from Policybazaar
    Given user navigate to the Policybazaar homepage
    When user hover over the Insurance Products
    Then user should retrieve all menu items listed under Term Insurance
    And user store the menu items in a list
    And user display the list of Term Insurance menu items

#Completed Satvik