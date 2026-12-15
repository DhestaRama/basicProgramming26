package Week12;
import java.util.Scanner;

public class Tugas110 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Masukkan jumlah nilai mahasiswa : ");
		int n = sc.nextInt();
		int[] nilai = new int[n];
		int terendah = 100;
		int tertinggi = 0;
		int totalNilai = 0;

		for (int i=0;i<nilai.length;i++) {
			System.out.print("Masukkan nilai mahasiswa - " + (i + 1) + ": ");
			nilai[i] = sc.nextInt();

			totalNilai += nilai[i];
			if(nilai[i] > tertinggi) tertinggi = nilai[i];
			if(nilai[i] < terendah) terendah = nilai[i];

			if(nilai[i] > 70) {
				System.out.println("LULUS");
			}else{
				System.out.println("TIDAK LULUS");
			}
		}
		double rata = (double) totalNilai / n;
		System.out.println ("===========================");
		System.out.println("Rata-rata nilai	: " + rata);
		System.out.println("Nilai tertinggi	: " + tertinggi);
		System.out.println("Nilai terendah	: " + terendah);
	}
}