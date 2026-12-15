package Week15;

import java.util.Scanner;

public class Internet10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] hasilUji = new double[5];
        int jmlGagal = 0;

        for (int i = 0; i < 5; i++) {
            System.out.print("Tes ke-" + (i + 1) + " (Mbps): ");
            hasilUji[i] = sc.nextDouble();
            if (hasilUji[i] < 10) {
                jmlGagal++;
            }
        }
        System.out.println("Jumlah tes gagal: " + jmlGagal);
        double rerata = hitungRerata(hasilUji, jmlGagal);
        System.err.println("Rata-rata: " + rerata);
        String status = menentukanStatus(rerata);
        System.out.println("Status: " + status);
    }
    public static String menentukanStatus(double rerata) {
        String status = "";
        if (rerata < 20) {
            status = "Tidak layak";
        } else {
            status = "Layak";
        }
        return status;
    }

    public static double hitungRerata(double[] hasilUji, int jmlGagal) {
        double total = 0;
        int jmlBerhasil = hasilUji.length - jmlGagal;
        for (double nilai : hasilUji) {
            total += nilai;
        }
        
        if (jmlBerhasil == 0) {
            return 0;
        }
        return total / jmlBerhasil;
    }
}
