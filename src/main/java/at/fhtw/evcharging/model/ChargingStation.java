package at.fhtw.evcharging.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * A charging station of the EV charging network, located at a specific address
 * and offering one or more chargers.
 */
public class ChargingStation {

    private final String stationId;
    private final String name;
    private final String address;
    private final List<Charger> chargers = new ArrayList<>();

    public ChargingStation(String stationId, String name, String address) {
        this.stationId = stationId;
        this.name = name;
        this.address = address;
    }

    public String getStationId() {
        return stationId;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public void addCharger(Charger charger) {
        chargers.add(charger);
    }

    public List<Charger> getChargers() {
        return Collections.unmodifiableList(chargers);
    }

    @Override
    public String toString() {
        return stationId + " " + name + " (" + address + ")";
    }
}
