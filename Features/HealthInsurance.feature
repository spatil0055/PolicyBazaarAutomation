Feature: Get the Health Insurance List
	
	Scenario: Retrieve Health Insurance menu items
    Given user navigate to the PolicyBazaar homepage
    When user hover over the Health Insurance menu
    Then user should retrieve all menu items under Health Insurance
    And user display the list of menu items
