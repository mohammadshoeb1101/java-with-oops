package vehicles;

public class Bike extends Vehicle {
    private final double distanceTravelled;
    private final double fuelConsumed;

    public Bike(String vehicleNumber, String brand, String fuelType,
                double distanceTravelled, double fuelConsumed) {
        super(vehicleNumber, brand, fuelType);
        this.distanceTravelled = distanceTravelled;
        this.fuelConsumed = fuelConsumed;
    }

    @Override
    public void start() {
        System.out.println(getBrand() + " " + getVehicleNumber() + " Bike is started.");
    }

    @Override
    public void stop() {
        System.out.println(getBrand() + " " + getVehicleNumber() + " Bike is stopped.");
    }

    @Override
    public double calculateMileage() {
        if (fuelConsumed <= 0) {
            return 0.0;
        }
        return distanceTravelled / fuelConsumed;
    }

    @Override
    public void displayVehicleDetails() {
        super.displayVehicleDetails();
        System.out.println("Distance:       " + distanceTravelled);
        System.out.println("Fuel Consumed:  " + fuelConsumed);
        System.out.println("Mileage:        " + calculateMileage());
    }
}