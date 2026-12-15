package Week12;
import java.util.Arrays;
import java.util.Scanner;

public class SearchNilai10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] nilai = {78, 65, 90, 55, 88, 72};
        boolean ditemukan = false;

        System.out.print("Masukkan nilai yang dicari: ");
        int key = sc.nextInt();

        for (int i = 0; i < nilai.length; i++) {
            if (nilai[i] == key) {
                System.out.println("Nilai " + key + " ditemukan pada indeks ke-" + i);
                ditemukan = true;
                break;
            }
        }

        if (!ditemukan) {
            System.out.println("Nilai yang dicari tidak ditemukan.");
            System.out.println("Nilai " + key + " tidak ada di dalam array.");
            System.out.println("Jumlah elemen yang diperiksa : " + nilai.length);
            System.out.println("Isi array                    : " + Arrays.toString(nilai));
        }
        sc.close();
    }
}