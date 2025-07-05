Feature: Explore and Use Calculators on Policybazaar

  Scenario: Retrieve and use Savings Calculator
    Given user navigate to the Policybazaar homepage
    When user click on the View All Calculators link
    Then user should be redirected to the Financial Tools and Calculators page
    And user retrieve the list of available calculators
    And user display the list and the total number of calculators
    When user click on the Savings Calculator
    And user enter dummy details like principal amount, interest rate, and duration
    And user click on the Calculate button
    Then user should see the calculated savings result
    And user display the result
