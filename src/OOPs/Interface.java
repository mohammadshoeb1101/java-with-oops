package OOPs;
interface Car{
    void start();
    void accelerate();
    void brake();
}

class FuelCar implements Car{
    @Override
    public void start(){
        System.out.println("Fuel car has started.");
    }
    @Override
    public void accelerate(){

        System.out.println("Fuel car is accelerating.");
    }
    public void brake(){

        System.out.println("Fuel car is stopping.");
    }

}
class ElectricCar implements Car{
    @Override
    public void start(){

        System.out.println("Electric car has started.");
    }
    @Override
    public void accelerate(){

        System.out.println("Electric car is accelerating.");
    }
    public void brake(){

        System.out.println("Electric car is stopping.");
    }

}

public class Interface {
    public static void main(String[] args) {
        Car car = new ElectricCar();
        car.start();
        car.accelerate();
        car.brake();

    }
}
