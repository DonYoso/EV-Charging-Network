@owner @manage-charging-stations
Feature: Manage charging stations
  As an owner
  I want to create and view charging stations
  So that I can set up my charging network

  Scenario Outline: Create a charging station
    Given no charging station named "<name>" exists
    When the owner creates a charging station named "<name>" at "<address>"
    Then the charging station "<name>" exists in the network
    And the charging station "<name>" is located at "<address>"

    Examples:
      | name              | address                                 |
      | Wien Hauptbahnhof | Am Hauptbahnhof 1, 1100 Wien            |
      | Technikum Wien    | Höchstädtplatz 6, 1200 Wien             |
      | Praterstern       | Praterstern 1, 1020 Wien                |
      | Westbahnhof       | Europaplatz 2, 1150 Wien                |
      | Donauzentrum      | Wagramer Straße 94, 1220 Wien           |
      | Schönbrunn        | Schönbrunner Schloßstraße 47, 1130 Wien |
      | Graz Hauptbahnhof | Europaplatz 4, 8020 Graz                |
      | Linz Zentrum      | Hauptplatz 1, 4020 Linz                 |
      | Salzburg Mirabell | Mirabellplatz 4, 5020 Salzburg          |
      | Innsbruck Messe   | Ing.-Etzel-Straße 33, 6020 Innsbruck    |

  Scenario: View all charging stations
    Given the following charging stations exist:
      | name              | address                                 |
      | Wien Hauptbahnhof | Am Hauptbahnhof 1, 1100 Wien            |
      | Technikum Wien    | Höchstädtplatz 6, 1200 Wien             |
      | Praterstern       | Praterstern 1, 1020 Wien                |
      | Westbahnhof       | Europaplatz 2, 1150 Wien                |
      | Donauzentrum      | Wagramer Straße 94, 1220 Wien           |
      | Schönbrunn        | Schönbrunner Schloßstraße 47, 1130 Wien |
      | Graz Hauptbahnhof | Europaplatz 4, 8020 Graz                |
      | Linz Zentrum      | Hauptplatz 1, 4020 Linz                 |
      | Salzburg Mirabell | Mirabellplatz 4, 5020 Salzburg          |
      | Innsbruck Messe   | Ing.-Etzel-Straße 33, 6020 Innsbruck    |
    When the owner views all charging stations
    Then the following charging stations are listed:
      | stationId | name              | address                                 |
      | ST-01     | Wien Hauptbahnhof | Am Hauptbahnhof 1, 1100 Wien            |
      | ST-02     | Technikum Wien    | Höchstädtplatz 6, 1200 Wien             |
      | ST-03     | Praterstern       | Praterstern 1, 1020 Wien                |
      | ST-04     | Westbahnhof       | Europaplatz 2, 1150 Wien                |
      | ST-05     | Donauzentrum      | Wagramer Straße 94, 1220 Wien           |
      | ST-06     | Schönbrunn        | Schönbrunner Schloßstraße 47, 1130 Wien |
      | ST-07     | Graz Hauptbahnhof | Europaplatz 4, 8020 Graz                |
      | ST-08     | Linz Zentrum      | Hauptplatz 1, 4020 Linz                 |
      | ST-09     | Salzburg Mirabell | Mirabellplatz 4, 5020 Salzburg          |
      | ST-10     | Innsbruck Messe   | Ing.-Etzel-Straße 33, 6020 Innsbruck    |

  @negative
  Scenario Outline: Reject a charging station without a name
    Given the network has no charging stations
    When the owner tries to create a charging station named <name> at "Am Hauptbahnhof 1, 1100 Wien"
    Then the charging station is rejected with the message "Station name must not be empty"
    And the network contains 0 charging stations

    Examples:
      | name  | case       |
      | ""    | empty name |
      | "   " | blank name |

  @negative
  Scenario: Reject a duplicate charging station name
    Given a charging station named "Technikum Wien" exists at "Höchstädtplatz 6, 1200 Wien"
    When the owner tries to create a charging station named "Technikum Wien" at "Höchstädtplatz 10, 1200 Wien"
    Then the charging station is rejected with the message "Charging station 'Technikum Wien' already exists"
    And the network contains 1 charging station
