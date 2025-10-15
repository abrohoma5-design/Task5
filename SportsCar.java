class SportsCar extends Car {

    private double topSpeed;
    private double zeroToSixty;
    private boolean hasTurbo;

    public SportsCar(String brand, String model, int year, double price,
                     int numberOfDoors, String fuelType, boolean hasSunroof,
                     double topSpeed, double zeroToSixty, boolean hasTurbo) {
        super(brand, model, year, price, numberOfDoors, fuelType, hasSunroof);
        this.topSpeed = topSpeed;
        this.zeroToSixty = zeroToSixty;
        this.hasTurbo = hasTurbo;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Top Speed: " + topSpeed + " mph");
        System.out.println("0-60 mph: " + zeroToSixty + " seconds");
        System.out.println("Turbo: " + (hasTurbo ? "Yes" : "No"));
        System.out.println("Vehicle Type: Sports Car");
        System.out.println("owner is ibrahim osman");
    }

    public void activateTurbo() {
        if (hasTurbo) {
            System.out.println(brand + " " + model + " turbo activated!");
        } else {
            System.out.println(brand + " " + model + " doesn't have turbo");
        }
    }

    public void raceMode() {
        System.out.println(brand + " " + model + " race mode engaged!");
    }


    public double getTopSpeed() { return topSpeed; }
    public void setTopSpeed(double topSpeed) { this.topSpeed = topSpeed; }

    public double getZeroToSixty() { return zeroToSixty; }
    public void setZeroToSixty(double zeroToSixty) { this.zeroToSixty = zeroToSixty; }

    public boolean hasTurbo() { return hasTurbo; }
    public void setHasTurbo(boolean hasTurbo) { this.hasTurbo = hasTurbo; }

    public SportsCar(String brand, String model, int year, double price, int numberOfDoors, String fuelType, boolean hasSunroof, double topSpeed) {
        super(brand, model, year, price, numberOfDoors, fuelType, hasSunroof);
        this.topSpeed = topSpeed;
    }
}
