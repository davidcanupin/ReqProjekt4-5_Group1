package at.fhtw.evcharging.domain;

import java.util.ArrayList;
import java.util.List;

/**
 * Charging Station of the Charging Network (EP-01).
 */
public class ChargingStation {

    private final int stationId;
    private String name;
    private String address;
    private final List<ChargingPoint> chargingPoints = new ArrayList<>();

    public ChargingStation(int stationId, String name, String address) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name of Charging Station is required");
        }
        if (address == null || address.isBlank()) {
            throw new IllegalArgumentException("Address of Charging Station is required");
        }
        this.stationId = stationId;
        this.name = name;
        this.address = address;
    }

    public int getStationId() {
        return stationId;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    /** US-05: create Charging Point (AC/DC) at this Charging Station. */
    public void addChargingPoint(ChargingPoint chargingPoint) {
        chargingPoints.add(chargingPoint);
    }

    /** Removes a Charging Point from this Charging Station (see DMD). */
    public void removeChargingPoint(int chargingPointId) {
        chargingPoints.removeIf(point -> point.getChargingPointId() == chargingPointId);
    }

    /** US-06: read Charging Points of this Charging Station (read-only view). */
    public List<ChargingPoint> getChargingPoints() {
        return List.copyOf(chargingPoints);
    }

    @Override
    public String toString() {
        return "Charging Station " + stationId + " - " + name + " (" + address + ")";
    }
}
