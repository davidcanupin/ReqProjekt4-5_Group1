package at.fhtw.evcharging.steps;

import at.fhtw.evcharging.domain.ChargingMode;
import at.fhtw.evcharging.domain.ChargingPoint;
import at.fhtw.evcharging.domain.ChargingStation;
import at.fhtw.evcharging.domain.OperatingStatus;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

/** Step definitions for EP-02 Charging Point (US-05, US-06). */
public class ChargingPointSteps {

    private final NetworkContext context;
    private List<ChargingPoint> readChargingPoints;
    private ChargingPoint readChargingPoint;

    public ChargingPointSteps(NetworkContext context) {
        this.context = context;
    }

    // ---------- US-05 create Charging Point (AC/DC) at Charging Station ----------

    @When("the Owner creates Charging Point {int} with Charging Mode {word} at Charging Station {int}")
    public void theOwnerCreatesChargingPoint(int chargingPointId, String chargingMode, int stationId) {
        try {
            createChargingPoint(stationId, chargingPointId, chargingMode);
        } catch (IllegalArgumentException e) {
            context.lastException = e;
        }
    }

    @Given("the following Charging Points exist:")
    @When("the Owner creates the following Charging Points:")
    public void theOwnerCreatesTheFollowingChargingPoints(List<Map<String, String>> rows) {
        for (Map<String, String> row : rows) {
            createChargingPoint(Integer.parseInt(row.get("stationId")),
                    Integer.parseInt(row.get("chargingPointId")), row.get("chargingMode"));
        }
    }

    @Then("Charging Station {int} has {int} Charging Point(s)")
    public void chargingStationHasChargingPoints(int stationId, int expected) {
        assertEquals(expected, station(stationId).getChargingPoints().size());
    }

    @Then("Charging Point {int} at Charging Station {int} has Charging Mode {word} and Operating Status {word}")
    public void chargingPointHasChargingModeAndOperatingStatus(int chargingPointId, int stationId,
                                                               String chargingMode, String operatingStatus) {
        ChargingPoint point = station(stationId).getChargingPoints().stream()
                .filter(p -> p.getChargingPointId() == chargingPointId)
                .findFirst()
                .orElse(null);
        assertNotNull(point, "Charging Point " + chargingPointId + " not found at Charging Station " + stationId);
        assertEquals(ChargingMode.valueOf(chargingMode), point.getChargingMode());
        assertEquals(OperatingStatus.valueOf(operatingStatus), point.getOperatingStatus());
    }

    @Then("the Charging Stations have the following number of Charging Points:")
    public void theChargingStationsHaveTheFollowingNumberOfChargingPoints(List<Map<String, String>> rows) {
        for (Map<String, String> row : rows) {
            chargingStationHasChargingPoints(Integer.parseInt(row.get("stationId")),
                    Integer.parseInt(row.get("count")));
        }
    }

    @Then("all Charging Points have Operating Status {word}")
    public void allChargingPointsHaveOperatingStatus(String operatingStatus) {
        for (ChargingStation station : context.stationManager.getAllChargingStations()) {
            for (ChargingPoint point : station.getChargingPoints()) {
                assertEquals(OperatingStatus.valueOf(operatingStatus), point.getOperatingStatus(), point.toString());
            }
        }
    }

    // ---------- US-06 read Charging Points of Charging Station ----------

    @When("the Owner reads the Charging Points of Charging Station {int}")
    public void theOwnerReadsTheChargingPointsOfChargingStation(int stationId) {
        readChargingPoints = station(stationId).getChargingPoints();
    }

    @Then("the Owner sees {int} Charging Points")
    public void theOwnerSeesChargingPoints(int expected) {
        assertEquals(expected, readChargingPoints.size());
    }

    @Then("{int} of them have Charging Mode AC and {int} have Charging Mode DC")
    public void ofThemHaveChargingModeACAndDC(int expectedAc, int expectedDc) {
        assertEquals(expectedAc, readChargingPoints.stream().filter(p -> p.getChargingMode() == ChargingMode.AC).count());
        assertEquals(expectedDc, readChargingPoints.stream().filter(p -> p.getChargingMode() == ChargingMode.DC).count());
    }

    @Then("the Owner sees the Charging Points in this order:")
    public void theOwnerSeesTheChargingPointsInThisOrder(List<Map<String, String>> rows) {
        assertEquals(rows.size(), readChargingPoints.size());
        for (int i = 0; i < rows.size(); i++) {
            ChargingPoint point = readChargingPoints.get(i);
            assertEquals(Integer.parseInt(rows.get(i).get("chargingPointId")), point.getChargingPointId());
            assertEquals(ChargingMode.valueOf(rows.get(i).get("chargingMode")), point.getChargingMode());
            assertEquals(OperatingStatus.valueOf(rows.get(i).get("operatingStatus")), point.getOperatingStatus());
        }
    }

    @When("the Owner reads Charging Point {int}")
    public void theOwnerReadsChargingPoint(int chargingPointId) {
        readChargingPoint = context.stationManager.getChargingPoint(chargingPointId);
    }

    @Then("the Owner sees Charging Point {int} with Charging Mode {word}")
    public void theOwnerSeesChargingPointWithChargingMode(int chargingPointId, String chargingMode) {
        assertNotNull(readChargingPoint, "no Charging Point was found");
        assertEquals(chargingPointId, readChargingPoint.getChargingPointId());
        assertEquals(ChargingMode.valueOf(chargingMode), readChargingPoint.getChargingMode());
    }

    @Then("no Charging Point is found")
    public void noChargingPointIsFound() {
        assertNull(readChargingPoint);
    }

    // ---------- helpers ----------

    private void createChargingPoint(int stationId, int chargingPointId, String chargingMode) {
        ChargingStation station = context.stationManager.getChargingStation(stationId);
        if (station == null) {
            throw new IllegalArgumentException("Charging Station " + stationId + " does not exist");
        }
        station.addChargingPoint(new ChargingPoint(chargingPointId, ChargingMode.valueOf(chargingMode)));
    }

    private ChargingStation station(int stationId) {
        ChargingStation station = context.stationManager.getChargingStation(stationId);
        assertNotNull(station, "Charging Station " + stationId + " not found");
        return station;
    }
}
