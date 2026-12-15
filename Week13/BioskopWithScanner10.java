package Week13;

import java.util.Scanner;

public class BioskopWithScanner10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int menu, baris, kolom;
        String nama;
        String[][] penonton = new String[4][2];
        boolean jalan = true;

        while (jalan) {
            System.out.println("\nMenu\tFungsi");
            System.out.println("1\tInput data penonton");
            System.out.println("2\tTampilkan daftar penonton");
            System.out.println("3\tExit");
            System.out.print("Pilih menu: ");
            menu = sc.nextInt();
            sc.nextLine();

            switch (menu) {
                case 1:
                    System.out.print("Masukkan nama: ");
                    nama = sc.nextLine();

                    boolean berhasil = false;
                    while (!berhasil) {
                        System.out.print("Masukkan baris: ");
                        baris = sc.nextInt();
                        System.out.print("Masukkan kolom: ");
                        kolom = sc.nextInt();
                        sc.nextLine();

                        if (baris < 1 || baris > penonton.length) {
                            System.out.println("Baris tidak tersedia! Pilih baris 1 sampai " + penonton.length);
                        } else if (kolom < 1 || kolom > penonton[baris - 1].length) {
                            System.out.println("Kolom tidak tersedia! Pilih kolom 1 sampai " + penonton[baris - 1].length);
                        }
                        else if (penonton[baris - 1][kolom - 1] != null) {
                            System.out.println("Kursi sudah terisi oleh " + penonton[baris - 1][kolom - 1] + "! Pilih kursi lain.");
                        } else {
                            penonton[baris - 1][kolom - 1] = nama;
                            System.out.println("Data penonton berhasil disimpan.");
                            berhasil = true;
                        }
                    }
                    break;

                case 2:
                    System.out.println("\nDaftar penonton:");
                    for (int i = 0; i < penonton.length; i++) {
                        for (int j = 0; j < penonton[i].length; j++) {
                            if (penonton[i][j] == null) {
                                System.out.print("***\t");
                            } else {
                                System.out.print(penonton[i][j] + "\t");
                            }
                        }
                        System.out.println();
                    }
                    break;

                case 3:
                    System.out.println("Terima kasih.");
                    jalan = false;
                    break;

                default:
                    System.out.println("Menu tidak valid!");
            }
        }
        sc.close();
    }
}