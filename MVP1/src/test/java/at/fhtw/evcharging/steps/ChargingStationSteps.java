package at.fhtw.evcharging.steps;

import at.fhtw.evcharging.domain.ChargingStation;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

/** Step definitions for EP-01 Charging Station (US-01, US-02). */
public class ChargingStationSteps {

    private final NetworkContext context;
    private List<ChargingStation> readStations;
    private ChargingStation readStation;

    public ChargingStationSteps(NetworkContext context) {
        this.context = context;
    }

    // ---------- US-01 create Charging Station ----------

    @Given("the Charging Network has no Charging Stations")
    public void theChargingNetworkHasNoChargingStations() {
        assertEquals(0, context.stationManager.getAllChargingStations().size());
    }

    @Given("the Owner has created Charging Station {int} named {string} at {string}")
    public void theOwnerHasCreatedChargingStation(int stationId, String name, String address) {
        context.stationManager.addChargingStation(new ChargingStation(stationId, name, address));
    }

    @When("the Owner creates Charging Station {int} named {string} at {string}")
    public void theOwnerCreatesChargingStation(int stationId, String name, String address) {
        try {
            context.stationManager.addChargingStation(new ChargingStation(stationId, name, address));
        } catch (IllegalArgumentException e) {
            context.lastException = e;
        }
    }

    @When("the Owner creates the following Charging Stations:")
    public void theOwnerCreatesTheFollowingChargingStations(List<Map<String, String>> rows) {
        for (Map<String, String> row : rows) {
            context.stationManager.addChargingStation(new ChargingStation(
                    Integer.parseInt(row.get("stationId")), row.get("name"), row.get("address")));
        }
    }

    @Then("the Charging Network contains {int} Charging Station(s)")
    public void theChargingNetworkContainsChargingStations(int expected) {
        assertEquals(expected, context.stationManager.getAllChargingStations().size());
    }

    @Then("Charging Station {int} is named {string} and located at {string}")
    public void chargingStationIsNamedAndLocatedAt(int stationId, String name, String address) {
        ChargingStation station = context.stationManager.getChargingStation(stationId);
        assertNotNull(station, "Charging Station " + stationId + " not found");
        assertEquals(name, station.getName());
        assertEquals(address, station.getAddress());
    }

    @Then("the creation is rejected with the message {string}")
    public void theCreationIsRejectedWithTheMessage(String message) {
        assertNotNull(context.lastException, "expected the creation to be rejected");
        assertEquals(message, context.lastException.getMessage());
    }

    // ---------- US-02 read Charging Stations ----------

    @Given("the Charging Network has the following Charging Stations:")
    public void theChargingNetworkHasTheFollowingChargingStations(List<Map<String, String>> rows) {
        theOwnerCreatesTheFollowingChargingStations(rows);
    }

    @When("the Owner reads all Charging Stations")
    public void theOwnerReadsAllChargingStations() {
        readStations = context.stationManager.getAllChargingStations();
    }

    @Then("the Owner sees {int} Charging Stations")
    public void theOwnerSeesChargingStations(int expected) {
        assertEquals(expected, readStations.size());
    }

    @Then("the Owner sees the Charging Stations in this order:")
    public void theOwnerSeesTheChargingStationsInThisOrder(List<Map<String, String>> rows) {
        assertEquals(rows.size(), readStations.size());
        for (int i = 0; i < rows.size(); i++) {
            assertEquals(Integer.parseInt(rows.get(i).get("stationId")), readStations.get(i).getStationId());
            assertEquals(rows.get(i).get("name"), readStations.get(i).getName());
        }
    }

    @When("the Owner reads Charging Station {int}")
    public void theOwnerReadsChargingStation(int stationId) {
        readStation = context.stationManager.getChargingStation(stationId);
    }

    @Then("the Owner sees Charging Station {string} at {string}")
    public void theOwnerSeesChargingStationAt(String name, String address) {
        assertNotNull(readStation, "no Charging Station was found");
        assertEquals(name, readStation.getName());
        assertEquals(address, readStation.getAddress());
    }

    @Then("no Charging Station is found")
    public void noChargingStationIsFound() {
        assertNull(readStation);
    }
}
