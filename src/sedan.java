public class Sedan extends Vehicle implements Automobile {

    private boolean engineRunning;
    private int currentGear;
    private boolean headlightsOn;
    private boolean hazardLightsOn;
    private int passengerCount;

    public Sedan(String make, String model, int year, String color) {
        super(make, model, year, color);

        this.engineRunning = false;
        this.currentGear = 1;
        this.headlightsOn = false;
        this.hazardLightsOn = false;
        this.passengerCount = 0;

    }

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
        fuelLevel = Math.min(FUEL_TANK_LIMIT, fuelLevel + litres);
    }

    @Override
    public void startEngine() {
        engineRunning = true;
        System.out.println("Engine started");
    }

    @Override
    public void turnOffEngine() {
        engineRunning = false;
        currentSpeed = 0;
        System.out.println("Engine turned off");
    }

    @Override
    public boolean isEngineRunning() {
        return engineRunning;
    }

    @Override
    public void shiftGearUp() {
        if (currentGear < MAX_GEAR) {
            currentGear++;
            System.out.println("Shifted up to gear " + currentGear);
        } else {
            System.out.println("Already at max gear");
        }
    }

    @Override
    public void shiftGearDown() {
        if (currentGear > 1) {
            currentGear--;
            System.out.println("Shifted down to gear " + currentGear);
        } else {
            System.out.println("Already at lowest gear");
        }
    }

    @Override
    public int getCurrentGear() {
        return currentGear;
    }

    @Override
    public void honk() {
        System.out.println("Beep beep!");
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
        System.out.println("Hazard lights activated");
    }

    @Override
    public int getPassengerCount() {
        return passengerCount;
    }

    @Override
    public void addPassengers(int count) {
        if (passengerCount + count > MAX_PASSENGERS) {
            System.out.println("Cannot exceed max passengers (" + MAX_PASSENGERS + ")");
        } else {
            passengerCount += count;
            System.out.println(count + " passenger(s) added. Total: " + passengerCount);
        }
    }

    @Override
    public void runDiagnostics() {
        System.out.println("===== Sedan Diagnostics =====");
        System.out.println("Engine     : " + (engineRunning ? "Running" : "Off"));
        System.out.println("Gear       : " + currentGear);
        System.out.println("Speed      : " + currentSpeed + " km/h");
        System.out.println("Fuel       : " + fuelLevel + "%");
        System.out.println("Headlights : " + (headlightsOn ? "On" : "Off"));
        System.out.println("Hazards    : " + (hazardLightsOn ? "On" : "Off"));
        System.out.println("Passengers : " + passengerCount);
        System.out.println("=============================");
    }

    @Override
    public void deactivateHazardLights() {
        hazardLightsOn = false;
        System.out.println("Hazard lights deactivated");
    }
}