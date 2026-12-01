package at.technikum.evcharging;

import static at.technikum.evcharging.ChargerType.AC;
import static at.technikum.evcharging.ChargerType.DC;

public final class Main {
    private Main() {
    }

    public static void main(String[] args) {
        ChargingStationManager network = new ChargingStationManager();
        CustomerManager customers = new CustomerManager();

        ChargingStation west = network.createStation("Westbahnhof", "Europaplatz 1");
        network.addCharger(west.id(), AC, ChargerStatus.OCCUPIED);
        network.addCharger(west.id(), DC);
        ChargingStation prater = network.createStation("Praterstern", "Praterstern 1");
        network.addCharger(prater.id(), AC);
        network.addCharger(prater.id(), AC, ChargerStatus.OUT_OF_ORDER);
        network.addCharger(prater.id(), DC);

        installStation(network, "Hauptbahnhof", "Am Hauptbahnhof 1", AC, DC, DC, AC);
        installStation(network, "Karlsplatz", "Karlsplatz 1", AC, DC);
        installStation(network, "Floridsdorf", "Franz-Jonas-Platz 1", AC, AC, DC, DC, AC);
        installStation(network, "Meidling", "Eichenstrasse 1", DC, AC, AC);
        installStation(network, "Hietzing", "Kennedybruecke 1", AC, AC);
        installStation(network, "Handelskai", "Handelskai 1", AC, DC, DC, AC);
        installStation(network, "Spittelau", "Spittelauer Laende 1", DC, AC, DC);
        installStation(network, "Donaustadt", "Dr.-Adolf-Schaerf-Platz 1", AC, AC, DC, DC, AC);

        customers.registerCustomer("Anna", "Berger", "anna@example.org");
        customers.registerCustomer("Omar", "Saleh", "omar@example.org");
        customers.registerCustomer("Lea", "Novak", "lea@example.org");
        customers.registerCustomer("David", "Kern", "david@example.org");
        customers.registerCustomer("Mira", "Lang", "mira@example.org");

        System.out.println("EV Charging Network | Group 2");
        System.out.println("\nOwner | Stations and installed chargers");
        for (ChargingStation station : network.getAllStations()) {
            System.out.printf("%s | %d chargers%n", station, station.getChargers().size());
            for (Charger charger : network.getChargers(station.id())) {
                System.out.printf("  %s  %-2s  %s%n", charger.id(), charger.type(), charger.status());
            }
        }

        System.out.println("\nRegistration | Customer accounts");
        for (Customer customer : customers.getAllCustomers()) {
            System.out.printf("%s  %s %s  %s  %s  EUR %s%n", customer.id(),
                    customer.firstName(), customer.lastName(), customer.email(),
                    customer.account().id(), customer.account().balance().toPlainString());
        }

        System.out.printf("%nCustomer | Available chargers at %s%n", west.name());
        for (Charger charger : network.getChargers(west.id())) {
            if (charger.isAvailable()) {
                System.out.printf("%s  %s  %s%n", charger.id(), charger.type(), charger.status());
            }
        }
    }

    private static void installStation(ChargingStationManager network, String name, String address,
                                       ChargerType... types) {
        ChargingStation station = network.createStation(name, address);
        for (ChargerType type : types) {
            network.addCharger(station.id(), type);
        }
    }
}
