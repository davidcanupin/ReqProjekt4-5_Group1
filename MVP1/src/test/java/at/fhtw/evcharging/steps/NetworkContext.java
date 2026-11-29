package at.fhtw.evcharging.steps;

import at.fhtw.evcharging.management.ChargingStationManager;
import at.fhtw.evcharging.management.CustomerManager;

/**
 * Shared state for all step definition classes of one scenario.
 * Cucumber (picocontainer) creates a new instance per scenario and injects it
 * into every step class that has it as constructor parameter.
 */
public class NetworkContext {

    public final ChargingStationManager stationManager = new ChargingStationManager();
    public final CustomerManager customerManager = new CustomerManager();

    /** Last exception thrown by the business logic (for "rejected" scenarios). */
    public Exception lastException;
}
