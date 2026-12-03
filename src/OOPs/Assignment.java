/*package OOPs;
public class Assignment {
    public static void main(String[] args) {
        ChairsManager c1 = new ChairsManager();
        c1.assign("Shoeb");
        System.out.println(c1.available());
        System.out.println(c2.available());
        System.out.println(c3.available());


        c1.available();
        c2.available();

        c1.printChairs();
    }
}

class ChairsManager {
    String[] chairs = new String[100];

    void assign(String name) {
        for (int i = 0; i < chairs.length; i++) {
            if (chairs[i] == null) {
                chairs[i] = name;
                break;
            }
        }
    }

    int available() {
        int count = 0;
        for (int i = 0; i < chairs.length; i++) {
            if (chairs[i] == null) {
                count++;
            }


        }
        return count;
    }


    void printChairs() {
        for (int i = 0; i < chairs.length; i++) {
            if (chairs[i] != null) {
                System.out.println(chairs[i]);
            }
        }
    }
}*/















