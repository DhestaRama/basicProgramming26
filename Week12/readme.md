# JOBSHEET 9 - Array 1 Dimensi

**Identitas Mahasiswa:**

- **Nama:** Dhesta Ramadhani Pramana
- **NIM:** 264107020215
- **Kelas / No. Presensi:** TI-1D / 10

---

## 1: TUJUAN PRAKTIKUM

1. Mahasiswa mampu memahami konsep array 1 dimensi serta cara mendeklarasikan, menginisialisasi,
   dan mengakses elemennya dalam bahasa pemrograman Java.
2. Mahasiswa mampu membuat program yang memanfaatkan array 1 dimensi untuk menyimpan dan
   mengolah data, termasuk menggunakan perulangan for dan foreach.
3. Mahasiswa mampu menerapkan operasi aritmatika pada elemen array, seperti menghitung total,
   rata-rata, nilai tertinggi, dan nilai terendah.
4. Mahasiswa mampu menerapkan algoritma pencarian (searching) dan pengurutan (sorting) sederhana
   pada array 1 dimensi.
5. Mahasiswa mampu menerapkan array 1 dimensi untuk menyelesaikan studi kasus yang relevan
   dengan kehidupan kampus dan sehari-hari

## 2: HASIL PERCOBAAN DAN ANALISIS

### 2.1. Percobaan 1: Deklarasi, Inisialisasi, Mengisi, dan Menampilkan Elemen Array

#### 2.1.1. Kode Program

[ArrayBilangan10](./ArrayBilangan10.java)

#### 2.1.2. Hasil Running

#### 2.1.3. Pertanyaan
1. **Pertanyaan**: Jika isi masing-masing elemen array bil diubah dengan angka 5.0, 12867, 7.5, 2000000, apa yang
terjadi? Mengapa bisa demikian?  
**Jawab**: Terjadi compile error. Penyebabnya, bil adalah array int, yang hanya boleh berisi bilangan bulat.
2. **Pertanyaan**: Modifikasi kode program di atas dengan melakukan inisialisasi elemen array sekaligus pada saat
deklarasi array (tanpa new int[4] dan pengisian satu per satu).  
**Jawab**:

   ```java
   int[] bil = {5, 13, -7, 17};
   ```

2. **Pertanyaan**: Ubah statement penampilan pada langkah ke-4 menjadi seperti berikut: System.out.println("bil[" + i + "] = " + bil[i] + ", double = " + (bil[i] * 2)); Apa keluaran dari program? Jelaskan maksud dari statement
tersebut.   
**Jawab**: Statement ini menampilkan indeks, nilai elemen, dan hasil kali dua (dua kali lipat) dari nilai tersebut.

2. **Pertanyaan**: Jika kondisi pada statement for-loop di atas diubah menjadi i <= 4, apa keluaran dari program?
Mengapa demikian?  
**Jawab**: Array berkapasitas 4 hanya punya indeks 0–3. Program berhasil di-compile dan error saat dijalankan.
2. **Pertanyaan**: Apa perbedaan antara menampilkan array menggunakan for loop, foreach loop, dan Arrays.toString()
pada langkah ke-5? Kapan sebaiknya masing-masing digunakan?  
**Jawab**: for	Punya akses indeks i, bisa membaca dan mengubah isi, fleksibel. digunakan saat memerlukan indeks, mengubah isi, atau memproses sebagian elemen.     
foreach	ringkas, tetapi tanpa indeks dan tidak bisa mengubah isi array	. foreach hanya membaca atau menampilkan semua elemen.
Arrays.toString()	Satu baris, format [5, 13, -7, 17], tanpa perulangan manual. Digunakan saat Pengecekan cepat atau debugging isi array 

### 2.2 Percobaan 2: Studi Kasus SIAKAD — Input Nilai Mahasiswa dan Status Kelulusan

#### 2.2.1. Kode Program

[ArrayNilai10](./ArrayNilai10.java)

#### 2.2.2. Hasil Running

#### 2.2.3. Pertanyaan
1. **Pertanyaan**: Apa yang dimaksud dengan kondisi i < nilaiAkhir.length pada perulangan di atas?  
**Jawab**: Kondisi tersebut untuk membuat loop berhenti tepat pada index terakhir, jadi i bernilai 0 sampai 9, yaitu seluruh indeks yang valid.
2. **Pertanyaan**: Modifikasi program agar hanya menampilkan nilai mahasiswa yang lulus saja (nilai > 70), tanpa menampilkan yang tidak lulus. Jelaskan alur programnya!  
**Jawab**:        
   ```java
   for (int i = 0; i < nilaiAkhir.length; i++) {
            String status = (nilaiAkhir[i] > 70) ? "LULUS" : "TIDAK LULUS";
            if (status.equals("LULUS")){
                System.out.println("Mahasiswa ke-" + (i + 1) + ": " + nilaiAkhir[i] + " (" + status + ")");
                lulus++;
            }
        }
   ```      
perulangan membaca tiap elemen dari indeks 0 sampai 9. Untuk tiap elemen, if memeriksa apakah status = LULUS. Jika ya, data ditampilkan, jika tidak, dilewati tanpa output.    
3. **Pertanyaan**: Ubah perulangan pada langkah ke-4 dan ke-5 dari for loop menjadi foreach loop. Apakah seluruh
bagian program dapat diubah menjadi foreach? Jelaskan bagian mana yang bisa dan tidak bisa,
beserta alasannya.  
**Jawab**:     
```java
int no = 1;
for (int nilai : nilaiAkhir) {
    String status = (nilai > 70) ? "LULUS" : "TIDAK LULUS";
    System.out.println("Mahasiswa ke-" + no + ": " + nilai + " (" + status + ")");
    no++;
}
```      
Langkah 4 tidak bisa. Variabel foreach hanyalah salinan nilai elemen. Mengisi nilai = input.nextInt() tidak mengubah isi array.      
Langkah 5 bisa, tetapi foreach tidak punya indeks, jadi nomor "Mahasiswa ke-" harus dibuat dengan variabel penghitung manual.    
4. **Pertanyaan**: Modifikasi program agar turut menghitung dan menampilkan jumlah mahasiswa yang lulus dan
jumlah mahasiswa yang tidak lulus di akhir program.  
**Jawab**: 
```java
int lulus = 0, tidakLulus = 0;
for (int i = 0; i < nilaiAkhir.length; i++) {
    String status;
    if (nilaiAkhir[i] > 70) { status = "LULUS"; lulus++; }
    else { status = "TIDAK LULUS"; tidakLulus++; }
    System.out.println("Mahasiswa ke-" + (i + 1) + ": " + nilaiAkhir[i] + " (" + status + ")");
}
System.out.println("Jumlah lulus: " + lulus);
System.out.println("Jumlah tidak lulus: " + tidakLulus);
```


### 2.3. Percobaan 3: Operasi Aritmatika pada Array — Total, Rata-rata, Nilai Tertinggi dan Terendah

#### 2.3.1 Kode Program

[ArrayRataNilai10](./ArrayRataNilai10.java)

#### 2.3.2 Hasil Running

#### 2.3.3 Pertanyaan      
1. **Pertanyaan**: Modifikasi kode program di atas agar dapat menampilkan banyaknya mahasiswa yang lulus, yaitu
mahasiswa yang memiliki nilai lebih besar dari 70 (> 70).  
**Jawab**: 
1. **Pertanyaan**: Modifikasi program di atas sehingga program menerima jumlah elemen array berdasarkan input dari
pengguna (tidak selalu 10), lalu tetap dapat menghitung total, rata-rata, nilai tertinggi, dan nilai
terendah dengan benar.  
**Jawab**: 
1. **Pertanyaan**: Mengapa pada perhitungan rata-rata digunakan (double) total / nilaiMhs.length, bukan langsung total
/ nilaiMhs.length? Jelaskan!  

### 2.4. Percobaan 4: Pencarian (Searching) dan Pengurutan (Sorting) Sederhana

#### 2.4.1. Kode Program

1. [SearchNilai03](./SearchNilai03.java)
2. [SortNilai03](./SortNilai03.java)

#### 2.4.2 Output  

1. ![Output](./Screenshot%202026-12-15%20180535.png)
2. ![Output](./Screenshot%202026-12-15%20180340.png)

#### 2.4.3 Pertanyaan
1. Jelaskan maksud dari statement break; pada kode program Bagian A di atas!  
break; menghentikan perulangan for seketika begitu nilai yang dicari (key) ditemukan. Setelah break, program langsung keluar dari loop dan lanjut ke perintah sesudahnya, jadi elemen sisa tidak perlu diperiksa lagi. Ini membuat pencarian lebih efisien. Tanpa break, loop tetap berjalan sampai elemen terakhir, dan jika ada nilai kembar, pesan "ditemukan" akan tercetak lebih dari sekali.  
2. Modifikasi kode program Bagian A sehingga program dapat menerima input berupa banyaknya
elemen array nilai, isi array, dan sebuah nilai (key) yang ingin dicari dari pengguna, lalu mencetak
indeks posisi elemen dari nilai (key) tersebut.  
```java
import java.util.Scanner;

public class SearchNilaiNoAbsen {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] nilai = {78, 65, 90, 55, 88, 72};
        boolean ditemukan = false;

        System.out.print("Masukkan nilai yang dicari: ");
        int key = sc.nextInt();

        for (int i = 0; i < nilai.length; i++) {
            if (nilai[i] == key) {
                System.out.println("Nilai " + key + " ditemukan pada indeks ke-" + i);
                ditemukan = true;
                break;
            }
        }
        if (!ditemukan) {
            System.out.println("Nilai " + key + " tidak ditemukan.");
        }
        sc.close();
    }
}
```
3. Modifikasi program Bagian A agar menampilkan pesan "Nilai yang dicari tidak ditemukan" dengan
format pesan yang lebih informatif apabila nilai yang dicari (key) tidak ada di dalam array.
```java
import java.util.Arrays;
import java.util.Scanner;

public class SearchNilaiNoAbsen {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] nilai = {78, 65, 90, 55, 88, 72};
        boolean ditemukan = false;

        System.out.print("Masukkan nilai yang dicari: ");
        int key = sc.nextInt();

        for (int i = 0; i < nilai.length; i++) {
            if (nilai[i] == key) {
                System.out.println("Nilai " + key + " ditemukan pada indeks ke-" + i);
                ditemukan = true;
                break;
            }
        }

        if (!ditemukan) {
            System.out.println("Nilai yang dicari tidak ditemukan.");
            System.out.println("Nilai " + key + " tidak ada di dalam array.");
            System.out.println("Jumlah elemen yang diperiksa : " + nilai.length);
            System.out.println("Isi array                    : " + Arrays.toString(nilai));
        }
        sc.close();
    }
}
```
4. Jelaskan langkah demi langkah cara kerja algoritma bubble sort pada Bagian B menggunakan data
ujicoba yang tersedia!
Bubble sort membandingkan dua elemen bersebelahan dan menukarnya jika kiri lebih besar dari kanan. Elemen terbesar "menggelembung" ke ujung kanan di setiap putaran.  

Putaran 1: 78>65 tukar → 65,78,90,55,88,72; 78<90 tetap; 90>55 tukar → 65,78,55,90,88,72; 90>88 tukar → 65,78,55,88,90,72; 90>72 tukar → 65,78,55,88,72,90. Nilai 90 sudah di posisi akhir.  
Putaran 2: 65<78 tetap; 78>55 tukar; 78<88 tetap; 88>72 tukar → 65,55,78,72,88,90.  
Putaran 3: 65>55 tukar; 65<78 tetap; 78>72 tukar → 55,65,72,78,88,90.  
Putaran 4 dan 5: tidak ada pertukaran lagi, array sudah terurut.  

5. Modifikasi program Bagian B agar mengurutkan array dari nilai terbesar ke terkecil (descending),
bukan dari terkecil ke terbesar.
```java
import java.util.Arrays;

public class SortNilaiNoAbsen {
    public static void main(String[] args) {
        int[] nilai = {78, 65, 90, 55, 88, 72};
        for (int i = 0; i < nilai.length - 1; i++) {
            for (int j = 0; j < nilai.length - 1 - i; j++) {
                if (nilai[j] < nilai[j + 1]) {  
                    int temp = nilai[j];
                    nilai[j] = nilai[j + 1];
                    nilai[j + 1] = temp;
                }
            }
        }
        System.out.println(Arrays.toString(nilai));
    }
}
```

## 3: TUGAS

### 3.1 Tugas 1 — Pengelolaan Nilai Mahasiswa

#### 3.1.1. Kode Program

[Tugas110](./Tugas110.java)

#### 3.1.2. Hasil Running
![Hasil](./Screenshot%202026-12-15%20175742.png)

### 3.2 Tugas 2 — Aplikasi Pemesanan Kafe Kampus

#### 3.2.1. Kode Program

[Tugas210](./tugas210.java)

#### 3.2.2. Hasil Running
![Hasil](./Screenshot%202026-12-15%20183354.png)