package at.fhtw.evcharging.steps;

import at.fhtw.evcharging.manager.ChargingStationManager;
import at.fhtw.evcharging.model.ChargingStation;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Step definitions for the epic "Manage charging stations" and the station overview.
 */
public class StationSteps {

    private final TestContext context;
    private final ChargingStationManager stationManager;

    public StationSteps(TestContext context) {
        this.context = context;
        this.stationManager = context.getStationManager();
    }

    // ---------- Given ----------

    @Given("no charging station named {string} exists")
    public void noChargingStationNamedExists(String name) {
        assertTrue(stationManager.findStationByName(name).isEmpty());
    }

    @Given("the network has no charging stations")
    public void theNetworkHasNoChargingStations() {
        assertTrue(stationManager.getAllStations().isEmpty());
    }

    @Given("a charging station named {string} exists at {string}")
    public void aChargingStationNamedExistsAt(String name, String address) {
        stationManager.createStation(name, address);
    }

    @Given("the following charging stations exist:")
    public void theFollowingChargingStationsExist(List<Map<String, String>> rows) {
        for (Map<String, String> row : rows) {
            stationManager.createStation(row.get("name"), row.get("address"));
        }
    }

    // ---------- When ----------

    @When("the owner creates a charging station named {string} at {string}")
    public void theOwnerCreatesAChargingStation(String name, String address) {
        stationManager.createStation(name, address);
    }

    @When("the owner tries to create a charging station named {string} at {string}")
    public void theOwnerTriesToCreateAChargingStation(String name, String address) {
        try {
            stationManager.createStation(name, address);
        } catch (RuntimeException e) {
            context.setLastException(e);
        }
    }

    @When("the {role} views all charging stations")
    public void viewsAllChargingStations(String role) {
        context.setListedStations(stationManager.getAllStations());
    }

    // ---------- Then ----------

    @Then("the charging station {string} exists in the network")
    public void theChargingStationExistsInTheNetwork(String name) {
        assertTrue(stationManager.findStationByName(name).isPresent(),
                "Charging station '" + name + "' should exist");
    }

    @Then("the charging station {string} is located at {string}")
    public void theChargingStationIsLocatedAt(String name, String address) {
        assertEquals(address, stationManager.findStationByName(name).orElseThrow().getAddress());
    }

    @Then("the network contains {int} charging station(s)")
    public void theNetworkContainsChargingStations(int count) {
        assertEquals(count, stationManager.getAllStations().size());
    }

    @Then("the following charging stations are listed:")
    public void theFollowingChargingStationsAreListed(List<Map<String, String>> expectedRows) {
        List<ChargingStation> listed = context.getListedStations();
        assertEquals(expectedRows.size(), listed.size(), "Number of listed charging stations");
        for (int i = 0; i < expectedRows.size(); i++) {
            Map<String, String> expected = expectedRows.get(i);
            ChargingStation actual = listed.get(i);
            assertEquals(expected.get("name"), actual.getName());
            assertEquals(expected.get("address"), actual.getAddress());
            if (expected.containsKey("stationId")) {
                assertEquals(expected.get("stationId"), actual.getStationId());
            }
            if (expected.containsKey("chargers")) {
                assertEquals(Integer.parseInt(expected.get("chargers")), actual.getChargers().size(),
                        "Number of chargers at " + actual.getName());
            }
        }
    }
}
