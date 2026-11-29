package at.fhtw.evcharging;

import at.fhtw.evcharging.manager.ChargingStationManager;
import at.fhtw.evcharging.manager.CustomerManager;
import at.fhtw.evcharging.model.Charger;
import at.fhtw.evcharging.model.ChargerStatus;
import at.fhtw.evcharging.model.ChargerType;
import at.fhtw.evcharging.model.ChargingStation;
import at.fhtw.evcharging.model.Customer;

/**
 * Showcase of the MVP Part 1 business logic (stations, chargers, customers),
 * running independently of the Cucumber step definitions.
 */
public class Main {

    /** name, address, number of AC chargers, number of DC chargers (same data as in the feature files). */
    private static final Object[][] STATIONS = {
            {"Wien Hauptbahnhof", "Am Hauptbahnhof 1, 1100 Wien", 2, 2},
            {"Technikum Wien", "Höchstädtplatz 6, 1200 Wien", 2, 1},
            {"Praterstern", "Praterstern 1, 1020 Wien", 1, 1},
            {"Westbahnhof", "Europaplatz 2, 1150 Wien", 3, 2},
            {"Donauzentrum", "Wagramer Straße 94, 1220 Wien", 2, 2},
            {"Schönbrunn", "Schönbrunner Schloßstraße 47, 1130 Wien", 2, 0},
            {"Graz Hauptbahnhof", "Europaplatz 4, 8020 Graz", 2, 1},
            {"Linz Zentrum", "Hauptplatz 1, 4020 Linz", 1, 1},
            {"Salzburg Mirabell", "Mirabellplatz 4, 5020 Salzburg", 1, 2},
            {"Innsbruck Messe", "Ing.-Etzel-Straße 33, 6020 Innsbruck", 3, 2},
    };

    /** firstName, lastName, email. */
    private static final String[][] CUSTOMERS = {
            {"Anna", "Huber", "anna.huber@mail.at"},
            {"Lukas", "Gruber", "lukas.gruber@mail.at"},
            {"Sophie", "Wagner", "sophie.wagner@mail.at"},
            {"Maximilian", "Bauer", "max.bauer@mail.at"},
            {"Laura", "Steiner", "laura.steiner@mail.at"},
    };

    public static void main(String[] args) {
        ChargingStationManager stationManager = new ChargingStationManager();
        CustomerManager customerManager = new CustomerManager();

        // Owner: Manage charging stations + Manage chargers
        for (Object[] s : STATIONS) {
            String name = (String) s[0];
            stationManager.createStation(name, (String) s[1]);
            for (int i = 0; i < (int) s[2]; i++) {
                stationManager.addCharger(name, ChargerType.AC);
            }
            for (int i = 0; i < (int) s[3]; i++) {
                stationManager.addCharger(name, ChargerType.DC);
            }
        }

        // Owner: Monitor charging network
        stationManager.updateChargerStatus("ST-01-C1", ChargerStatus.OCCUPIED);
        stationManager.updateChargerStatus("ST-01-C4", ChargerStatus.OUT_OF_ORDER);
        stationManager.updateChargerStatus("ST-04-C2", ChargerStatus.OCCUPIED);

        // Customer: Register account
        for (String[] c : CUSTOMERS) {
            customerManager.registerCustomer(c[0], c[1], c[2]);
        }

        printStations(stationManager);
        printCustomers(customerManager);
        printCustomerView(stationManager);
        demonstrateErrorCases(stationManager, customerManager);
    }

    private static void printStations(ChargingStationManager stationManager) {
        System.out.println("=== Charging stations (" + stationManager.getAllStations().size() + ") ===");
        for (ChargingStation station : stationManager.getAllStations()) {
            System.out.printf("%s %-18s %-40s %d chargers%n", station.getStationId(), station.getName(),
                    station.getAddress(), station.getChargers().size());
            for (Charger charger : stationManager.getChargers(station.getName())) {
                System.out.printf("      %-9s %-3s %s%n", charger.getChargerId(), charger.getType(), charger.getStatus());
            }
        }
        System.out.println();
    }

    private static void printCustomers(CustomerManager customerManager) {
        System.out.println("=== Customers (" + customerManager.getAllCustomers().size() + ") ===");
        for (Customer customer : customerManager.getAllCustomers()) {
            System.out.printf("%s %-20s %-24s account %s  balance EUR %.2f%n", customer.getCustomerId(),
                    customer.getFullName(), customer.getEmail(), customer.getAccount().getAccountId(),
                    customer.getAccount().getBalance());
        }
        System.out.println();
    }

    private static void printCustomerView(ChargingStationManager stationManager) {
        String stationName = "Wien Hauptbahnhof";
        System.out.println("=== Customer view: available chargers at " + stationName + " ===");
        for (Charger charger : stationManager.getAvailableChargers(stationName)) {
            System.out.println("  " + charger);
        }
        System.out.println("Status of charger ST-04-C2: " + stationManager.getChargerStatus("ST-04-C2"));
        System.out.println();
    }

    private static void demonstrateErrorCases(ChargingStationManager stationManager, CustomerManager customerManager) {
        System.out.println("=== Error cases ===");
        try {
            stationManager.createStation("  ", "Am Hauptbahnhof 1, 1100 Wien");
        } catch (IllegalArgumentException e) {
            System.out.println("Create station with empty name rejected: " + e.getMessage());
        }
        try {
            stationManager.createStation("Technikum Wien", "Höchstädtplatz 10, 1200 Wien");
        } catch (IllegalArgumentException e) {
            System.out.println("Create duplicate station rejected:       " + e.getMessage());
        }
        try {
            stationManager.addCharger("Karlsplatz", ChargerType.AC);
        } catch (IllegalArgumentException e) {
            System.out.println("Add charger to unknown station rejected: " + e.getMessage());
        }
        try {
            stationManager.updateChargerStatus("ST-99-C9", ChargerStatus.OCCUPIED);
        } catch (IllegalArgumentException e) {
            System.out.println("Status change of unknown charger rejected: " + e.getMessage());
        }
        try {
            customerManager.registerCustomer("Anna", "Hofer", "anna.huber@mail.at");
        } catch (IllegalArgumentException e) {
            System.out.println("Register duplicate email rejected:       " + e.getMessage());
        }
        try {
            customerManager.registerCustomer("Lukas", "Gruber", "lukas.gruber@mail");
        } catch (IllegalArgumentException e) {
            System.out.println("Register invalid email rejected:         " + e.getMessage());
        }
    }
}
