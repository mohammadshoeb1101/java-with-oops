public class PrintNumbersFrom10To1 {
    static void printNumbs(int n) {
        if (n < 1) {
            return;
        }

        System.out.println(n);


        printNumbs(n - 1);
    }

    public static void main(String[] args) {
        printNumbs(10);
    }
}