public class Recursion {
    static void countToZero(int n){
        if (n<0){
            return;
        }
        System.out.println(n);

        countToZero(n-1);
    }
    public static void main(String[] args) {
        countToZero(3);


    }
}
