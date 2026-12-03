public class RecursionExample2 {
    public static int factorial(int n){
        // Base Case
        if (n == 0 || n == 1) {
            return n;
        }
        // Recursive Step:
        return n * factorial(n-1);

    }
    public static void main(String[] args) {
        int result = factorial(3);
        System.out.println(result);
    }
}
