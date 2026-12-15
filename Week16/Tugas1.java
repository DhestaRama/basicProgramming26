package Week16;
import java.util.Scanner;

public class Tugas1 {
    static int jumlahGenapRekursif(int n) {
        if (n == 0) {
            return 0;
        } else {
            return 2 * n + jumlahGenapRekursif(n - 1);
        }
    }

    static void cetakDeretRekursif(int n) {
        if (n == 1) {
            System.out.print(2);
        } else {
            cetakDeretRekursif(n - 1);
            System.out.print(" + " + 2 * n);
        }
    }

    static int jumlahGenapIteratif(int n) {
        int total = 0;
        for (int i = 1; i <= n; i++) {
            total = total + 2 * i;
        }
        return total;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan N: ");
        int n = sc.nextInt();

        System.out.println();
        System.out.println("Rekursif:");
        cetakDeretRekursif(n);
        System.out.println(" = " + jumlahGenapRekursif(n));

        System.out.println();
        System.out.println("Iteratif:");
        for (int i = 1; i <= n; i++) {
            System.out.print(2 * i);
            if (i < n) {
                System.out.print(" + ");
            }
        }
        System.out.println(" = " + jumlahGenapIteratif(n));

        sc.close();
    }
}