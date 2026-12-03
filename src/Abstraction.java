public class Abstraction {
    public static void main(String[] args) {
        Car c = new ElectricCar();
        c.accelerate();
        c.brake();
        Car c2 = new FuelCar();
        c2.accelerate();
        c2.brake();


    }
}
abstract class Car{                       // Parent Class
    String brand;
    abstract void accelerate();
    abstract void brake();
}

class FuelCar extends Car{                 // Child Class
    String brand;
    void accelerate(){
        System.out.println(" Fuel Car: Car is accelerating.");
    }
    void brake(){
        System.out.println("Fuel Car: Car is stoping.");
    }
}

class ElectricCar extends Car{                  // Child Class
    void accelerate(){
        System.out.println("Electric Car: Car is accelerating.");
    }
    void brake(){
        System.out.println("Electric Car: Car is stoping.");
    }
}
