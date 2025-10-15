import javax.xml.namespace.QName;

class Car extends Vehicle {

    private int numberOfDoors;
    private String fuelType;
    private boolean hasSunroof;
    private String name;

    public Car(String brand, String model, int year, double price,
               int numberOfDoors, String fuelType, boolean hasSunroof) {
        super(brand, model, year, price); // Call parent constructor
        this.numberOfDoors = numberOfDoors;
        this.fuelType = fuelType;
        this.hasSunroof = hasSunroof;
        this.name = name;
    }

    @Override
    public void displayInfo() {
        super.displayInfo(); // Call parent method
        System.out.println("Number of Doors: " + numberOfDoors);
        System.out.println("Fuel Type: " + fuelType);
        System.out.println("Sunroof: " + (hasSunroof ? "Yes" : "No"));
        System.out.println("Vehicle Type: Car");
    }

    public void openSunroof() {
        if (hasSunroof) {
            System.out.println(brand + " " + model + " sunroof opened");
        } else {
            System.out.println(brand + " " + model + " doesn't have a sunroof");
        }
    }

    public int getNumberOfDoors() { return numberOfDoors; }
    public void setNumberOfDoors(int numberOfDoors) { this.numberOfDoors = numberOfDoors; }

    public String getFuelType() { return fuelType; }
    public void setFuelType(String fuelType) { this.fuelType = fuelType; }

    public boolean hasSunroof() { return hasSunroof; }
    public void setHasSunroof(boolean hasSunroof) { this.hasSunroof = hasSunroof; }

