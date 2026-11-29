@customer @register-account
Feature: Register account
  As a customer
  I want to register an account with a prepaid balance
  So that I can use the charging network

  Scenario Outline: Register as a customer
    Given no customer with the email "<email>" is registered
    When the customer registers with first name "<firstName>", last name "<lastName>" and email "<email>"
    Then a customer account exists for "<email>"
    And the customer "<email>" is named "<firstName> <lastName>"
    And the prepaid account of "<email>" has a balance of 0.00

    Examples:
      | firstName  | lastName | email                 |
      | Anna       | Huber    | anna.huber@mail.at    |
      | Lukas      | Gruber   | lukas.gruber@mail.at  |
      | Sophie     | Wagner   | sophie.wagner@mail.at |
      | Maximilian | Bauer    | max.bauer@mail.at     |
      | Laura      | Steiner  | laura.steiner@mail.at |

  Scenario: Registered customers receive a customer ID and an empty prepaid account
    When the following customers register:
      | firstName  | lastName | email                 |
      | Anna       | Huber    | anna.huber@mail.at    |
      | Lukas      | Gruber   | lukas.gruber@mail.at  |
      | Sophie     | Wagner   | sophie.wagner@mail.at |
      | Maximilian | Bauer    | max.bauer@mail.at     |
      | Laura      | Steiner  | laura.steiner@mail.at |
    Then the following customer accounts exist:
      | customerId | firstName  | lastName | email                 | balance |
      | CU-001     | Anna       | Huber    | anna.huber@mail.at    | 0.00    |
      | CU-002     | Lukas      | Gruber   | lukas.gruber@mail.at  | 0.00    |
      | CU-003     | Sophie     | Wagner   | sophie.wagner@mail.at | 0.00    |
      | CU-004     | Maximilian | Bauer    | max.bauer@mail.at     | 0.00    |
      | CU-005     | Laura      | Steiner  | laura.steiner@mail.at | 0.00    |

  @negative
  Scenario Outline: Reject an already registered email
    Given a customer with first name "Anna", last name "Huber" and email "anna.huber@mail.at" is registered
    When the customer tries to register with first name "Anna", last name "Hofer" and email "<email>"
    Then the registration is rejected with the message "Email '<email>' is already registered"
    And 1 customer is registered

    Examples:
      | email              | case                  |
      | anna.huber@mail.at | identical email       |
      | Anna.Huber@Mail.at | different letter case |

  @negative
  Scenario Outline: Reject an invalid email
    Given no customer with the email "<email>" is registered
    When the customer tries to register with first name "Lukas", last name "Gruber" and email "<email>"
    Then the registration is rejected with the message "Invalid email address '<email>'"
    And 0 customers are registered

    Examples:
      | email                | case                 |
      |                      | empty email          |
      | lukas.gruber         | missing @ and domain |
      | lukas.gruber@        | missing domain       |
      | @mail.at             | missing local part   |
      | lukas gruber@mail.at | contains a space     |
      | lukas.gruber@mail    | missing top level    |
