

public class PrintNumbersRecursion {
    static void printNum(int n) {
        if (n < 1) {    // Base Case
            return;
        }
        System.out.print(n + " ");
        printNum(n - 1);   // Recursive Call
    }

        public static void main(String[] args){
        printNum(5);


    }
}
