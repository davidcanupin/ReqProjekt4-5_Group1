package at.fhtw.evcharging.management;

import at.fhtw.evcharging.domain.ChargingPoint;
import at.fhtw.evcharging.domain.ChargingStation;

import java.util.ArrayList;
import java.util.List;

/**
 * Management class for all Charging Stations of the Charging Network (EP-01).
 */
public class ChargingStationManager {

    private final List<ChargingStation> chargingStations = new ArrayList<>();

    /** US-01: create Charging Station. A station ID can only be used once. */
    public void addChargingStation(ChargingStation station) {
        if (getChargingStation(station.getStationId()) != null) {
            throw new IllegalArgumentException(
                    "Charging Station " + station.getStationId() + " already exists");
        }
        chargingStations.add(station);
    }

    /** US-02: read one Charging Station by its ID; returns null if it does not exist. */
    public ChargingStation getChargingStation(int stationId) {
        for (ChargingStation station : chargingStations) {
            if (station.getStationId() == stationId) {
                return station;
            }
        }
        return null;
    }

    /** US-02: read all Charging Stations (read-only view). */
    public List<ChargingStation> getAllChargingStations() {
        return List.copyOf(chargingStations);
    }

    /** Finds a Charging Point in all Charging Stations by its ID; returns null if it does not exist. */
    public ChargingPoint getChargingPoint(int chargingPointId) {
        for (ChargingStation station : chargingStations) {
            for (ChargingPoint point : station.getChargingPoints()) {
                if (point.getChargingPointId() == chargingPointId) {
                    return point;
                }
            }
        }
        return null;
    }
}
