Feature: Validate YouTube Link Navigation from Policybazaar Homepage

  Scenario: Click on YouTube icon and verify new tab opens
    Given user navigate to the Policybazaar homepage
    When user scroll down to the bottom of the page
    And user click on the YouTube icon under "Follow Us"
    Then a new browser tab should open
    And the new tab should contain the Policybazaar YouTube channel

#Completed Shantanu