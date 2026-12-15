# JOBSHEET 12 - Fungsi

**Identitas Mahasiswa:**

- **Nama:** Dhesta Ramadhani Pramana
- **NIM:** 264107020215
- **Kelas / No. Presensi:** TI-1D / 10
---

## 1. TUJUAN PRAKTIKUM
1. Mahasiswa memahami konsep fungsi rekursif
2. Mahasiswa mampu mengimplementasikan fungsi rekursif dalam kode program
      
---
## 2. PRAKTIKUM
### 2.1 Percobaan 1: Fungsi Faktorial secara Rekursif dan Iteratif
#### 2.1.1 Kode Program
[Percobaan1.java](./Rekursif/Percobaan1.java)
#### 2.1.2 Output
![Hasil](./Rekursif/Screenshot%202026-12-09%20160543.png)
#### 2.1.3 Pertanyaan
1. Apa yang dimaksud dengan fungsi rekursif? Tunjukkan bagian Base Case dan Recursion
Call pada fungsi faktorialRekursif() serta jelaskan kegunaan masing-masing.  
**Jawab:** Fungsi rekursif adalah fungsi yang memanggil dirinya sendiri untuk menyelesaikan masalah, dengan cara memecah masalah menjadi versi yang lebih kecil sampai mencapai kasus yang paling sederhana.  
- Base Case:	if (n == 0) { return 1; }, untuk kondisi berhenti. Mengembalikan nilai langsung tanpa memanggil diri sendiri, sehingga rekursi tidak berjalan selamanya.  
- Recursion Call:	return n * faktorialRekursif(n - 1);	untuk memanggil fungsi yang sama dengan masalah lebih kecil (n turun 1), sehingga bergerak mendekati base case.  
2. Jalankan program dengan nilai n = 0, 1, dan 5. Bandingkan hasil dari fungsi faktorialRekursif() dan faktorialIteratif(). Jelaskan perbedaan alur eksekusi kedua fungsi tersebut.  
**Jawab:**  

|n	| faktorialRekursif |	faktorialIteratif|   
|---|-------------------|--------------------|    
|0	|   1	            |       1            |  
|1	|   1	            |       1            |  
|5	|   120	            |       120          |  

Hasilnya sama, tetapi alurnya berbeda. Rekursif memanggil dirinya terus sampai base case, lalu mengembalikan hasil sambil mengalikan, dan tiap pemanggilan memakai satu stack frame. Iteratif memakai satu perulangan for yang mengalikan faktor dengan i dari n sampai 1, jadi hanya memakai beberapa variabel dan lebih hemat memori.  

3. Tanpa menjalankan program, jabarkan trace fase ekspansi dan fase substitusi dari pemanggilan faktorialRekursif(4). Kemudian jalankan program untuk memeriksa hasilnya.  
**Jawab:**  
Fase ekspansi:  
faktorialRekursif(4) = 4 * faktorialRekursif(3)     
faktorialRekursif(3) = 3 * faktorialRekursif(2)     
faktorialRekursif(2) = 2 * faktorialRekursif(1)     
faktorialRekursif(1) = 1 * faktorialRekursif(0)     
faktorialRekursif(0) = 1   (base case)  
  Fase substitusi:  
return 1 * 1 = 1  
return 2 * 1 = 2  
return 3 * 2 = 6  
return 4 * 6 = 24  
  
4. Ubah Recursion Call dari faktorialRekursif(n-1) menjadi faktorialRekursif(n+1), lalu
jalankan program dengan n = 5. Jelaskan mengapa terjadi StackOverflowError dan perbaiki kode program tersebut.  
**Jawab:**  
Dengan n = 5, nilai n menjadi 5, 6, 7, 8, dan seterusnya, tidak pernah mencapai 0. Base case tidak pernah terpenuhi, jadi pemanggilan terus menumpuk di call stack sampai memori stack habis dan Java melempar StackOverflowError.  
Perbaikan: kembalikan menjadi faktorialRekursif(n - 1).

### 2.2 Percobaan 2: Fungsi Perpangkatan secara Rekursif 
#### 2.2.1 Kode Program
[Percobaan2.java](./Rekursif/Percobaan2.java)
#### 2.2.2 Output
![Hasil](./Rekursif/Screenshot%202026-12-09%20220319.png)
#### 2.2.3 Pertanyaan
1. Pada Percobaan2, jelaskan kapan pemanggilan fungsi rekursif hitungPangkat() 
berhenti. Tunjukkan bagian Base Case dan Recursion Call pada fungsi tersebut.   
**Jawab:**    
Pemanggilan rekursif berhenti ketika y == 0. Pada saat itu fungsi mengembalikan 1 tanpa memanggil dirinya lagi.
Base Case:	if (y == 0) { return 1;}  
Kondisi berhenti. Bilangan apa pun berpangkat 0 bernilai 1.  
Recursion Call:	return x * hitungPangkat(x, y - 1);	  
Memanggil diri sendiri dengan pangkat turun 1, sehingga bergerak mendekati base case.
2. Prediksi hasil pemanggilan hitungPangkat(5,0) dan hitungPangkat(0,5), kemudian jalankan program untuk memeriksa jawaban Anda. Jelaskan hasilnya.   
**Jawab:**  

hitungPangkat(5, 0) = 1  
Nilai y = 0, jadi base case langsung terpenuhi dan fungsi mengembalikan 1 tanpa rekursi.

hitungPangkat(0, 5) = 0

|Pemanggilan |	Nilai y	| Isi pemanggilan	| Nilai kembali |  
|---|---|---|---|
|hitungPangkat(0,5)	|5|	0 * hitungPangkat(0,4)|	0  
|hitungPangkat(0,4)	|4|	0 * hitungPangkat(0,3)|	0  
|hitungPangkat(0,3)	|3|	0 * hitungPangkat(0,2)|	0  
|hitungPangkat(0,2)	|2|	0 * hitungPangkat(0,1)|	0  
|hitungPangkat(0,1)	|1|	0 * hitungPangkat(0,0)|	0  
|hitungPangkat(0,0)	|0|	Base Case	| 1 |  
Rekursi berjalan sampai y = 0 (base case mengembalikan 1), lalu semua dikalikan 0 sehingga hasilnya 0.
3. Tambahkan kode program untuk mencetak deret perhitungan pangkatnya. Contoh:     
hitungPangkat(2,5) dicetak 2x2x2x2x2x1 = 32.   
**Jawab:**    

```java
public static int hitungPangkat(int x, int y) {
      if (y == 0) {
          System.out.print(y + 1);
          return 1;
      } else {
          System.out.print(x + " x ");
          return (x * hitungPangkat(x, y - 1));
      }
 }
```
4. Buatlah fungsi hitungPangkatIteratif() sebagai pembanding. Uji kedua fungsi menggunakan input yang sama dan bandingkan hasilnya.  
**Jawab:**  
```java
public static int hitungPangkatIteratif(int x, int y) {
    int hasil = 1;
    for (int i = 1; i <= y; i++) {
        hasil *= x;
    }
    return hasil;
}
//di main
System.out.println("Iteratif : " + hitungPangkatIteratif(bilangan, pangkat));
```  

Kesimpulan: kedua fungsi menghasilkan nilai yang sama. Bedanya, rekursif memakai pemanggilan diri sendiri dan menambah satu stack frame tiap pemanggilan, sedangkan iteratif memakai satu perulangan for dengan variabel hasil sehingga lebih hemat memori.
  
### 2.3 Percobaan 3: Perhitungan Saldo Investasi secara Rekursif
#### 2.3.1 Kode Program
[Percobaan3.java](./Rekursif/Percobaan3.java)
#### 2.3.2 Output
![Hasil](./Rekursif/Screenshot%202026-12-09%20230626.png)
#### 2.3.3 Pertanyaan
1. Pada Percobaan3, tunjukkan bagian Base Case dan Recursion Call pada fungsi hitungLaba() serta jelaskan kegunaan masing-masing.   
**Jawab:**  
Base Case:	if (tahun == 0) { return saldo; }	  
Kondisi berhenti. Jika lama investasi 0 tahun, saldo belum bertambah sehingga dikembalikan apa adanya. Tanpa ini rekursi tidak pernah berhenti.  
Recursion Call:	return 1.11 * hitungLaba(saldo, tahun - 1);	  
Menghitung saldo tahun ini dari saldo tahun sebelumnya (dikali 1,11), sambil menurunkan tahun 1 agar mendekati base case.
2. Jabarkan trace fase ekspansi dan fase substitusi dari pemanggilan hitungLaba(100000,3), 
kemudian jalankan program untuk memeriksa hasilnya.   
**Jawab:**  

Fase ekspansi: 
```
hitungLaba(100000,3) = 1.11 * hitungLaba(100000,2)  
hitungLaba(100000,2) = 1.11 * hitungLaba(100000,1)  
hitungLaba(100000,1) = 1.11 * hitungLaba(100000,0)  
hitungLaba(100000,0) = 100000     ← Base Case  
```
Fase substitusi:
```
hitungLaba(100000,0) mengembalikan 100000  
hitungLaba(100000,1) mengembalikan 1.11 * 100000    = 111000  
hitungLaba(100000,2) mengembalikan 1.11 * 111000    = 123210  
hitungLaba(100000,3) mengembalikan 1.11 * 123210    = 136763.1  
```  
Hasil: 136763.1 (secara matematika 100000 × 1,11³). Karena memakai double, tampilan di layar bisa sedikit berbeda, misalnya 136763.10000000003, akibat pembulatan bilangan desimal komputer. Itu normal. Jalankan program dengan input 100000 dan 3 lalu bandingkan.  
3. Prediksi hasil pemanggilan hitungLaba(100000,0) dan hitungLaba(100000,1), kemudian 
buktikan dengan menjalankan program.   
**Jawab:**  

|Pemanggilan |	Prediksi |	Alasan|  
|---|---|---|
|hitungLaba(100000, 0)	| 100000.0 |	tahun == 0, base case langsung mengembalikan saldo tanpa rekursi.  |
|hitungLaba(100000, 1)	| 111000.0 | 1,11 × hitungLaba(100000,0) = 1,11 × 100000. Tampilan bisa berupa 111000.00000000001 karena pembulatan double.  |
4. Modifikasi fungsi hitungLaba() agar persentase laba menjadi parameter tambahan. Uji 
program dengan saldo awal Rp100.000, persentase laba 5% dan 10%, serta lama investasi 
3 tahun. Bandingkan hasilnya.  
**Jawab:**  
```java
package Week16.Rekursif;
import java.util.Scanner;

public class Percobaan3 {
    static double hitungLaba(double saldo, int tahun, double persen) {
        if (tahun == 0) {
            return saldo;
        } else {
            return ((1 + persen / 100) * hitungLaba(saldo, tahun - 1, persen));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double saldoAwal, persen;
        int tahun;
        System.out.print("Jumlah saldo awal: ");
        saldoAwal = sc.nextDouble();
        System.out.print("Persentase laba (%): ");
        persen = sc.nextDouble();
        System.out.print("Lama investasi (tahun): ");
        tahun = sc.nextInt();

        System.out.println("Jumlah saldo anda setelah " + tahun + " tahun: ");
        System.out.println(hitungLaba(saldoAwal, tahun, persen));
        sc.close();
    }
}
```  
selisih saldo akhir sekitar Rp17.337,5 (133.100 − 115.762,5). Persentase 10% bukan hanya dua kali lipat laba 5% (laba 33.100 vs 15.762,5, sekitar 2,1 kali). Itu karena bunganya majemuk: bunga tiap tahun dihitung dari saldo yang sudah bertambah, sehingga selisihnya makin besar seiring waktu.

## 3. TUGAS
### 3.1 Tugas 1
#### 3.1.1 Kode Program:
[Tugas1.java](./Tugas1.java)
#### 3.1.2 Hasil:
![hasil](./Screenshot%202026-12-10%20000831.png)
  
### 3.2 Tugas 2
#### 3.2.1 Kode Program
[Tugas2.java](./Tugas2.java)
#### 3.2.2 Hasil
![hasil](./Screenshot%202026-12-13%20144640.png)