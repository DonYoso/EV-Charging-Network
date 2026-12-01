package at.technikum.evcharging;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class ChargingStationManager {
    private final Map<String, ChargingStation> stations = new LinkedHashMap<>();

    public ChargingStation createStation(String name, String address) {
        String id = "ST" + (stations.size() + 1);
        ChargingStation station = new ChargingStation(id, name, address);
        stations.put(id, station);
        return station;
    }

    public ChargingStation findStation(String id) {
        ChargingStation station = stations.get(id);
        if (station == null) {
            throw new IllegalArgumentException("Unknown station ID: " + id);
        }
        return station;
    }

    public List<ChargingStation> getAllStations() {
        return List.copyOf(stations.values());
    }

    public Charger addCharger(String stationId, ChargerType type) {
        return addCharger(stationId, type, ChargerStatus.AVAILABLE);
    }

    public Charger addCharger(String stationId, ChargerType type, ChargerStatus recordedStatus) {
        return findStation(stationId).addCharger(type, recordedStatus);
    }

    public List<Charger> getChargers(String stationId) {
        return findStation(stationId).getChargers();
    }
}
