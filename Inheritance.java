public class Inheritance {
    @Override
    public String toString() {
        return "Inheritance{}";
    }

    public static void main(String[] args) {
        System.out.println("=== VEHICLE INHERITANCE DEMONSTRATION ===\n");

        System.out.println("1. SINGLE INHERITANCE (Car extends Vehicle):");
        System.out.println("------------------------------------------------");
        Car sedan = new Car("Toyota", "Camry", 2022, 25000.0, 4, "Gasoline", false);
        sedan.displayInfo();
        sedan.startEngine();
        sedan.openSunroof();
        System.out.println("Depreciation: $" + sedan.calculateDepreciation(2024));
        System.out.println();

        System.out.println("2. MULTILEVEL INHERITANCE (SportsCar extends Car extends Vehicle):");
        System.out.println("------------------------------------------------");
        SportsCar ferrari = new SportsCar("Ferrari", "488 GTB", 2023, 250000.0,
                2, "Gasoline", false, 205.0, 3.0, true);
        ferrari.displayInfo();
        ferrari.activateTurbo();
        ferrari.raceMode();
        ferrari.openSunroof(); // Inherited from Car
        ferrari.startEngine(); // Inherited from Vehicle
        System.out.println();

        System.out.println("3. HIERARCHICAL INHERITANCE (Motorcycle extends Vehicle):");
        System.out.println("------------------------------------------------");
        Motorcycle harley = new Motorcycle("Harley-Davidson", "Street 750", 2021,
                12000.0, "Cruiser", false, 750);
        harley.displayInfo();
        harley.wheelie();
        harley.addSidecar();
        System.out.println("Motorcycle Depreciation: $" + harley.calculateDepreciation(2024));
        System.out.println();

        System.out.println("4. POLYMORPHISM DEMONSTRATION:");
        System.out.println("------------------------------------------------");
        Vehicle[] vehicles = new Vehicle[3];
        vehicles[0] = sedan;           // Car object
        vehicles[1] = ferrari;         // SportsCar object
        vehicles[2] = harley;          // Motorcycle object

        for (Vehicle vehicle : vehicles) {
            System.out.println("--- Processing " + vehicle.getBrand() + " " + vehicle.getModel() + " ---");
            vehicle.displayInfo();     // Runtime polymorphism - calls appropriate overridden method
            vehicle.startEngine();     // Inherited method
            System.out.println("Depreciation: $" + vehicle.calculateDepreciation(2024));
            System.out.println();
        }

        System.out.println("5. METHOD OVERRIDING COMPARISON:");
        System.out.println("------------------------------------------------");
        System.out.println("Car depreciation calculation: " + sedan.calculateDepreciation(2024));
        System.out.println("Motorcycle depreciation calculation: " + harley.calculateDepreciation(2024));
        System.out.println("Note: Motorcycle uses overridden depreciation calculation!");
        System.out.println("all thanks");
    }
}
