package Week15;

import java.util.Scanner;

public class NilaiMhs10 {
    static int bacaNilai(Scanner sc, String label) {
        int nilai;
        do {
            System.out.print("Masukkan nilai " + label + " (0-100): ");
            nilai = Integer.parseInt(sc.nextLine().trim());
            if (nilai < 0 || nilai > 100) {
                System.out.println("Nilai tidak valid, ulangi!");
            }
        } while (nilai < 0 || nilai > 100);
        return nilai;
    }
    static double hitungNilaiAkhir(int kuis, int uts, int uas, double rataTugas) {
        return 0.35 * kuis + 0.15 * uts + 0.30 * uas + 0.20 * rataTugas;
    }

    static String tentukanStatus(double na) {
        if (na > 50) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int jumlahMhs = 0;
        int jumlahLulus = 0;
        int jumlahTidakLulus = 0;
        String jawab;

        do {
            System.out.print("\nMasukkan nama mahasiswa: ");
            String nama = sc.nextLine();

            int kuis = bacaNilai(sc, "Kuis");
            int uts = bacaNilai(sc, "UTS");
            int uas = bacaNilai(sc, "UAS");

            int totalTugas = 0;
            for (int i = 1; i <= 5; i++) {
                totalTugas += bacaNilai(sc, "Tugas " + i);
            }
            double rataTugas = totalTugas / 5.0;
            double na = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            String status = tentukanStatus(na);

            System.out.println(nama + " | NA = " + na + " | " + status);

            jumlahMhs++;
            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }

            System.out.print("Tambah mahasiswa? (y/t): ");
            jawab = sc.nextLine().trim();
        } while (jawab.equalsIgnoreCase("y"));
        
        System.out.println("\n=== REKAP ===");
        System.out.println("Jumlah mahasiswa  : " + jumlahMhs);
        System.out.println("Jumlah lulus      : " + jumlahLulus);
        System.out.println("Jumlah tidak lulus: " + jumlahTidakLulus);
        sc.close();
    }
}
