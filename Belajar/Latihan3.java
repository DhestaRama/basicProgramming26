package Belajar;

public class Latihan3 {
    public static int totalTerjual(int[][] data, int idxProduk) {
        int total = 0;
        for (int i = 0; i<data[idxProduk].length; i++) {
            total += data[idxProduk][i];
        }
        return total;
    }
    public static int produkTerlaris(int[][] data) {
        int maxTerjual = 0;
        int idxProdukTerlaris = 0;
        for (int i = 0; i<data.length; i++) {
            int total = totalTerjual(data, i);
            if (total > maxTerjual) {
                maxTerjual = total;
                idxProdukTerlaris = i;
            }
        }
        return idxProdukTerlaris;
    }
    public static void main(String[] args) {
        String[] Produk = {"Buku", "Pensil", "Pulpen"};
        int [][] data = {{10, 12, 8, 15}, {5, 7, 6, 4}, {20, 18, 25, 22}};
        System.out.println(totalTerjual(data, 0));
        System.out.println(totalTerjual(data, 1));
        System.out.println(totalTerjual(data, 2));
    }
}
