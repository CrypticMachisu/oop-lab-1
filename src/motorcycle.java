public class motorcycle extends Vehicle {
    public motorcycle(String make, String model, int year, String color) {
        super(make, model, year, color);
    }

    @Override
    public void accelerate(double amount) {
        currentSpeed += amount;

    }

    @Override
    public void stop() {
        currentSpeed = 0;
    }

    @Override
    public void gas(double litres) {
        fuelLevel += litres;
    }
}
