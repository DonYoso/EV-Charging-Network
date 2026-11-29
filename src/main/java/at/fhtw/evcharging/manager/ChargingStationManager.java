package at.fhtw.evcharging.manager;

import at.fhtw.evcharging.model.Charger;
import at.fhtw.evcharging.model.ChargerStatus;
import at.fhtw.evcharging.model.ChargerType;
import at.fhtw.evcharging.model.ChargingStation;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

/**
 * Manages all charging stations of the network.
 */
public class ChargingStationManager {

    private final List<ChargingStation> stations = new ArrayList<>();

    /**
     * Creates a new charging station with an automatically assigned ID (ST-01, ST-02, ...).
     *
     * @throws IllegalArgumentException if the name is empty or a station with this name already exists
     */
    public ChargingStation createStation(String name, String address) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Station name must not be empty");
        }
        String trimmedName = name.trim();
        if (findStationByName(trimmedName).isPresent()) {
            throw new IllegalArgumentException("Charging station '" + trimmedName + "' already exists");
        }
        String stationId = String.format("ST-%02d", stations.size() + 1);
        ChargingStation station = new ChargingStation(stationId, trimmedName, address);
        stations.add(station);
        return station;
    }

    public List<ChargingStation> getAllStations() {
        return Collections.unmodifiableList(stations);
    }

    public Optional<ChargingStation> findStationByName(String name) {
        if (name == null) {
            return Optional.empty();
        }
        return stations.stream()
                .filter(station -> station.getName().equalsIgnoreCase(name.trim()))
                .findFirst();
    }

    /**
     * Adds a new charger to the given station. The charger ID is derived from the station ID
     * (e.g. ST-01-C1, ST-01-C2, ...). A new charger is AVAILABLE.
     *
     * @throws IllegalArgumentException if the station does not exist
     */
    public Charger addCharger(String stationName, ChargerType type) {
        ChargingStation station = getExistingStation(stationName);
        String chargerId = station.getStationId() + "-C" + (station.getChargers().size() + 1);
        Charger charger = new Charger(chargerId, type);
        station.addCharger(charger);
        return charger;
    }

    /**
     * @throws IllegalArgumentException if the station does not exist
     */
    public List<Charger> getChargers(String stationName) {
        return getExistingStation(stationName).getChargers();
    }

    /**
     * @return only the chargers of the given station that are currently AVAILABLE
     * @throws IllegalArgumentException if the station does not exist
     */
    public List<Charger> getAvailableChargers(String stationName) {
        return getChargers(stationName).stream()
                .filter(Charger::isAvailable)
                .toList();
    }

    /**
     * @throws IllegalArgumentException if no charger with this ID exists
     */
    public void updateChargerStatus(String chargerId, ChargerStatus status) {
        findChargerById(chargerId).setStatus(status);
    }

    /**
     * @throws IllegalArgumentException if no charger with this ID exists
     */
    public ChargerStatus getChargerStatus(String chargerId) {
        return findChargerById(chargerId).getStatus();
    }

    /**
     * @throws IllegalArgumentException if no charger with this ID exists
     */
    public Charger findChargerById(String chargerId) {
        return stations.stream()
                .flatMap(station -> station.getChargers().stream())
                .filter(charger -> charger.getChargerId().equals(chargerId))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Charger '" + chargerId + "' does not exist"));
    }

    private ChargingStation getExistingStation(String stationName) {
        return findStationByName(stationName)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Charging station '" + stationName + "' does not exist"));
    }
}
