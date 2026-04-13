public abstract class Vehicle {

    // Fields (attributes)
    protected String make;
    protected String model;
    protected int year;
    protected String color;
    protected double fuelLevel;
    protected double currentSpeed;
    protected int mileage;

    // Constructor
    public Vehicle(String make, String model, int year, String color) {
        this.make = make;
        this.model = model;
        this.year = year;
        this.color = color;
        this.fuelLevel = 100.0;
        this.currentSpeed = 0.0;
        this.mileage = 0;
    }

    public abstract void accelerate(double amount);

    public abstract void stop();

    public abstract void gas(double litres);

    public void displayInfo() {
        System.out.println("========== Vehicle Info ==========");
        System.out.println("  Make         : " + make);
        System.out.println("  Model        : " + model);
        System.out.println("  Year         : " + year);
        System.out.println("  Color        : " + color);
        System.out.println("  Fuel Level   : " + fuelLevel + "%");
        System.out.println("  Current Speed: " + currentSpeed + " km/h");
        System.out.println("  Mileage      : " + mileage + " km");
        System.out.println("==================================");
    }

    public boolean isMoving() {
        return currentSpeed > 0;
    }

    public boolean needsFuel() {
        return fuelLevel < 15.0;
    }

    // ─── Getters ─────────────────────────────────────────────────────────────────

    public String getMake() {
        return make;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public String getColor() {
        return color;
    }

    public double getFuelLevel() {
        return fuelLevel;
    }

    public double getCurrentSpeed() {
        return currentSpeed;
    }

    public int getMileage() {
        return mileage;
    }

    // ─── Setters ─────────────────────────────────────────────────────────────────

    public void setMake(String make) {
        this.make = make;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public void setColor(String color) {
        this.color = color;
    }

    protected void setFuelLevel(double fuelLevel) {
        this.fuelLevel = Math.min(100.0, Math.max(0.0, fuelLevel));
    }

    protected void setCurrentSpeed(double speed) {
        this.currentSpeed = Math.max(0.0, speed);
    }

    protected void addMileage(int km) {
        this.mileage += km;
    }

}
