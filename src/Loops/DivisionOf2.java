package Loops;
import java.util.Scanner;

public class DivisionOf2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a number:");
        double number = scanner.nextInt();
        scanner.close();

        for (int i=1;i<=10;i++){
            System.out.println(number + "/" + i + "=" + (number%i));

        }

    }
}
