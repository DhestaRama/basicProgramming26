package Week16;
import java.util.Scanner;

public class Tugas2 {
    public static double hitungDiskon(double harga, int tahapKe, int jmlTahap) {
        if (tahapKe > jmlTahap) {
            return harga;
        } 
        double hargaBaru = harga*0.9;
        System.out.println("Harga setelah tahap ke-" + tahapKe + ": Rp." + hargaBaru);
        return hitungDiskon(hargaBaru, tahapKe + 1, jmlTahap);
    } 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan Harga Barang: Rp.");
        double harga = sc.nextDouble();
        System.out.print("Masukkan Jumlah Tahap: ");
        int jmlTahap = sc.nextInt();

        double hargaAkhir = hitungDiskon(harga, 1, jmlTahap);
        
        System.out.printf("%nHarga akhir: Rp%.2f%n", hargaAkhir);
        sc.close();
    }
}
