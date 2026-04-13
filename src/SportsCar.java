public class SportsCar extends Vehicle implements Automobile {

    private boolean engineRunning;
    private int currentGear = 1;
    private boolean headlightsOn;
    private boolean hazardLightsOn;
    private int passengerCount = 0;
    private String registrationNumber = "";

    public SportsCar(String make, String model, int year, String color) {
        super(make, model, year, color);
    }

    // ─── Engine Operations ───────────────────────────────────────────────────────

    @Override
    public void startEngine() {
        engineRunning = true;
        System.out.println("SportsCar engine started.");
    }

    @Override
    public void turnOffEngine() {
        engineRunning = false;
        currentSpeed = 0; // Safety
        System.out.println("SportsCar engine turned off.");
    }

    @Override
    public boolean isEngineRunning() {
        return engineRunning;
    }

    // ─── Gear Operations ─────────────────────────────────────────────────────────

    @Override
    public void shiftGearUp() {
        if (currentGear < MAX_GEAR) {
            currentGear++;
            System.out.println("Shifted up to gear " + currentGear);
        } else {
            System.out.println("Already at maximum gear!");
        }
    }

    @Override
    public void shiftGearDown() {
        if (currentGear > 1) {
            currentGear--;
            System.out.println("Shifted down to gear " + currentGear);
        } else {
            System.out.println("Already at lowest gear.");
        }
    }

    @Override
    public int getCurrentGear() {
        return currentGear;
    }

    // ─── Driving & Fuel ──────────────────────────────────────────────────────────

    @Override
    public void accelerate(double amount) {
        if (!engineRunning) {
            System.out.println("Cannot accelerate — engine is off.");
            return;
        }

        currentSpeed += amount;

        if (currentSpeed > MAX_SPEED) {
            currentSpeed = MAX_SPEED;
        }
    }

    @Override
    public void stop() {
        currentSpeed = 0;
    }

    @Override
    public void gas(double litres) {
        fuelLevel += litres;

        if (fuelLevel > FUEL_TANK_LIMIT) {
            fuelLevel = FUEL_TANK_LIMIT;
        }
    }

    // ─── Safety & Signals ────────────────────────────────────────────────────────

    @Override
    public void honk() {
        System.out.println("SportsCar horn: Beep Beep!");
    }

    @Override
    public void toggleHeadlights(boolean on) {
        headlightsOn = on;
        System.out.println("Headlights " + (on ? "ON" : "OFF"));
    }

    @Override
    public boolean areHeadlightsOn() {
        return headlightsOn;
    }

    @Override
    public void activateHazardLights() {
        hazardLightsOn = true;
        System.out.println("Hazard lights ACTIVATED.");
    }

    @Override
    public void deactivateHazardLights() {
        hazardLightsOn = false;
        System.out.println("Hazard lights DEACTIVATED.");
    }

    // ─── Passenger Management ────────────────────────────────────────────────────

    @Override
    public int getPassengerCount() {
        return passengerCount;
    }

    @Override
    public void addPassengers(int count) {
        if (passengerCount + count > MAX_PASSENGERS) {
            System.out.println("Cannot add " + count + " passengers. MAX = " + MAX_PASSENGERS);
        } else {
            passengerCount += count;
            System.out.println(count + " passenger(s) added. Total = " + passengerCount);
        }
    }

    // ─── Diagnostics ─────────────────────────────────────────────────────────────

    @Override
    public void runDiagnostics() {
        System.out.println("===== SportsCar Diagnostics =====");
        System.out.println("Engine: " + (engineRunning ? "Running" : "Off"));
        System.out.println("Gear: " + currentGear);
        System.out.println("Speed: " + currentSpeed + " km/h");
        System.out.println("Fuel: " + fuelLevel + "%");
        System.out.println("Headlights: " + (headlightsOn ? "On" : "Off"));
        System.out.println("Hazards: " + (hazardLightsOn ? "On" : "Off"));
        System.out.println("Passengers: " + passengerCount);
        System.out.println("=================================");
    }

}