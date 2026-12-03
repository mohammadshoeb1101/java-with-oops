public class FindingElement {
    public static void main(String[] args) {
        int[] num = {1,2,3,4,5,6,7,8,9,10};
        int find = 5;
        for (int i = 0; i < num.length; i++){
            if (num[i] == find){
                System.out.println(i);
            }

        }


    }
}
