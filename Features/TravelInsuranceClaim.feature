Feature: Retrieve Travel Insurance Claim Process and Required Documents

  Scenario: Get cashless claim process and documents for Travel Insurance
    Given user navigates to the Policybazaar homepage
    When user hovers over the Claims menu
    And user clicks on Know More About Filing Claim
    And user selects Travel Insurance from the product list
    Then user should see the cashless claim process steps
    And user should see the list of documents required for a travel insurance claim
    And user displays both the process and the document list

#in progress Saksham