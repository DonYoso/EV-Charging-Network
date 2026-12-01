package at.technikum.evcharging;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;
import java.util.*;

import static org.assertj.core.api.Assertions.*;

public class NetworkSteps {
    private final ChargingStationManager network = new ChargingStationManager();
    private final Map<String, String> stationIds = new HashMap<>();
    private ChargingStation created;
    private List<ChargingStation> directory;
    private List<Charger> overview;
    private Throwable rejection;

    @Given("station {string} at {string}")
    @When("the owner creates station {string} at {string}")
    public void createStation(String name, String address) {
        created = network.createStation(name, address);
        stationIds.put(name, created.id());
    }

    @Then("the stored station is named {string} at {string}")
    public void verifyStation(String name, String address) {
        assertThat(created.id()).isNotBlank();
        ChargingStation stored = network.findStation(created.id());
        assertThat(stored.name()).isEqualTo(name);
        assertThat(stored.address()).isEqualTo(address);
    }

    @When("the owner/customer opens the station directory")
    public void openDirectory() {
        directory = network.getAllStations();
    }

    @Then("the directory contains exactly these station names:")
    public void verifyDirectory(DataTable names) {
        assertThat(directory).extracting(ChargingStation::name)
                .containsExactlyInAnyOrderElementsOf(names.asList());
    }

    @When("the owner tries to create station {string} without an address")
    public void createWithoutAddress(String name) {
        rejection = catchThrowable(() -> network.createStation(name, " "));
    }

    @Then("station creation is rejected and the directory is empty")
    public void verifyCreationRejected() {
        assertThat(rejection).isInstanceOf(IllegalArgumentException.class);
        assertThat(network.getAllStations()).isEmpty();
    }

    @When("the owner adds a(n) {word} charger to {string}")
    public void addCharger(String type, String station) {
        network.addCharger(stationIds.get(station), ChargerType.valueOf(type));
    }

    @Then("the chargers at {string} have distinct IDs and these types and statuses:")
    public void verifyInstallation(String station, DataTable expected) {
        inspectStation(station);
        assertThat(overview).extracting(Charger::id).doesNotHaveDuplicates().doesNotContainNull();
        verifyOverview(expected);
    }

    @When("the owner tries to add an AC charger to an unknown station ID")
    public void assignToUnknownStation() {
        rejection = catchThrowable(() -> network.addCharger("unknown", ChargerType.AC));
    }

    @Then("the assignment is rejected and {string} has no chargers")
    public void verifyAssignmentRejected(String station) {
        assertThat(rejection).isInstanceOf(IllegalArgumentException.class);
        assertThat(network.getChargers(stationIds.get(station))).isEmpty();
    }

    @Given("these chargers are installed at {string}:")
    public void installChargers(String station, DataTable table) {
        for (var row : table.asMaps()) {
            network.addCharger(stationIds.get(station), ChargerType.valueOf(row.get("type")),
                    ChargerStatus.valueOf(row.get("status")));
        }
    }

    @When("the owner/customer inspects the chargers at {string}")
    public void inspectStation(String station) {
        overview = network.getChargers(stationIds.get(station));
    }

    @Then("the charger overview shows exactly:")
    public void verifyOverview(DataTable expected) {
        var rows = expected.asMaps().stream()
                .map(row -> tuple(row.get("type"), row.get("status"))).toList();
        assertThat(overview).extracting(c -> c.type().name(), c -> c.status().name())
                .containsExactlyInAnyOrderElementsOf(rows);
    }

    @Then("the charger overview is empty")
    public void verifyNoChargers() {
        assertThat(overview).isEmpty();
    }

    @Given("the network has the following stations and charger types:")
    public void installNetwork(DataTable sites) {
        for (var site : sites.asMaps()) {
            String name = site.get("station");
            createStation(name, site.get("address"));
            for (String type : site.get("chargers").split(", ")) {
                addCharger(type, name);
            }
        }
    }

    @Then("the directory shows exactly these stations with their charger counts:")
    public void verifyInventory(DataTable counts) {
        var expected = counts.asMaps().stream()
                .map(row -> tuple(row.get("station"), Integer.parseInt(row.get("count")))).toList();
        assertThat(directory).extracting(ChargingStation::id).doesNotHaveDuplicates();
        assertThat(directory).extracting(ChargingStation::name,
                station -> network.getChargers(station.id()).size())
                .containsExactlyInAnyOrderElementsOf(expected);
    }

    @Then("only the second charger is available")
    public void verifyUsableCharger() {
        assertThat(overview).extracting(Charger::isAvailable).containsExactly(false, true, false);
    }
}
