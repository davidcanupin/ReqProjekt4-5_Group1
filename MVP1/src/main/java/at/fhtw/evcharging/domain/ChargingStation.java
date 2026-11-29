package at.fhtw.evcharging.domain;

/**
 * Charging Station of the Charging Network (EP-01).
 */
public class ChargingStation {

    private final int stationId;
    private String name;
    private String address;

    // TODO Berzan (US-05, US-06 / #7, #8): composition with ChargingPoint (2..5):
    //      chargingPoints list, addChargingPoint(ChargingPoint), removeChargingPoint(int), getChargingPoints()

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

    @Override
    public String toString() {
        return "Charging Station " + stationId + " - " + name + " (" + address + ")";
    }
}
