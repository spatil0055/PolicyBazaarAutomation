# Policybazaar Hackathon Automation Project

## Project Overview

The goal of this hackathon was to automate key user interactions on the **Policybazaar website** using a scalable and modular framework. The project showcases a combination of BDD principles, robust data-driven testing, and end-to-end UI validations across several features of the site.

---

## Technologies and Tools

- **BDD & Gherkin**: Feature files written using Gherkin syntax to describe behaviors in a human-readable format.
- **Cucumber**: Integrated for parsing feature files and linking them with test definitions.
- **Selenium WebDriver**: For browser automation including scrolling, clicking, hovering, and tab management.
- **TestNG**: For test execution, reporting, and assertion control.
- **Apache POI**: Used to implement Excel-based data-driven testing.
- **XML Configuration**: Employed to externalize environment-specific data and parameters.

---

## Test Modules and Scenarios

### 1. Awards Retrieval
- Access the "Awards" section and count/display all awards won in 2024.

### 2. Financial Tools – Savings Calculator
- Navigate to calculators page.
- Retrieve and count all available calculators.
- Enter values into the Savings Calculator and display computed results.

### 3. Car Insurance Form Validation
- Access Car Insurance form.
- Submit with invalid phone/email to verify error message accuracy.

### 4. Contact Us Page Validation
- Navigate using `Actions` to the Contact Us page.
- Verify the page title.
- Retrieve list of all state names and count.

### 5. Health Insurance Menu Extraction
- Hover over the Health Insurance tab.
- Retrieve all sub-menu items and display count.

### 6. Partner Section Count
- Scroll to the "Our Partners" section.
- Count and list all displayed partner elements.

### 7. Sign-In Error Validation
- Attempt login with an invalid mobile number.
- Capture and display error message shown.

### 8. Term Insurance Menu Items
- Hover over "Insurance Products".
- Extract and display all Term Insurance sub-menu items.

### 9. Travel Insurance Claim Workflow
- Navigate to claim filing section.
- Select Travel Insurance and extract:
  - Cashless claim steps
  - Required documentation list

### 10. YouTube Navigation Validation
- Scroll to the footer and click on YouTube icon.
- Verify link opens in a new browser tab and points to Policybazaar's channel.

---

## Implementation Details

### Framework Structure

![Framework](/Framework.png)

- **Modular Page Object Model (POM)** for UI elements.
- **Reusable Utility Classes** for WebDriver setup, actions, waits, and data handling.
- **Custom Assertion Wrappers** integrated into step definitions.
- XPath locators refined using dynamic strategies, including:
  - Ancestor traversal
  - Attribute-based matching
  - Conditional logic via `and`/`or`

### Data Sources
- **Excel Sheets**: Used for input combinations in calculators and dynamic field validations.
- **XML Files**: Capture environment details, URLs, and credentials.

### Test Execution & Reporting
- **TestNG XML Suite** executes targeted regression tests.
- Console-based reporting integrated for visibility.
- Test status logs captured via configured listeners.

---

## Team Distribution

| Member     | Feature Contributions 						  |
|------------|------------------------------------------------------------|
| Somnath    | Car Insurance Validation, Health Insurance, Term Insurance |
| Saksham    | Awards Retrieval, Calculators, Travel Insurance 		  |
| Mayank     | Partner Count, Contact Us 						  |
| Satvik     | Sign-In Error, Term Insurance 					  |
|Shantanu	 | Youtube NAvigation & Documentation 				  |

---


## Outcome

- Reduced manual effort with full functional coverage.
- Scalable and maintainable automation suite designed for real-time regression.
---
