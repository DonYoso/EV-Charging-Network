@EP-O02
Feature: Manage chargers
  As an owner I want to assign AC and DC chargers to the correct station.

  Background:
    Given station "Westbahnhof" at "Europaplatz 1"

  @US-O07 @US-O08 @US-O09
  Scenario: Commission an AC and a DC charger at the same station
    When the owner adds an AC charger to "Westbahnhof"
    And the owner adds a DC charger to "Westbahnhof"
    Then the chargers at "Westbahnhof" have distinct IDs and these types and statuses:
      | type | status    |
      | AC   | AVAILABLE |
      | DC   | AVAILABLE |

  @US-O07
  Scenario: An unknown station cannot receive a charger
    When the owner tries to add an AC charger to an unknown station ID
    Then the assignment is rejected and "Westbahnhof" has no chargers
