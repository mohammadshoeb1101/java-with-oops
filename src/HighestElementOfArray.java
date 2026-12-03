public class HighestElementOfArray {
    public static void main(String[] args) {
        int[] num = {10,20,30,40,50,60,70,80};
        int high = num[0];
        for (int i = 0; i < num.length; i++){
            if (num[i] > high){
                high = num[i];

            }
        }
        System.out.println(high);

    }
}
