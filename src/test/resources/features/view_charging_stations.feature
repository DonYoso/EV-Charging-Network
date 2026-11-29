@customer @view-charging-stations
Feature: View charging stations
  As a customer
  I want to view the charging stations, their chargers and the charger status
  So that I can find an available charger for my electric vehicle

  Background:
    Given the following charging stations with chargers exist:
      | name              | address                                 | ac | dc |
      | Wien Hauptbahnhof | Am Hauptbahnhof 1, 1100 Wien            | 2  | 2  |
      | Technikum Wien    | Höchstädtplatz 6, 1200 Wien             | 2  | 1  |
      | Praterstern       | Praterstern 1, 1020 Wien                | 1  | 1  |
      | Westbahnhof       | Europaplatz 2, 1150 Wien                | 3  | 2  |
      | Donauzentrum      | Wagramer Straße 94, 1220 Wien           | 2  | 2  |
      | Schönbrunn        | Schönbrunner Schloßstraße 47, 1130 Wien | 2  | 0  |
      | Graz Hauptbahnhof | Europaplatz 4, 8020 Graz                | 2  | 1  |
      | Linz Zentrum      | Hauptplatz 1, 4020 Linz                 | 1  | 1  |
      | Salzburg Mirabell | Mirabellplatz 4, 5020 Salzburg          | 1  | 2  |
      | Innsbruck Messe   | Ing.-Etzel-Straße 33, 6020 Innsbruck    | 3  | 2  |

  Scenario: View all charging stations
    When the customer views all charging stations
    Then the following charging stations are listed:
      | name              | address                                 | chargers |
      | Wien Hauptbahnhof | Am Hauptbahnhof 1, 1100 Wien            | 4        |
      | Technikum Wien    | Höchstädtplatz 6, 1200 Wien             | 3        |
      | Praterstern       | Praterstern 1, 1020 Wien                | 2        |
      | Westbahnhof       | Europaplatz 2, 1150 Wien                | 5        |
      | Donauzentrum      | Wagramer Straße 94, 1220 Wien           | 4        |
      | Schönbrunn        | Schönbrunner Schloßstraße 47, 1130 Wien | 2        |
      | Graz Hauptbahnhof | Europaplatz 4, 8020 Graz                | 3        |
      | Linz Zentrum      | Hauptplatz 1, 4020 Linz                 | 2        |
      | Salzburg Mirabell | Mirabellplatz 4, 5020 Salzburg          | 3        |
      | Innsbruck Messe   | Ing.-Etzel-Straße 33, 6020 Innsbruck    | 5        |

  Scenario Outline: View the charging types of a charging station
    When the customer views the chargers of the charging station "<station>"
    Then the listed chargers comprise <ac> AC and <dc> DC chargers

    Examples:
      | station           | ac | dc |
      | Wien Hauptbahnhof | 2  | 2  |
      | Technikum Wien    | 2  | 1  |
      | Praterstern       | 1  | 1  |
      | Westbahnhof       | 3  | 2  |
      | Donauzentrum      | 2  | 2  |
      | Schönbrunn        | 2  | 0  |
      | Graz Hauptbahnhof | 2  | 1  |
      | Linz Zentrum      | 1  | 1  |
      | Salzburg Mirabell | 1  | 2  |
      | Innsbruck Messe   | 3  | 2  |

  Scenario: View the chargers of a charging station
    When the customer views the chargers of the charging station "Technikum Wien"
    Then the following chargers are listed:
      | chargerId | type | status    |
      | ST-02-C1  | AC   | AVAILABLE |
      | ST-02-C2  | AC   | AVAILABLE |
      | ST-02-C3  | DC   | AVAILABLE |

  Scenario: Recognize the available chargers of a charging station
    Given the charger "ST-01-C1" has the status OCCUPIED
    And the charger "ST-01-C4" has the status OUT_OF_ORDER
    When the customer views the available chargers of the charging station "Wien Hauptbahnhof"
    Then the following chargers are listed:
      | chargerId | type | status    |
      | ST-01-C2  | AC   | AVAILABLE |
      | ST-01-C3  | DC   | AVAILABLE |

  Scenario: View the status of a charger
    Given the charger "ST-04-C2" has the status OCCUPIED
    When the customer views the status of the charger "ST-04-C2"
    Then the displayed status is OCCUPIED

  @negative
  Scenario: Reject viewing the chargers of an unknown charging station
    When the customer tries to view the chargers of the charging station "Karlsplatz"
    Then the request is rejected with the message "Charging station 'Karlsplatz' does not exist"
