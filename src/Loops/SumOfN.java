package Loops;
import java.util.Scanner;

public class SumOfN {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a number you want to add in sum:");
        int number = scanner.nextInt();


        int sum = 0;

        for (int i=1; i<=number; i++){
            sum+=1;

        }
        System.out.println("Sum of N numbers from 1 to n is:"+sum);
        scanner.close();

    }

}
