package Week11;
import java.util.Scanner;
//Nama: Dhesta Ramadhani Pramana
//NIM: 264107020215
//Kelas: TI-1D
//No Absen: 10

public class Quis210 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //Nama dan Absen
        String Nama = "Dhesta Ramadhani Pramana";
        int noAbsen = 10;       //no absen
        int k = noAbsen % 5;    //kode personal
        System.out.println("Nama: " + Nama);
        System.out.println("Kode Personal: " + k);

        //Soal
        //masukkan jumlah kamar
        System.out.print("Masukkan Jumlah Kamar:");
        int jumlahKamar = sc.nextInt();

        int rerata = 0, meteranRusak = 0;
        int kamarTertinggi = 0;
        int totalKwhTertinggi = 0;
        
        //outer loop untuk kamar
        for (int i = 1; i <= jumlahKamar; i++) {
            double totalperKamar = 0;
            System.out.print("Kamar " + i);
            System.out.println("");
            //inner loop untuk hari
            for (int j = 1; j <= 5; j++) {
                System.out.print("Hari " + j + " (kWh): ");
                int konsumsi = sc.nextInt();
                int hari = j;
                if (konsumsi < 0) {
                    System.out.println("Meteran rusak");
                    System.out.println("hari ke-" + hari);
                    meteranRusak++;
                    System.out.println("");
                    break;
                }
                totalperKamar += konsumsi;
            }
            //menghitung rerata per kamar
            rerata = (int) (totalperKamar / 5);
            String status;
            if (rerata > 5 + k) {
                status = "Boros";
            } else {
                status = "Hemat";
            }
            //menampilkan total per kamar
            System.out.println("Total: " + totalperKamar  + " | " + status);
            //menentukan kamar paling boros
            if (totalperKamar > kamarTertinggi) {
                kamarTertinggi = i;
            }
            //menghitung total kWh tertinggi
            if (totalperKamar > totalKwhTertinggi) {
                totalKwhTertinggi = (int) totalperKamar;
            }
        }
        //menampilkan hasil akhir
        System.out.println("===============================");
        System.out.println("Kamar Paling Boros: " + kamarTertinggi);
        System.out.println("Total kWh Tertinggi: " + totalKwhTertinggi);
        System.out.println("Jumlah meteran rusak: " + meteranRusak);

        sc.close();
    }
}
   