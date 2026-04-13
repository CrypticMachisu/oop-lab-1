public interface Automobile {

    // ─── Constants ───────────────────────────────────────────────────────────────

    int MAX_GEAR = 6; // Maximum number of gears
    double MAX_SPEED = 300.0; // Maximum speed in km/h
    double FUEL_TANK_LIMIT = 100.0; // Full tank percentage
    double LOW_FUEL_MARK = 15.0; // Low fuel warning threshold (%)
    int MAX_PASSENGERS = 8; // Maximum passengers allowed

    // ─── Engine Operations ───────────────────────────────────────────────────────
    void startEngine();

    void turnOffEngine();

    boolean isEngineRunning();

    // ─── Gear & Drive ────────────────────────────────────────────────────────────
    void shiftGearUp();

    void shiftGearDown();

    int getCurrentGear();

    // ─── Safety & Signalling ─────────────────────────────────────────────────────
    void honk();
    void toggleHeadlights(boolean on);
    boolean areHeadlightsOn();
    void activateHazardLights();

    // ─── Passenger Management ────────────────────────────────────────────────────

    /**
     * Returns the number of passengers currently in the vehicle.
     */
    int getPassengerCount();

    /**
     * Adds one or more passengers if capacity allows.
     */
    void addPassengers(int count);

    // ─── Diagnostics ─────────────────────────────────────────────────────────────

    /**
     * Runs a basic diagnostics check and prints a report.
     */
    void runDiagnostics();

    /**
     * Returns the vehicle's registration/plate number.
     */
    String getRegistrationNumber();

    // ─── Default Methods ─────────────────────────────────────────────────────────

    /**
     * Returns true if the vehicle's speed exceeds the maximum allowed speed.
     */
    default boolean isSpeeding(double currentSpeed) {
        return currentSpeed > MAX_SPEED;
    }

    /**
     * Prints a low fuel warning if fuel is below the LOW_FUEL_MARK.
     */
    default void checkFuelWarning(double fuelLevel) {
        if (fuelLevel < LOW_FUEL_MARK) {
            System.out.println("⚠ WARNING: Fuel is low (" + fuelLevel + "%). Please refuel soon.");
        }
    }

    /**
     * Returns a formatted status summary string.
     */
    default String getStatusSummary(boolean engineRunning, int gear, double speed) {
        return "Engine: " + (engineRunning ? "ON" : "OFF") +
                " | Gear: " + gear +
                " | Speed: " + speed + " km/h";
    }
}
