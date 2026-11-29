package at.fhtw.evcharging;

import at.fhtw.evcharging.domain.ChargingMode;
import at.fhtw.evcharging.domain.ChargingPoint;
import at.fhtw.evcharging.domain.ChargingStation;
import at.fhtw.evcharging.domain.Customer;
import at.fhtw.evcharging.domain.OperatingStatus;
import at.fhtw.evcharging.management.ChargingStationManager;
import at.fhtw.evcharging.management.CustomerManager;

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

        // ---------- EP-02 Charging Point (US-05, US-06) ----------
        System.out.println();
        System.out.println("=== US-05: Owner creates 2 to 5 Charging Points per Charging Station ===");
        addChargingPoints(stationManager, 1, "101 AC", "102 DC", "103 DC");
        addChargingPoints(stationManager, 2, "201 AC", "202 AC");
        addChargingPoints(stationManager, 3, "301 AC", "302 AC", "303 DC", "304 DC");
        addChargingPoints(stationManager, 4, "401 AC", "402 DC");
        addChargingPoints(stationManager, 5, "501 AC", "502 AC", "503 AC", "504 DC", "505 DC");
        addChargingPoints(stationManager, 6, "601 AC", "602 DC", "603 DC");
        addChargingPoints(stationManager, 7, "701 AC", "702 DC");
        addChargingPoints(stationManager, 8, "801 AC", "802 AC", "803 DC");
        addChargingPoints(stationManager, 9, "901 AC", "902 DC", "903 DC", "904 DC");
        addChargingPoints(stationManager, 10, "1001 AC", "1002 DC");

        try {
            stationManager.getChargingStation(5).addChargingPoint(new ChargingPoint(506, ChargingMode.AC));
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        System.out.println();
        System.out.println("=== US-06: Owner reads the Charging Points of each Charging Station ===");
        for (ChargingStation station : stationManager.getAllChargingStations()) {
            System.out.println(station.getName() + ": " + station.getChargingPoints());
        }

        // ---------- EP-02 Operating Status (US-09, US-10) ----------
        System.out.println();
        System.out.println("=== US-09: Owner sets Charging Point 303 Out of Order ===");
        ChargingPoint point303 = stationManager.getChargingPoint(303);
        point303.setOperatingStatus(OperatingStatus.OUT_OF_ORDER);
        System.out.println(stationManager.getChargingStation(3).getName() + ": "
                + stationManager.getChargingStation(3).getChargingPoints());

        System.out.println();
        System.out.println("=== US-10: Owner sets the repaired Charging Point 303 Available ===");
        point303.setOperatingStatus(OperatingStatus.AVAILABLE);
        System.out.println(stationManager.getChargingStation(3).getName() + ": "
                + stationManager.getChargingStation(3).getChargingPoints());

        // ---------- EP-03 Customer Account (US-12, US-13, US-16) ----------
        CustomerManager customerManager = new CustomerManager();

        System.out.println();
        System.out.println("=== US-12: 5 Customers register a Customer Account ===");
        customerManager.addCustomer(new Customer(1, "Anna Huber", "anna.huber@example.at"));
        customerManager.addCustomer(new Customer(2, "Lukas Gruber", "lukas.gruber@example.at"));
        customerManager.addCustomer(new Customer(3, "Sophie Bauer", "sophie.bauer@example.at"));
        customerManager.addCustomer(new Customer(4, "David Wagner", "david.wagner@example.at"));
        customerManager.addCustomer(new Customer(5, "Mia Steiner", "mia.steiner@example.at"));

        try {
            customerManager.addCustomer(new Customer(6, "Anna Huber", "anna.huber@example.at"));
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        System.out.println();
        System.out.println("=== US-13: Customer 1 reads own Customer Account ===");
        Customer anna = customerManager.getCustomer(1);
        System.out.printf("%s, Balance: %.2f EUR%n", anna, anna.getAccount().getBalance());

        System.out.println();
        System.out.println("=== US-16: Owner reads all Customers ===");
        for (Customer customer : customerManager.getAllCustomers()) {
            System.out.println(customer);
        }
    }

    /** Helper for the showcase: adds Charging Points given as "id MODE", e.g. "101 AC". */
    private static void addChargingPoints(ChargingStationManager stationManager, int stationId, String... points) {
        ChargingStation station = stationManager.getChargingStation(stationId);
        for (String point : points) {
            String[] parts = point.split(" ");
            station.addChargingPoint(new ChargingPoint(Integer.parseInt(parts[0]), ChargingMode.valueOf(parts[1])));
        }
    }
}
