package Week14;

import java.util.Scanner;

public class Kafe10 {
    public static void Menu(String customerName, boolean isMember, int jamKunjung) {
        System.out.println("Selamat datang, " + customerName + "!");
        if (isMember) {
            System.out.println("Anda adalah member, nikmati 10% diskon setiap pembelian!");
        }
        if (jamKunjung >= 14 && jamKunjung <= 16) {
            System.out.println("Happy Hour! Diskon 20% untuk semua menu minuman!");
        }

        System.out.println("===== MENU RESTAURANT CAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("================================");
        System.out.println("Silahkan pilih menu yang ingin dipesan");
    }

    public static int hitungTotalHarga10(int[] pilihanMenu, int[] banyakItem) {
        int[] hargaItem = { 15000, 20000, 22000, 12000, 10000, 18000 };
        int total = 0;

        for (int i = 0; i < pilihanMenu.length; i++) {
            int menu = pilihanMenu[i];

            if (menu < 1 || menu > 6) {
                System.out.println("Menu tidak tersedia");
                continue; // lewati menu yang tidak valid
            }

            total += hargaItem[menu - 1] * banyakItem[i];
        }
        return total;
    }

    public static int hitungDiskon(int total, String kodePromo, boolean isMember) {
        int persen = 0;
        if (kodePromo.equals("DISKON50")) {
            persen = 50;
        } else if (kodePromo.equals("DISKON30")) {
            persen = 30;
        } else {
            System.out.println("Kode promo invalid");
        }
        if (isMember) {
            persen += 10;
        }
        return total * persen / 100;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan nama customer: ");
        String customerName = sc.nextLine();

        System.out.print("Apakah customer adalah member? (y/n): ");
        boolean isMember = sc.next().equalsIgnoreCase("y");
        System.out.print("Masukkan jam kunjungan (1-24): ");
        int jamKunjung = sc.nextInt();
        Menu(customerName, isMember, jamKunjung);

        System.out.print("\nJumlah jenis menu yang dipesan: ");
        int n = sc.nextInt();

        int[] pilihanMenu = new int[n];
        int[] banyakItem = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Nomor menu ke-" + (i + 1) + ": ");
            pilihanMenu[i] = sc.nextInt();
            System.out.print("Jumlah item: ");
            banyakItem[i] = sc.nextInt();
        }

        int totalBayar = hitungTotalHarga10(pilihanMenu, banyakItem);
        System.out.print("Masukkan kode promo (DISKON50/DISKON30): ");
        String kode = sc.next();
        int diskon = hitungDiskon(totalBayar, kode, isMember);
        System.out.println("Total harga : Rp" + totalBayar);
        System.out.println("Diskon      : Rp" + diskon);
        System.out.println("Total bayar : Rp" + (totalBayar - diskon));
        sc.close();
    }
    
}