package Week14;
import java.util.Scanner;

public class HitungBalok10 {
    static int hitungLuas (int pjg, int lb){
        int Luas = pjg * lb;
        return Luas;
    } 
    static int hitungVol (int tinggi, int a, int b){
        int volume = hitungLuas(a, b)*tinggi;
        return volume;
    }
    static int hitungLuasPermukaanBalok(int p, int l, int t) {
        int hasil = 2 * (hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(l, t));
        return hasil;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int p, l, t, L, vol;

        System.out.println("Masukkan panjang:");
        p = input.nextInt();

        System.out.println("Masukkan Lebar");
        l = input.nextInt();

        System.out.println("Masukkan tinggi");
        t = input.nextInt();

        L = hitungLuas(p, l);
        System.out.println("Luas Persegi Panjang adalah " + L);

        vol = hitungVol(t, p, l);
        System.out.println("Volume balok adalah " + vol);

        System.out.println("Balok 1: LP=" + hitungLuasPermukaanBalok(4, 3, 5) + ", V=" + hitungVol(5, 4, 3));
        System.out.println("Balok 2: LP=" + hitungLuasPermukaanBalok(6, 2, 4) + ", V=" + hitungVol(4, 6, 2));
        System.out.println("Balok 3: LP=" + hitungLuasPermukaanBalok(7, 5, 3) + ", V=" + hitungVol(3, 7, 5));
        input.close();
    }
}
