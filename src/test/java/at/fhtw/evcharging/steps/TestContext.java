package at.fhtw.evcharging.steps;

import at.fhtw.evcharging.manager.ChargingStationManager;
import at.fhtw.evcharging.manager.CustomerManager;
import at.fhtw.evcharging.model.Charger;
import at.fhtw.evcharging.model.ChargerStatus;
import at.fhtw.evcharging.model.ChargingStation;

import java.util.ArrayList;
import java.util.List;

/**
 * Shared state of one scenario. PicoContainer creates a fresh instance for every scenario
 * and injects it into all step definition classes via their constructors.
 */
public class TestContext {

    private final ChargingStationManager stationManager = new ChargingStationManager();
    private final CustomerManager customerManager = new CustomerManager();

    public CustomerManager getCustomerManager() {
        return customerManager;
    }

    private RuntimeException lastException;
    private List<ChargingStation> listedStations = new ArrayList<>();
    private List<Charger> listedChargers = new ArrayList<>();
    private Charger lastAddedCharger;
    private ChargerStatus displayedStatus;

    public ChargerStatus getDisplayedStatus() {
        return displayedStatus;
    }

    public void setDisplayedStatus(ChargerStatus displayedStatus) {
        this.displayedStatus = displayedStatus;
    }

    public ChargingStationManager getStationManager() {
        return stationManager;
    }

    public RuntimeException getLastException() {
        return lastException;
    }

    public void setLastException(RuntimeException lastException) {
        this.lastException = lastException;
    }

    public List<ChargingStation> getListedStations() {
        return listedStations;
    }

    public void setListedStations(List<ChargingStation> listedStations) {
        this.listedStations = listedStations;
    }

    public List<Charger> getListedChargers() {
        return listedChargers;
    }

    public void setListedChargers(List<Charger> listedChargers) {
        this.listedChargers = listedChargers;
    }

    public Charger getLastAddedCharger() {
        return lastAddedCharger;
    }

    public void setLastAddedCharger(Charger lastAddedCharger) {
        this.lastAddedCharger = lastAddedCharger;
    }
}
