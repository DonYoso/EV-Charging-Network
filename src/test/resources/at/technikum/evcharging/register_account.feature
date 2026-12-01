@EP-C01
Feature: Register a customer account
  As a customer I want to register with my contact details and receive my own prepaid account.

  @US-C01 @US-C02
  Scenario: Five customers receive independent accounts
    When the following customers register:
      | first name | last name | email                  |
      | Anna       | Berger    | anna@example.org       |
      | Omar       | Saleh     | omar@example.org       |
      | Lea        | Novak     | lea@example.org        |
      | David      | Kern      | david@example.org      |
      | Mira       | Lang      | mira@example.org       |
    Then all 5 customers can be retrieved by ID with their submitted details
    And each has a different prepaid account with a zero balance

  @US-C02
  Scenario: A second registration with the same email is rejected
    Given customer "Anna" "Berger" registered with "anna@example.org"
    When another customer tries to register with "ANNA@example.org"
    Then registration is rejected and the original customer is the only one registered

  @US-C01
  Scenario: Registration requires a usable email address
    When a customer tries to register with "invalid-address"
    Then registration is rejected and the customer registry is empty
