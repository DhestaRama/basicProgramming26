package Week12;
import java.util.Arrays;
import java.util.Scanner;

public class ArrayBilangan10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int [] bil = new int[4];

        bil[0] = 5;
        bil[1] = 13;
        bil[2] = -7;
        bil[3] = 17;

        for (int i = 0; i < bil.length; i++) {
            System.out.println("bil[" + i + "] = " + bil[i]);
        }
        for (int nilai : bil) {
            System.out.println(nilai);
        }
        System.out.println(Arrays.toString(bil));
    }
}
