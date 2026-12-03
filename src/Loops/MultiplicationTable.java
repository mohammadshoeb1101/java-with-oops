package Loops;
import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a number:");
        int number = scanner.nextInt();
        scanner.close();


        System.out.println("Multiplication of"+ number);

        for (int i=1; i<=10; i++){
            System.out.println(number + "*" + i + "=" + (number * i));

        }

    }
}