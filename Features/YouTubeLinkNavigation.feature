Feature: Validate YouTube Link Navigation from Policybazaar Homepage

  Scenario: Click on YouTube icon and verify new tab opens
    Given I navigate to the Policybazaar homepage
    When I scroll down to the bottom of the page
    And I click on the YouTube icon under "Follow Us"
    Then a new browser tab should open
    And the new tab should contain the Policybazaar YouTube channel

#Completed Shantanu