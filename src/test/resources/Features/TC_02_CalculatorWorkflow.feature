Feature: Explore and Use Calculators on Policybazaar

  Scenario: Retrieve and use Savings Calculator
    Given user navigate to the Policybazaar homepage
    When user click on the View All Calculators link
    Then user should be redirected to the Financial Tools and Calculators page
				
    And user retrieve the list of available calculators and the total number of calculators
    And user display the list
    When user click on the Savings Calculator
    And user enters the below details
			| SavingGoal      | 1200000 |
      | SavedAmt        | 12000   |
      | RegularAmt      | 12000   |
      | AmtType         | Monthly |
      | SavingInterest  | 12      |
    And user click on the Calculate button
    Then user should see the calculated savings result
    And user display the result


#Completed Somnath