# EV-Charging-Network

Requirements Engineering Project - Group 2

## Entwicklungsumgebung

- IntelliJ IDEA mit Java-Unterstuetzung
- OpenJDK 25 (fuer alle Teammitglieder dieselbe Hauptversion)
- Git
- Maven wird ueber den eingecheckten Maven Wrapper bereitgestellt.

Die Projektbasis wurde aus `io.cucumber:cucumber-archetype:8.1.0` erzeugt.
Sie enthaelt Cucumber, JUnit Platform und AssertJ fuer Fluent Assertions.

## Projekt in IntelliJ oeffnen

1. Repository klonen: `https://github.com/DonYoso/EV-Charging-Network.git`.
2. Den Repository-Ordner in IntelliJ oeffnen und `pom.xml` als Maven-Projekt laden.
3. Unter **File > Project Structure > Project SDK** ein OpenJDK 25 auswaehlen
   oder mit **Add SDK > Download JDK** installieren.
4. Maven-Projekt synchronisieren. Bei Bedarf auch den Maven Importer und Runner
   unter **Settings > Build Tools > Maven** auf das Project JDK einstellen.
5. Optional die IntelliJ-Plugins **Gherkin** und **Cucumber for Java** installieren.
6. Fuer die Entwicklung auf den Branch `development` wechseln.

## Ausfuehren und testen

Windows PowerShell (JAVA_HOME muss auf das JDK zeigen):

```powershell
.\mvnw.cmd test
.\mvnw.cmd package
java -cp target/classes at.technikum.evcharging.Main
```

macOS/Linux:

```sh
./mvnw test
./mvnw package
java -cp target/classes at.technikum.evcharging.Main
```

Alternativ `Main.main()` oder `RunCucumberTest` direkt in IntelliJ starten.
Der erste Maven-Aufruf benoetigt Internet fuer Maven und die Abhaengigkeiten.
RunCucumberTest fuehrt die 13 fachlichen Akzeptanzszenarien aus.

## Struktur

- `src/main/java/at/technikum/evcharging`: Main-Klasse, Business-Objekte und Manager
- `src/test/java/at/technikum/evcharging`: Cucumber-Runner und Step Definitions
- `src/test/resources/at/technikum/evcharging`: Gherkin-Feature-Dateien

## Zusammenarbeit

- `main`: kompilierbarer und lauffaehiger Abgabestand.
- `development`: gemeinsame Entwicklung; optional zusaetzliche Feature-Branches.
- Vor einem Merge nach `main` muessen die Tests erfolgreich durchlaufen und die
  Anwendung ausfuehrbar sein.
- Business-Objekte werden nur im Hauptspeicher gehalten. Kein permanenter
  Speicher, Login oder Security-Modul erforderlich.
- Der Repository-Owner laedt Teammitglieder unter **Settings > Collaborators** ein.
  Private Repositories koennen erst nach Annahme der Einladung geklont werden.

## Acceptance criteria

Feature files are in `src/test/resources/at/technikum/evcharging`. Epic and user story tags refer to the Group 2 requirements. Each scenario starts with its own in-memory network or customer registry.

| Epic | Story map step task | Feature file | Scenarios |
| --- | --- | --- | ---: |
| EP-O01 | Manage Charging Stations | `manage_charging_stations.feature` | 3 |
| EP-O02 | Manage Chargers | `manage_chargers.feature` | 2 |
| EP-O04 | Monitor Charging Network | `monitor_network.feature` | 2 |
| EP-C01 | Register Account | `register_account.feature` | 3 |
| EP-C02 | View Charging Stations | `find_chargers.feature` | 3 |

The directory scenario lists ten stations with two to five chargers each (33 chargers in total). Registration examples contain five fictional customers. Managers assign IDs and store their objects in memory for the duration of a run. Newly commissioned chargers are available by default. Existing installations can be represented with their recorded status. Registration requires names and a unique email address (case-insensitive) and creates a separate prepaid account with EUR 0.00.
