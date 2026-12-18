package Belajar;

public class Latihan2 {
    public static void main(String[] args) {
        int [][] mats = {{1, 2, 3}, {4,5,6}, {7,8,9}};
        System.out.println("Matriks : ");
        for (int i = 0; i <mats.length; i++) {
            System.out.println();
            for (int j = 0; j<mats[i].length; j++) {
                System.out.print(mats[i][j]);
            }
        }
        System.out.println("Matriks Perubahan: ");
        for (int i = 0; i <mats.length; i++) {
            System.out.println();
            for (int j = 0; j<mats[i].length; j++) {
                System.out.print( mats[j][i] + " ");
            }
        }
        int nilaiMax = mats[0][0];
        for (int i = 0; i < mats.length; i++) {
            for (int j = 0; j < mats.length; j++) {
                if (mats[i][j] > nilaiMax) {
                    nilaiMax  = mats[i][j];
                }
            }
        }
        System.out.println("\n Nilai Maksimum : " + nilaiMax);
    }
}
