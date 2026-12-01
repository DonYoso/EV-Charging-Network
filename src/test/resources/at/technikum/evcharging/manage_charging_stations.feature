@EP-O01
Feature: Manage charging stations
  As an owner I want to maintain the locations in my charging network.

  @US-O01 @US-O03
  Scenario: Create a station and read back its location
    When the owner creates station "Westbahnhof" at "Europaplatz 1"
    Then the stored station is named "Westbahnhof" at "Europaplatz 1"

  @US-O02
  Scenario: View all stations after a second location opens
    Given station "Westbahnhof" at "Europaplatz 1"
    And station "Praterstern" at "Praterstern 1"
    When the owner opens the station directory
    Then the directory contains exactly these station names:
      | Westbahnhof |
      | Praterstern |

  @US-O01
  Scenario: A station needs an address
    When the owner tries to create station "Westbahnhof" without an address
    Then station creation is rejected and the directory is empty
