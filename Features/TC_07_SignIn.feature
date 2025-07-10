Feature: Sign In with Invalid Credentials

  Scenario: Attempt to sign in with invalid data
    Given user navigate to the Policybazaar homepage
    When user click on the Sign In button
    And user enter invalid phone number "998708709"
    And user click on the Sign In button
    Then user should see an error message
    And user display the error message

#Completed Satvik