@EP-C02
Feature: Find chargers
  As a customer I want to find stations and see the charging options at a selected location.

  @US-C10 @US-C11
  Scenario: Browse the ten network locations and their installed chargers
    Given the network has the following stations and charger types:
      | station       | address                 | chargers       |
      | Westbahnhof   | Europaplatz 1           | AC, DC         |
      | Praterstern   | Praterstern 1           | AC, AC, DC     |
      | Hauptbahnhof  | Am Hauptbahnhof 1       | AC, DC, DC, AC |
      | Karlsplatz    | Karlsplatz 1            | AC, DC         |
      | Floridsdorf   | Franz-Jonas-Platz 1     | AC, AC, DC, DC, AC |
      | Meidling      | Eichenstrasse 1         | DC, AC, AC     |
      | Hietzing      | Kennedybruecke 1        | AC, AC         |
      | Handelskai    | Handelskai 1            | AC, DC, DC, AC |
      | Spittelau     | Spittelauer Laende 1    | DC, AC, DC     |
      | Donaustadt    | Dr.-Adolf-Schaerf-Platz 1 | AC, AC, DC, DC, AC |
    When the customer opens the station directory
    Then the directory shows exactly these stations with their charger counts:
      | station      | count |
      | Westbahnhof  | 2     |
      | Praterstern  | 3     |
      | Hauptbahnhof | 4     |
      | Karlsplatz   | 2     |
      | Floridsdorf  | 5     |
      | Meidling     | 3     |
      | Hietzing     | 2     |
      | Handelskai   | 4     |
      | Spittelau    | 3     |
      | Donaustadt   | 5     |

  @US-C11 @US-C12 @US-C13
  Scenario: Selecting a station shows only its own chargers, types and statuses
    Given station "Westbahnhof" at "Europaplatz 1"
    And station "Praterstern" at "Praterstern 1"
    And these chargers are installed at "Westbahnhof":
      | type | status       |
      | AC   | OCCUPIED     |
      | DC   | OUT_OF_ORDER |
    And the owner adds a DC charger to "Praterstern"
    When the customer inspects the chargers at "Westbahnhof"
    Then the charger overview shows exactly:
      | type | status       |
      | AC   | OCCUPIED     |
      | DC   | OUT_OF_ORDER |

  @US-C14
  Scenario: Identify which chargers can be used now
    Given station "Praterstern" at "Praterstern 1"
    And these chargers are installed at "Praterstern":
      | type | status       |
      | AC   | OCCUPIED     |
      | DC   | AVAILABLE    |
      | DC   | OUT_OF_ORDER |
    When the customer inspects the chargers at "Praterstern"
    Then only the second charger is available
