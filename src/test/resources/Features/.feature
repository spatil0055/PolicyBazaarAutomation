Feature: Explore and Use Calculators on Policybazaar

  Scenario: Retrieve and use Savings Calculator
    Given I navigate to the Policybazaar homepage
    When I scroll down to the bottom of the page
    And I click on the "View All Calculators" link
    Then I should be redirected to the Financial Tools and Calculators page
    And I retrieve the list of available calculators
    And I display the list and the total number of calculators
    When I click on the "Savings Calculator"
    And I enter dummy details like principal amount, interest rate, and duration
    And I click on the "Calculate" button
    Then I should see the calculated savings result
    And I display the result
