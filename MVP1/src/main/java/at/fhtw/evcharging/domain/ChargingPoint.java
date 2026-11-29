package at.fhtw.evcharging.domain;

/**
 * Charging Point of a Charging Station (EP-02).
 * A Charging Point offers exactly one Charging Mode (AC or DC) and has an Operating Status.
 * A new Charging Point is AVAILABLE.
 */
public class ChargingPoint {

    private final int chargingPointId;
    private final ChargingMode chargingMode;
    private OperatingStatus operatingStatus;

    public ChargingPoint(int chargingPointId, ChargingMode chargingMode) {
        if (chargingMode == null) {
            throw new IllegalArgumentException("Charging Mode of Charging Point is required");
        }
        this.chargingPointId = chargingPointId;
        this.chargingMode = chargingMode;
        this.operatingStatus = OperatingStatus.AVAILABLE;
    }

    public int getChargingPointId() {
        return chargingPointId;
    }

    public ChargingMode getChargingMode() {
        return chargingMode;
    }

    public OperatingStatus getOperatingStatus() {
        return operatingStatus;
    }

    public void setOperatingStatus(OperatingStatus status) {
        if (status == null) {
            throw new IllegalArgumentException("Operating Status of Charging Point is required");
        }
        this.operatingStatus = status;
    }

    @Override
    public String toString() {
        return "Charging Point " + chargingPointId + " (" + chargingMode + ", " + operatingStatus + ")";
    }
}
