package Loops;

public class SerachElementsFromArray {
    public static void main(String[] args) {
        String[] cars = {"Volvo", "BMW","Suzuki","Range Rover","Audi"};
        System.out.println(cars[0]);
        System.out.println(cars[1]);
        System.out.println(cars[2]);
        System.out.println(cars[3]);
        System.out.println(cars[4]);
        System.out.println(cars.length);
        System.out.println(cars.length-1);
        cars[1] = "Defender";
        System.out.println("Before:"+cars[1]);
        System.out.println(cars[1]);


    }
}
