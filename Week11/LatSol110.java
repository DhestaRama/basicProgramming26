package Week11;

import java.util.Scanner;

public class LatSol110 {   
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("Masukkan Jumlah Mahasiswa");
        int jumlahMahasiswa = sc.nextInt();

        int Total = 0, max = 0, min = 100, lulus = 0;

        for (int i=1; i <= jumlahMahasiswa; i++) {
            int nilai;
            do {
                System.out.println("Masukkan Nilai Mahasiswa ke-" + (i) + " (0-100):");
                nilai = sc.nextInt();
                if (nilai < 0 || nilai > 100){
                    System.out.println("Nilai tidak valid. Masukkan nilai antara 0 dan 100.");
                }
            } while (nilai < 0 || nilai > 100); 
        
            Total += nilai;
            if (nilai > max) {
                max = nilai;
            }
            if (nilai < min) {
                min = nilai;
            }
            if (nilai >= 60) {
                lulus++;
            }
        }
        double rataRata = (double) Total / jumlahMahasiswa;
        System.out.println("Rata-rata Nilai: " + rataRata);
        System.out.println("Total Nilai: " + Total);
        System.out.println("Nilai Tertinggi: " + max);
        System.out.println("Nilai Terendah: " + min);
        System.out.println("Jumlah Mahasiswa Lulus: " + lulus);
    }
}