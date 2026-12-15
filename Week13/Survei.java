package Week13;
import java.util.concurrent.ThreadLocalRandom;
import java.util.Arrays;

public class Survei {
    public static void main(String[] args) {
        final int JUMLAH_RESPONDEN = 10;
        final int JUMLAH_PERTANYAAN = 6;
        int [][] data = new int [JUMLAH_RESPONDEN][JUMLAH_PERTANYAAN];
        
        for( int i = 0; i < JUMLAH_RESPONDEN; i++){
            System.out.println("Responden ke-" + (i+1));
            for(int j = 0; j < JUMLAH_PERTANYAAN; j++){
                data[i][j] = ThreadLocalRandom.current().nextInt(1, 6);
                System.out.print(data[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println(Arrays.deepToString(data));

        for( int i = 0; i < JUMLAH_RESPONDEN; i++){
            int totalResponden = 0;
            for(int j = 0; j < JUMLAH_PERTANYAAN; j++){
                totalResponden += data[i][j];
            }
            double rataRataResponden = (double) totalResponden / JUMLAH_PERTANYAAN;
            System.out.println("Rata-rata jawaban responden ke-" + (i+1) + ": " + rataRataResponden);
            System.out.println();
        }
        System.out.println();

        for( int i = 0; i < JUMLAH_PERTANYAAN; i++){
            int totalPerPertanyaan = 0;
            for(int j = 0; j < JUMLAH_RESPONDEN; j++){
                totalPerPertanyaan += data[j][i];
            }
            double rataRataPertanyaan = (double) totalPerPertanyaan / JUMLAH_RESPONDEN;
            System.out.println("Rata-rata jawaban pertanyaan ke-" + (i+1) + ": " + rataRataPertanyaan);
            System.out.println();
        }
        System.out.println();
    }          
}
