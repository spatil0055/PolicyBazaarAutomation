Feature: Contact Us Page Validation and State List Retrieval

  Scenario: Verify navigation to Contact Us page and retrieve state list
<<<<<<< HEAD:Features/TC_04_ContactUsPage.feature
    Given user navigate to the Policybazaar homepage
=======
#   Given user navigates to the Policybazaar homepage
>>>>>>> 652291fa80d3bb3daa78c56e33a4fffb016e8bbe:Features/ContactUsPage.feature
    When user scrolls down to the bottom of the page
    And user clicks on the Contact Us link using Actions
    Then user should be redirected to the Contact Us page
    And the page title should contain "Contact Details"
    And user stores the state names in a list
    And user displays the list and the total count of states

#Completed Mayank