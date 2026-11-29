@owner @monitor-charging-network
Feature: Monitor charging network
  As an owner
  I want to view and update the status of my chargers
  So that I always know which chargers are available, occupied or out of order

  Background:
    Given a charging station named "Westbahnhof" exists at "Europaplatz 2, 1150 Wien"
    And the charging station "Westbahnhof" has 3 AC and 2 DC chargers

  Scenario: Newly added chargers are available
    When the owner views the chargers of the charging station "Westbahnhof"
    Then all listed chargers have the status AVAILABLE

  Scenario Outline: Change the status of a charger
    Given the charger "<chargerId>" has the status <current>
    When the owner changes the status of the charger "<chargerId>" to <new>
    Then the status of the charger "<chargerId>" is <new>

    Examples:
      | chargerId | current      | new          |
      | ST-01-C1  | AVAILABLE    | OCCUPIED     |
      | ST-01-C2  | AVAILABLE    | OUT_OF_ORDER |
      | ST-01-C3  | OCCUPIED     | AVAILABLE    |
      | ST-01-C4  | OUT_OF_ORDER | AVAILABLE    |

  Scenario: View the status of a charger
    Given the charger "ST-01-C5" has the status OUT_OF_ORDER
    When the owner views the status of the charger "ST-01-C5"
    Then the displayed status is OUT_OF_ORDER

  @negative
  Scenario: Reject a status change for an unknown charger
    When the owner tries to change the status of the charger "ST-99-C9" to OCCUPIED
    Then the status change is rejected with the message "Charger 'ST-99-C9' does not exist"
