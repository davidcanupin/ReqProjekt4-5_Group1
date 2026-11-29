package at.fhtw.evcharging;

import at.fhtw.evcharging.domain.ChargingStation;
import at.fhtw.evcharging.management.ChargingStationManager;

/**
 * Showcase of the business logic of MVP Part 1 - independent of the Cucumber test code.
 * Run with: mvn compile exec:java (or right-click -> Run 'Main.main()' in IntelliJ).
 */
public class Main {

    public static void main(String[] args) {
        ChargingStationManager stationManager = new ChargingStationManager();

        // ---------- EP-01 Charging Station (US-01, US-02) ----------
        System.out.println("=== US-01: Owner creates 10 Charging Stations ===");
        stationManager.addChargingStation(new ChargingStation(1, "Wien Hauptbahnhof", "Am Hauptbahnhof 1, 1100 Wien"));
        stationManager.addChargingStation(new ChargingStation(2, "Wien Praterstern", "Praterstern 1, 1020 Wien"));
        stationManager.addChargingStation(new ChargingStation(3, "FH Technikum Wien", "Höchstädtplatz 6, 1200 Wien"));
        stationManager.addChargingStation(new ChargingStation(4, "Wien Westbahnhof", "Europaplatz 2, 1150 Wien"));
        stationManager.addChargingStation(new ChargingStation(5, "Donauzentrum", "Wagramer Straße 94, 1220 Wien"));
        stationManager.addChargingStation(new ChargingStation(6, "Shopping City Süd", "Vösendorf Süd 1, 2334 Vösendorf"));
        stationManager.addChargingStation(new ChargingStation(7, "St. Pölten Hauptbahnhof", "Bahnhofplatz 1, 3100 St. Pölten"));
        stationManager.addChargingStation(new ChargingStation(8, "Linz Hauptbahnhof", "Bahnhofplatz 3, 4020 Linz"));
        stationManager.addChargingStation(new ChargingStation(9, "Graz Hauptbahnhof", "Europaplatz 4, 8020 Graz"));
        stationManager.addChargingStation(new ChargingStation(10, "Salzburg Hauptbahnhof", "Südtiroler Platz 1, 5020 Salzburg"));

        try {
            stationManager.addChargingStation(new ChargingStation(1, "Wien Mitte", "Landstraßer Hauptstraße 1, 1030 Wien"));
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        System.out.println();
        System.out.println("=== US-02: Owner reads all Charging Stations ===");
        for (ChargingStation station : stationManager.getAllChargingStations()) {
            System.out.println(station);
        }
        System.out.println("Read Charging Station 3: " + stationManager.getChargingStation(3));

        // ---------- EP-02 Charging Point (US-05, US-06, US-09, US-10) ----------
        // TODO after merge (David): add 2-5 Charging Points per station, read them, set Out of Order / Available

        // ---------- EP-03 Customer Account (US-12, US-13, US-16) ----------
        // TODO after merge (David): register 5 Customers, read one Customer Account, Owner reads all Customers
    }
}
