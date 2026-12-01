package at.technikum.evcharging;

import java.util.ArrayList;
import java.util.List;

public final class ChargingStation {
    private final String id;
    private final String name;
    private final String address;
    private final List<Charger> chargers = new ArrayList<>();

    ChargingStation(String id, String name, String address) {
        this.id = id;
        this.name = RequiredText.clean(name, "Station name");
        this.address = RequiredText.clean(address, "Station address");
    }

    public String id() {
        return id;
    }

    public String name() {
        return name;
    }

    public String address() {
        return address;
    }

    Charger addCharger(ChargerType type, ChargerStatus status) {
        String chargerId = id + "-CP" + (chargers.size() + 1);
        Charger charger = new Charger(chargerId, type, status);
        chargers.add(charger);
        return charger;
    }

    public List<Charger> getChargers() {
        return List.copyOf(chargers);
    }

    @Override
    public String toString() {
        return id + " | " + name + " | " + address;
    }
}
