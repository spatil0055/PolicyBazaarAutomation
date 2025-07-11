Feature: Sign In with Invalid Credentials

  Scenario: Attempt to sign in with invalid data
    Given user navigate to the Policybazaar homepage
    When user click on the Sign In
    And user enter invalid phone number "70044106"
    And user click on the Sign In button
    Then user should see an error message and display it

#Completed Satvik