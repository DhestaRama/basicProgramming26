package Week14;

import java.util.Scanner;

public class BankSampah10 {
    //Fungsi inputSetoran
    static double[] inputSetoran(int n) {
        Scanner sc = new Scanner(System.in);
        double[] setoran = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Setoran nasabah ke-" + (i + 1) + " (kg): ");
            setoran[i] = sc.nextDouble();
        }
        return setoran;
    }
    //Fungsi tampilSetoran
    static void tampilSetoran(double[] setoran) {
        System.out.println("\n=== Data Setoran ===");
        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah " + (i + 1) + ": " + setoran[i] + " kg");
        }
    }
    //Fungsi totalSetoran
    static double totalSetoran(double[] setoran) {
        double total = 0;
        for (double b : setoran) {
            total += b;
        }
        return total;
    }
    //Fungsi hitungSaldo
    static double hitungSaldo(double berat, double hargaPerKg) {
        return berat * hargaPerKg;
    }
    //Fungsi nasabahTerbanyak
    static int nasabahTerbanyak(double[] setoran) {
        int idxMax = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[idxMax]) {
                idxMax = i;
            }
        }
        return idxMax;
    }

    //Fungsi main
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Jumlah nasabah: ");
        int n = sc.nextInt();
        
        //Memanggil fungsi inputSetoran
        double[] setoran = inputSetoran(n); 
        //Memanggil fungsi tampilSetoran
        tampilSetoran(setoran);   

        //Memanggil fungsi totalSetoran
        System.out.println("\nTotal setoran: " + totalSetoran(setoran) + " kg");

        //Memanggil fungsi hitungSaldo
        System.out.println("\n=== Saldo Nasabah (Rp3.000/kg) ===");
        for (int i = 0; i < setoran.length; i++) {
            double saldo = hitungSaldo(setoran[i], 3000);
            System.out.println("Nasabah " + (i + 1) + ": Rp" + saldo);
        }
        int idx = nasabahTerbanyak(setoran);
        System.out.println("\nSetoran terbanyak: Nasabah " + (idx + 1) + " (" + setoran[idx] + " kg)");
        sc.close();
    }
}
