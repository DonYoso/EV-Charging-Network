package at.fhtw.evcharging.steps;

import at.fhtw.evcharging.manager.ChargingStationManager;
import at.fhtw.evcharging.model.Charger;
import at.fhtw.evcharging.model.ChargerType;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Step definitions for the epic "Manage chargers" and for viewing the chargers of a station.
 */
public class ChargerSteps {

    private final TestContext context;
    private final ChargingStationManager stationManager;

    public ChargerSteps(TestContext context) {
        this.context = context;
        this.stationManager = context.getStationManager();
    }

    // ---------- Given ----------

    @Given("the charging station {string} has {int} AC and {int} DC chargers")
    public void theChargingStationHasChargers(String stationName, int ac, int dc) {
        addChargers(stationName, ac, dc);
    }

    @Given("the following charging stations with chargers exist:")
    public void theFollowingChargingStationsWithChargersExist(List<Map<String, String>> rows) {
        for (Map<String, String> row : rows) {
            stationManager.createStation(row.get("name"), row.get("address"));
            addChargers(row.get("name"), Integer.parseInt(row.get("ac")), Integer.parseInt(row.get("dc")));
        }
    }

    // ---------- When ----------

    @When("the owner adds a charger of type {chargerType} to the charging station {string}")
    public void theOwnerAddsAChargerOfType(ChargerType type, String stationName) {
        context.setLastAddedCharger(stationManager.addCharger(stationName, type));
    }

    @When("the owner adds {int} AC and {int} DC chargers to the charging station {string}")
    public void theOwnerAddsChargers(int ac, int dc, String stationName) {
        addChargers(stationName, ac, dc);
    }

    @When("the owner tries to add a charger of type {chargerType} to the charging station {string}")
    public void theOwnerTriesToAddAChargerOfType(ChargerType type, String stationName) {
        try {
            stationManager.addCharger(stationName, type);
        } catch (RuntimeException e) {
            context.setLastException(e);
        }
    }

    @When("the {role} views the chargers of the charging station {string}")
    public void viewsTheChargersOfTheChargingStation(String role, String stationName) {
        context.setListedChargers(stationManager.getChargers(stationName));
    }

    @When("the {role} tries to view the chargers of the charging station {string}")
    public void triesToViewTheChargersOfTheChargingStation(String role, String stationName) {
        try {
            context.setListedChargers(stationManager.getChargers(stationName));
        } catch (RuntimeException e) {
            context.setLastException(e);
        }
    }

    @When("the {role} views the available chargers of the charging station {string}")
    public void viewsTheAvailableChargersOfTheChargingStation(String role, String stationName) {
        context.setListedChargers(stationManager.getAvailableChargers(stationName));
    }

    // ---------- Then ----------

    @Then("the listed chargers comprise {int} AC and {int} DC chargers")
    public void theListedChargersComprise(int ac, int dc) {
        List<Charger> listed = context.getListedChargers();
        assertEquals(ac, listed.stream().filter(c -> c.getType() == ChargerType.AC).count(), "AC chargers");
        assertEquals(dc, listed.stream().filter(c -> c.getType() == ChargerType.DC).count(), "DC chargers");
        assertEquals(ac + dc, listed.size(), "Total chargers");
    }

    @Then("the charging station {string} provides {int} charger(s)")
    public void theChargingStationProvidesChargers(String stationName, int count) {
        assertEquals(count, stationManager.getChargers(stationName).size());
    }

    @Then("the new charger is of type {chargerType}")
    public void theNewChargerIsOfType(ChargerType type) {
        assertNotNull(context.getLastAddedCharger(), "No charger has been added");
        assertEquals(type, context.getLastAddedCharger().getType());
    }

    @Then("the new charger has the ID {string}")
    public void theNewChargerHasTheId(String chargerId) {
        assertNotNull(context.getLastAddedCharger(), "No charger has been added");
        assertEquals(chargerId, context.getLastAddedCharger().getChargerId());
    }

    @Then("the following chargers are listed:")
    public void theFollowingChargersAreListed(List<Map<String, String>> expectedRows) {
        List<Charger> listed = context.getListedChargers();
        assertEquals(expectedRows.size(), listed.size(), "Number of listed chargers");
        for (int i = 0; i < expectedRows.size(); i++) {
            Map<String, String> expected = expectedRows.get(i);
            Charger actual = listed.get(i);
            assertEquals(expected.get("chargerId"), actual.getChargerId());
            assertEquals(expected.get("type"), actual.getType().name());
            assertEquals(expected.get("status"), actual.getStatus().name());
        }
    }

    // ---------- helper (test setup only, delegates to the manager) ----------

    private void addChargers(String stationName, int ac, int dc) {
        for (int i = 0; i < ac; i++) {
            stationManager.addCharger(stationName, ChargerType.AC);
        }
        for (int i = 0; i < dc; i++) {
            stationManager.addCharger(stationName, ChargerType.DC);
        }
    }
}
