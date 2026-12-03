public class PrintNumbersFrom1ToN {
    static void printNum(int n) {
        if (n == 0) {   // base case
            return;
        }
        System.out.print(n + " ");
        printNum(n-1);
    }
    public static void main(String[] args) {
        int n = 5;
        printNum(n);
    }
}
