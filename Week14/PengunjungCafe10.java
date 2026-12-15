package Week14;

public class PengunjungCafe10 {
    static void daftarPengunjung(int noMeja, String... namaPengunjung) {
        System.out.println("Daftar Nama Pengunjung:");
        System.out.println("No Meja: " + noMeja);
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }
    static int hitungTotalBelanja(int... harga) {
        int total = 0;
        for (int h : harga) {
            total += h;
        }
        return total;
    }

    static void main(String[] args) {
        daftarPengunjung(1, "Ali", "Budi", "Citra");
        daftarPengunjung(2, "Andi");
        daftarPengunjung(3, "Doni", "Eti", "Fahmi", "Galih");

        String[] tamu = {"Ali","Budi","Citra"};
        daftarPengunjung(4, tamu);
        
        System.out.println(hitungTotalBelanja(15000));                            
        System.out.println(hitungTotalBelanja(15000, 20000, 22000));        
        System.out.println(hitungTotalBelanja(15000, 20000, 22000, 12000, 10000)); 
    }
}
