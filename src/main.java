public class Main {

    public static void main(String[] args) {

        System.out.println("========== Sports Car Demo ==========\n");
        Automobile sportsCar = new SportsCar("Ferrari", "F40", 1992, "Red");

        sportsCar.startEngine();
        sportsCar.accelerate(80);
        sportsCar.shiftGearUp();
        sportsCar.shiftGearUp();
        sportsCar.addPassengers(1);
        sportsCar.toggleHeadlights(true);
        sportsCar.activateHazardLights();
        sportsCar.runDiagnostics();

        sportsCar.deactivateHazardLights();
        sportsCar.stop();
        sportsCar.turnOffEngine();

        // Test default interface methods via the interface reference
        System.out.println("Is speeding at 350 km/h? " + sportsCar.isSpeeding(350));
        System.out.println("Is low fuel at 10%?      " + sportsCar.isLowFuel(10));

        System.out.println("\n========== Sedan Demo ==========\n");
        Automobile sedan = new Sedan("Toyota", "Camry", 2022, "Silver");

        sedan.startEngine();
        sedan.accelerate(120);
        sedan.shiftGearUp();
        sedan.shiftGearUp();
        sedan.shiftGearUp();
        sedan.addPassengers(3);
        sedan.addPassengers(5); // Should warn — would exceed Sedan's MAX_PASSENGERS
        sedan.honk();
        sedan.runDiagnostics();

        sedan.stop();
        sedan.turnOffEngine();

        System.out.println("\n========== Polymorphism Demo ==========\n");
        // Array of Automobile references — works because both implement Automobile
        Automobile[] fleet = {
                new SportsCar("Lamborghini", "Huracan", 2023, "Yellow"),
                new Sedan("Honda", "Accord", 2021, "Blue"),
                new Sedan("BMW", "M3", 2022, "Black")
        };

        for (Automobile car : fleet) {
            car.startEngine();
            car.accelerate(60);
            car.runDiagnostics();
            car.turnOffEngine();
            System.out.println();
        }

        System.out.println("\n========== displayInfo via Vehicle reference ==========\n");
        // displayInfo() lives in Vehicle — need a Vehicle reference to call it
        Vehicle v1 = new SportsCar("Porsche", "911", 2020, "White");
        Vehicle v2 = new Sedan("Ford", "Mondeo", 2019, "Gray");

        v1.displayInfo();
        v2.displayInfo();
    }
}