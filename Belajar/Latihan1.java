package Belajar;

public class Latihan1 {
    public static int cariIndex(int [] arr, int x) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == x) {
                return i;
            }
        }
        return -1;
    }
    public static int hitungKemunculan(int[] arr, int x) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == x) {
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        int [] angka = {4, 7, 1, 9, 7, 3};
        int index = cariIndex(angka, 8);
        System.out.println(index);
        int kemunculan = hitungKemunculan(angka, 8);
        System.out.println( kemunculan);
    }
}
