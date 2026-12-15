package Week16;

public class Faktorial {
    public static void main(String[] args) {
        System.out.println(faktorialRekrusif(5));
    }
     
    static int faktorialRekrusif(int n) {
        if (n == 0) {
            return 1;
        } else {
            return n * faktorialRekrusif(n - 1);
        }
    }
}
    