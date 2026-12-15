package Week14;

import java.util.Scanner;

public class Tugas310 {
    static void input(Scanner sc, int[][] data, String[] layanan, int[] tarif) {
        for (int i = 0; i < data.length; i++) {
            System.out.println("\nLayanan ke-" + (i + 1));
            System.out.print("Nama layanan : ");
            layanan[i] = sc.nextLine();
            System.out.print("Harga per kg : ");
            tarif[i] = Integer.parseInt(sc.nextLine().trim());
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("Berat cucian Hari ke-" + (j + 1) + " (kg): ");
                data[i][j] = Integer.parseInt(sc.nextLine().trim());
            }
        }
    }

    static void print(int[][] x, String[] l, int[] t) {
        for (int i = 0; i < x.length; i++) {
            System.out.print(l[i] + " (Rp." + t[i] + ") : ");
            for (int j = 0; j < x[i].length; j++) {
                System.out.print(x[i][j] + " ");
            }
            System.out.println();
        }
    }

    static int totalPerlayanan(int[][] x, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < x[idxLayanan].length; j++) {
            total += x[idxLayanan][j];
        }
        return total;
    }

    static void layananTertinggi(int[][] data, String[] layanan) {
        int idxTertinggi = 0;
        int totalTertinggi = totalPerlayanan(data, 0);

        for (int i = 1; i < data.length; i++) {
            int total = totalPerlayanan(data, i);
            if (total > totalTertinggi) {
                totalTertinggi = total;
                idxTertinggi = i;
            }
        }

        System.out.println(
                "Layanan dengan total cucian tertinggi: " + layanan[idxTertinggi] + " (" + totalTertinggi + " kg)");
    }

    static int hariTersibuk(int[][] data) {
        int idxTersibuk = 0;
        int totalTerbesar = 0;
        for (int j = 0; j < data[0].length; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }
            if (totalHari > totalTerbesar) {
                totalTerbesar = totalHari;
                idxTersibuk = j;
            }
        }
        return idxTersibuk;
    }

    static void pendapatan(int[][] data, String[] layanan, int[] tarif) {
        int totalPendapatan = 0;
        for (int i = 0; i < data.length; i++) {
            int pendapatanLayanan = totalPerlayanan(data, i) * tarif[i];
            System.out.println("Pendapatan " + layanan[i] + ": Rp" + pendapatanLayanan);
            totalPendapatan += pendapatanLayanan;
        }
        System.out.println("Total pendapatan: Rp" + totalPendapatan);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Jumlah layanan: ");
        int jumlahLayanan = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Jumlah hari   : ");
        int jumlahHari = Integer.parseInt(sc.nextLine().trim());
        // data-data yang diperlukan
        int[][] data = new int[jumlahLayanan][jumlahHari];
        String[] layanan = new String[jumlahLayanan];
        int[] tarif = new int[jumlahLayanan];
        String[] hari = new String[jumlahHari];
        for (int j = 0; j < jumlahHari; j++) {
            hari[j] = "Hari ke-" + (j + 1);
        }

        // memanggil fungsi
        input(sc, data, layanan, tarif);

        print(data, layanan, tarif);

        for (int i = 0; i < data.length; i++) {
            System.out.println("Total " + layanan[i] + ": " + totalPerlayanan(data, i) + " kg");
        }

        layananTertinggi(data, layanan);
        int idxHari = hariTersibuk(data);
        System.out.println("Hari tersibuk: " + hari[idxHari]);

        System.out.println();
        pendapatan(data, layanan, tarif);
    }
}
