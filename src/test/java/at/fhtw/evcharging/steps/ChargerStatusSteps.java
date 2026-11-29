package at.fhtw.evcharging.steps;

import at.fhtw.evcharging.manager.ChargingStationManager;
import at.fhtw.evcharging.model.Charger;
import at.fhtw.evcharging.model.ChargerStatus;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

/**
 * Step definitions for the epic "Monitor charging network" (charger status).
 */
public class ChargerStatusSteps {

    private final TestContext context;
    private final ChargingStationManager stationManager;

    public ChargerStatusSteps(TestContext context) {
        this.context = context;
        this.stationManager = context.getStationManager();
    }

    @Given("the charger {string} has the status {chargerStatus}")
    public void theChargerHasTheStatus(String chargerId, ChargerStatus status) {
        stationManager.updateChargerStatus(chargerId, status);
    }

    @When("the owner changes the status of the charger {string} to {chargerStatus}")
    public void theOwnerChangesTheStatusOfTheCharger(String chargerId, ChargerStatus status) {
        stationManager.updateChargerStatus(chargerId, status);
    }

    @When("the owner tries to change the status of the charger {string} to {chargerStatus}")
    public void theOwnerTriesToChangeTheStatusOfTheCharger(String chargerId, ChargerStatus status) {
        try {
            stationManager.updateChargerStatus(chargerId, status);
        } catch (RuntimeException e) {
            context.setLastException(e);
        }
    }

    @When("the {role} views the status of the charger {string}")
    public void viewsTheStatusOfTheCharger(String role, String chargerId) {
        context.setDisplayedStatus(stationManager.getChargerStatus(chargerId));
    }

    @Then("the status of the charger {string} is {chargerStatus}")
    public void theStatusOfTheChargerIs(String chargerId, ChargerStatus status) {
        assertEquals(status, stationManager.getChargerStatus(chargerId));
    }

    @Then("the displayed status is {chargerStatus}")
    public void theDisplayedStatusIs(ChargerStatus status) {
        assertEquals(status, context.getDisplayedStatus());
    }

    @Then("all listed chargers have the status {chargerStatus}")
    public void allListedChargersHaveTheStatus(ChargerStatus status) {
        assertFalse(context.getListedChargers().isEmpty(), "No chargers have been listed");
        for (Charger charger : context.getListedChargers()) {
            assertEquals(status, charger.getStatus(), "Status of " + charger.getChargerId());
        }
    }
}
