package vehicles;

public class ElectricCar extends Vehicle {
    private final double distanceTravelled;
    private final double batteryConsumed;

    public ElectricCar(String vehicleNumber, String brand, String fuelType,double distanceTravelled, double batteryConsumed) {
        super(vehicleNumber, brand, fuelType);
        this.distanceTravelled = distanceTravelled;
        this.batteryConsumed = batteryConsumed;
    }

    @Override
    public void start() {
        System.out.println(getBrand() + " " + getVehicleNumber() + " Electric Car is started.");
    }

    @Override
    public void stop() {
        System.out.println(getBrand() + " " + getVehicleNumber() + " Electric Car is stopped.");
    }

    @Override
    public double calculateMileage() {
        if (batteryConsumed <= 0) {
            return 0.0;
        }
        return distanceTravelled / batteryConsumed;
    }

    @Override
    public void displayVehicleDetails() {
        super.displayVehicleDetails();
        System.out.println("Distance:         " + distanceTravelled);
        System.out.println("Battery Consumed: " + batteryConsumed);
        System.out.println("Efficiency:       " + calculateMileage());
    }
}