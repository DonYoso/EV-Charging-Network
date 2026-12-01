@EP-O04 @US-O17
Feature: Monitor the charging network
  As an owner I want to see the recorded status of each charger.

  Background:
    Given station "Westbahnhof" at "Europaplatz 1"

  Scenario: Inspect a station with chargers in different states
    Given these chargers are installed at "Westbahnhof":
      | type | status       |
      | AC   | OCCUPIED     |
      | DC   | AVAILABLE    |
      | AC   | OUT_OF_ORDER |
    When the owner inspects the chargers at "Westbahnhof"
    Then the charger overview shows exactly:
      | type | status       |
      | AC   | OCCUPIED     |
      | DC   | AVAILABLE    |
      | AC   | OUT_OF_ORDER |

  Scenario: Inspect a station before its first charger is installed
    When the owner inspects the chargers at "Westbahnhof"
    Then the charger overview is empty
