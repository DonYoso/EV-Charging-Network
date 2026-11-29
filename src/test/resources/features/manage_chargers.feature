@owner @manage-chargers
Feature: Manage chargers
  As an owner
  I want to add chargers to my charging stations and view their charging types
  So that customers can charge their electric vehicles at my stations

  Scenario Outline: Add a charger to a charging station
    Given a charging station named "<station>" exists at "<address>"
    When the owner adds a charger of type <type> to the charging station "<station>"
    Then the charging station "<station>" provides 1 charger
    And the new charger is of type <type>
    And the new charger has the ID "ST-01-C1"

    Examples:
      | station        | address                     | type |
      | Technikum Wien | Höchstädtplatz 6, 1200 Wien | AC   |
      | Praterstern    | Praterstern 1, 1020 Wien    | DC   |

  Scenario Outline: Equip a charging station with 2 to 5 chargers
    Given a charging station named "<station>" exists at "<address>"
    When the owner adds <ac> AC and <dc> DC chargers to the charging station "<station>"
    Then the charging station "<station>" provides <total> chargers

    Examples:
      | station           | address                                 | ac | dc | total |
      | Wien Hauptbahnhof | Am Hauptbahnhof 1, 1100 Wien            | 2  | 2  | 4     |
      | Technikum Wien    | Höchstädtplatz 6, 1200 Wien             | 2  | 1  | 3     |
      | Praterstern       | Praterstern 1, 1020 Wien                | 1  | 1  | 2     |
      | Westbahnhof       | Europaplatz 2, 1150 Wien                | 3  | 2  | 5     |
      | Donauzentrum      | Wagramer Straße 94, 1220 Wien           | 2  | 2  | 4     |
      | Schönbrunn        | Schönbrunner Schloßstraße 47, 1130 Wien | 2  | 0  | 2     |
      | Graz Hauptbahnhof | Europaplatz 4, 8020 Graz                | 2  | 1  | 3     |
      | Linz Zentrum      | Hauptplatz 1, 4020 Linz                 | 1  | 1  | 2     |
      | Salzburg Mirabell | Mirabellplatz 4, 5020 Salzburg          | 1  | 2  | 3     |
      | Innsbruck Messe   | Ing.-Etzel-Straße 33, 6020 Innsbruck    | 3  | 2  | 5     |

  Scenario: View chargers and charging types of a charging station
    Given a charging station named "Wien Hauptbahnhof" exists at "Am Hauptbahnhof 1, 1100 Wien"
    And the charging station "Wien Hauptbahnhof" has 2 AC and 2 DC chargers
    When the owner views the chargers of the charging station "Wien Hauptbahnhof"
    Then the following chargers are listed:
      | chargerId | type | status    |
      | ST-01-C1  | AC   | AVAILABLE |
      | ST-01-C2  | AC   | AVAILABLE |
      | ST-01-C3  | DC   | AVAILABLE |
      | ST-01-C4  | DC   | AVAILABLE |

  @negative
  Scenario: Reject a charger for an unknown charging station
    Given a charging station named "Praterstern" exists at "Praterstern 1, 1020 Wien"
    When the owner tries to add a charger of type AC to the charging station "Karlsplatz"
    Then the charger is rejected with the message "Charging station 'Karlsplatz' does not exist"
    And the charging station "Praterstern" provides 0 chargers
