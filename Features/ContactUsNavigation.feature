Feature: Validate Contact Us Page Navigation

  Scenario: Verify navigation to Contact Us page
    Given user navigate to the Policybazaar homepage
    When user scroll down to the bottom of the page
    And user click on the "Contact Us" link
    Then user should be redirected to the Contact Us page
    And the page title should contain "Contact Details"
