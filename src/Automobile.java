public interface Automobile {
    void accelerate(double amount); // ADD

    void stop();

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

    void deactivateHazardLights(); // ✅ Added missing method

    // ─── Passenger Management ────────────────────────────────────────────────────
    int getPassengerCount();

    void addPassengers(int count);

    // ─── Diagnostics ─────────────────────────────────────────────────────────────
    void runDiagnostics();

    // ─── Default Methods ─────────────────────────────────────────────────────────

    default boolean isSpeeding(double currentSpeed) {
        return currentSpeed > MAX_SPEED;
    }

    default boolean isLowFuel(double fuelLevel) {
        return fuelLevel < LOW_FUEL_MARK;
    }
}