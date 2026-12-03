package vehicles;



abstract class Vehicle {
    private final String vehicleNumber;
    private final String brand;
    private final String fuelType;

    protected Vehicle(String vehicleNumber, String brand, String fuelType) {
        this.vehicleNumber = vehicleNumber;
        this.brand = brand;
        this.fuelType = fuelType;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public String getBrand() {
        return brand;
    }

    public String getFuelType() {
        return fuelType;
    }

    public abstract void start();

    public abstract void stop();

    public abstract double calculateMileage();

    public void displayVehicleDetails() {
        System.out.println("Display Vehicle Details:");
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Brand:          " + brand);
        System.out.println("Fuel Type:      " + fuelType);
    }
}