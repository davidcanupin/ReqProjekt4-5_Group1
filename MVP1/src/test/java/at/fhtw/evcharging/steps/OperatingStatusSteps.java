package at.fhtw.evcharging.steps;

import at.fhtw.evcharging.domain.ChargingPoint;
import at.fhtw.evcharging.domain.ChargingStation;
import at.fhtw.evcharging.domain.OperatingStatus;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Step definitions for managing Operating Status (US-09, US-10). */
public class OperatingStatusSteps {

    private final NetworkContext context;

    public OperatingStatusSteps(NetworkContext context) {
        this.context = context;
    }

    @Given("Charging Point {int} is Out of Order")
    public void chargingPointIsOutOfOrder(int chargingPointId) {
        findChargingPoint(chargingPointId).setOperatingStatus(OperatingStatus.OUT_OF_ORDER);
    }

    @When("the Owner sets Charging Point {int} Out of Order")
    public void theOwnerSetsChargingPointOutOfOrder(int chargingPointId) {
        changeOperatingStatus(chargingPointId, OperatingStatus.OUT_OF_ORDER);
    }

    @When("the Owner sets Charging Point {int} Available")
    public void theOwnerSetsChargingPointAvailable(int chargingPointId) {
        changeOperatingStatus(chargingPointId, OperatingStatus.AVAILABLE);
    }

    @Then("Charging Point {int} has Operating Status {word}")
    public void chargingPointHasOperatingStatus(int chargingPointId, String status) {
        assertEquals(OperatingStatus.valueOf(status), findChargingPoint(chargingPointId).getOperatingStatus());
    }

    @Then("the other Charging Points at Charging Station {int} stay AVAILABLE after changing Charging Point {int}")
    public void theOtherChargingPointsStayAvailable(int stationId, int changedChargingPointId) {
        ChargingStation station = context.stationManager.getChargingStation(stationId);
        assertNotNull(station, "no Charging Station was found");
        List<ChargingPoint> points = station.getChargingPoints();
        assertTrue(points.size() > 1, "the station must have at least one other Charging Point");
        assertTrue(points.stream().anyMatch(point -> point.getChargingPointId() == changedChargingPointId));
        for (ChargingPoint point : points) {
            if (point.getChargingPointId() != changedChargingPointId) {
                assertEquals(OperatingStatus.AVAILABLE, point.getOperatingStatus(),
                        "Operating Status changed at Charging Point " + point.getChargingPointId());
            }
        }
    }

    @Then("the Operating Status change is rejected with the message {string}")
    public void theOperatingStatusChangeIsRejected(String message) {
        assertNotNull(context.lastException, "no exception was thrown");
        assertEquals(message, context.lastException.getMessage());
    }

    private void changeOperatingStatus(int chargingPointId, OperatingStatus status) {
        try {
            findChargingPoint(chargingPointId).setOperatingStatus(status);
        } catch (IllegalArgumentException e) {
            context.lastException = e;
        }
    }

    private ChargingPoint findChargingPoint(int chargingPointId) {
        ChargingPoint point = context.stationManager.getChargingPoint(chargingPointId);
        if (point == null) {
            throw new IllegalArgumentException("Charging Point " + chargingPointId + " does not exist");
        }
        return point;
    }
}
