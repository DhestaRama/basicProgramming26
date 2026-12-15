package Week12;
import java.util.Scanner;

public class tugas210 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] menu = {"Nasi Goreng", "Mie Goreng", "Roti Bakar", "Kentang Goreng", "Teh Tarik", "Cappucino", "Chocolate Ice"};
        int[] harga = {15000, 13000, 10000, 12000, 8000, 18000, 20000};

        System.out.println("=== DAFTAR MENU ===");
        for (int i = 0; i < menu.length; i++) {
            System.out.println((i + 1) + ". " + menu[i] + " - Rp " + harga[i]);
        }

        System.out.print("\nMasukkan nama menu yang dicari: ");
        String cari = sc.nextLine();
        boolean ditemukan = false;

        for (int i = 0; i < menu.length; i++) {
            if (menu[i].equalsIgnoreCase(cari)) {
                System.out.println("Menu tersedia, harganya Rp " + harga[i]);
                ditemukan = true;
                break;
            }
        }
        if (!ditemukan) {
            System.out.println("Maaf, menu " + cari + " tidak tersedia.");
        }

        System.out.print("\nMasukkan jumlah item yang ingin dipesan: ");
        int jumlah = sc.nextInt();
        sc.nextLine();   // membersihkan sisa enter setelah nextInt

        String[] pesanan = new String[jumlah];   
        int[] hargaPesanan = new int[jumlah];
        int total = 0;

        for (int i = 0; i < jumlah; i++) {
            int posisi = -1;  

            while (posisi == -1) {
                System.out.print("Item ke-" + (i + 1) + ": ");
                String nama = sc.nextLine();

                for (int j = 0; j < menu.length; j++) {
                    if (menu[j].equalsIgnoreCase(nama)) {
                        posisi = j;
                        break;
                    }
                }

                if (posisi == -1) {
                    System.out.println("Menu tidak tersedia, coba lagi.");
                }
            }

            pesanan[i] = menu[posisi];
            hargaPesanan[i] = harga[posisi];
            total = total + harga[posisi];
        }

        System.out.println("\n=== DAFTAR PESANAN ===");
        for (int i = 0; i < jumlah; i++) {
            System.out.println((i + 1) + ". " + pesanan[i] + "\tRp " + hargaPesanan[i]);
        }
        System.out.println("----------------------");
        System.out.println("Total biaya: Rp " + total);

        sc.close();
    }
}