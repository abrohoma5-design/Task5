class Motorcycle extends Vehicle {

    private String motorcycleType;
    private boolean hasSidecar;
    private int engineCapacity;

    public Motorcycle(String brand, String model, int year, double price,
                      String motorcycleType, boolean hasSidecar, int engineCapacity) {
        super(brand, model, year, price);
        this.motorcycleType = motorcycleType;
        this.hasSidecar = hasSidecar;
        this.engineCapacity = engineCapacity;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Motorcycle Type: " + motorcycleType);
        System.out.println("Sidecar: " + (hasSidecar ? "Yes" : "No"));
        System.out.println("Engine Capacity: " + engineCapacity + "cc");
        System.out.println("Vehicle Type: Motorcycle");
    }

    @Override
    public double calculateDepreciation(int currentYear) {
        int age = currentYear - year;
        // Motorcycles depreciate faster - 15% per year
        return price * (0.15 * age);
    }




    public void wheelie() {
        System.out.println(brand + " " + model + " is doing a wheelie!");
    }

    public void addSidecar() {
        if (!hasSidecar) {
            hasSidecar = true;
            System.out.println("Sidecar added to " + brand + " " + model);
        } else {
            System.out.println(brand + " " + model + " already has a sidecar");
        }
    }

    public String getMotorcycleType() { return motorcycleType; }
    public void setMotorcycleType(String motorcycleType) { this.motorcycleType = motorcycleType; }

    public boolean hasSidecar() { return hasSidecar; }
    public void setHasSidecar(boolean hasSidecar) { this.hasSidecar = hasSidecar; }

    public int getEngineCapacity() { return engineCapacity; }
    public void setEngineCapacity(int engineCapacity) { this.engineCapacity = engineCapacity; }

    public boolean isHasSidecar() {
        return hasSidecar;
    }

    public Motorcycle() {
        super();
    }
}