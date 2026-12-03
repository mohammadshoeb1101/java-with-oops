public class RecursionExample {
    public static int factorial(int n) {
        // 1. Base Case
        if (n == 0 || n == 1) {
            return 1;
        }

        // 2. Recursive Step
        return n * factorial(n - 1);
    }

    public static void main(String[] args) {
        int result = factorial(5); // Output: 120
        System.out.println(result);
    }
}