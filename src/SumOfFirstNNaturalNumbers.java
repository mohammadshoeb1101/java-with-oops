public class SumOfFirstNNaturalNumbers {
    public static int sumOfN(int n) {
        int sum = 0;
        if (n == 0) {
            return 0;
        }

        return n + sumOfN(n - 1);

    }

    public static void main(String[] args) {
        sumOfN(4);

    }
}










