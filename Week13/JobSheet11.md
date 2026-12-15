# JOBSHEET 11 - Array 2 Dimensi


**Identitas Mahasiswa:**

- **Nama:** Dhesta Ramadhani Pramana
- **NIM:** 264107020215
- **Kelas / No. Presensi:** TI-1D / 10
---

## 1. TUJUAN PRAKTIKUM
• Mendeklarasikan, menginstansiasi, dan menginisialisasi array 2 dimensi dalam bahasa Java.  
• Mengakses dan mengisi elemen array 2 dimensi menggunakan indeks baris dan kolom.  
• Memproses array 2 dimensi dengan nested loop, baik for maupun foreach.  
• Membuat array 2 dimensi dengan panjang baris yang berbeda (*jagged array*).  
• Menghitung nilai rata-rata per baris dan per kolom pada studi kasus nyata.  

    
      
---
## 2. PERCOBAAN & ANALISIS
### 2.1 Percobaan 1 
#### 2.1.1 Kode Program
[Bioskop10.java](./Bioskop10.java)
#### 2.1.2 Output
![Hasil](./Screenshot%202026-12-15%20190411.png)
#### 2.1.3 Pertanyaan
1. Apakah pengisian elemen array harus dilakukan secara berurutan mulai dari indeks ke-0?
Jelaskan!  
Tidak harus. Elemen boleh diisi dari indeks mana saja, elemen yang tidak diisi tetap bernilai default.  
2. Mengapa terdapat null pada daftar nama penonton? Jelaskan dari sisi nilai default array.  
Karena nilai default array bertipe String (tipe referensi) adalah null, sehingga elemen yang belum diisi tampil null.  
3. Lengkapi pengisian pada langkah 3 jika ada elemen yang belum terisi, lalu jalankan
kembali program.  
4. Tambahkan kode berikut setelah langkah 4. Jelaskan fungsi dari penonton.length dan
penonton[0].length!  
```java
1 System.out.println(penonton.length);
2 System.out.println(penonton[0].length);
3 System.out.println(penonton[1].length);
4 System.out.println(penonton[2].length);
5 System.out.println(penonton[3].length);
```

5. Apakah penonton[0].length, penonton[1].length, penonton[2].length, dan
penonton[3].length memiliki nilai yang sama? Mengapa?
6. Modifikasi kode pada pertanyaan 4 untuk menampilkan panjang setiap baris
menggunakan for loop. Compile, run, lalu amati hasilnya.
```java
1 System.out.println(penonton.length);
2
3 for (int i = 0; i < penonton.length; i++) {
4 System.out.println("Panjang baris ke-" + (i + 1) + ": " +
penonton[i].length);
5 }
```  
7. Modifikasi kode pada pertanyaan 5 untuk menampilkan panjang setiap baris
menggunakan foreach loop. Compile, run, lalu amati hasilnya.
```java
1 System.out.println(penonton.length);
2
3 for (String[] barisPenonton : penonton) {
4 System.out.println("Panjang baris: " + barisPenonton.length);
5 }
```  
8. Tambahkan kode untuk menampilkan nama penonton pada baris ke-3 (indeks 2)
menggunakan for loop. Compile, run, lalu amati hasilnya.
```java
1 System.out.println("Penonton pada baris ke-3: ");
2
3 for (int i = 0; i < penonton[2].length; i++) {
4 System.out.println(penonton[2][i]);
5 }
```
9. Modifikasi kode pada pertanyaan 8 menjadi perulangan dengan foreach loop. Compile,
run, lalu amati hasilnya.
```java
1 System.out.println("Penonton pada baris ke-3: ");
2
3 for (String i : penonton[2]) {
4 System.out.println(i);
5 }
```
10. Modifikasi kode pada pertanyaan 9 untuk menampilkan nama penonton setiap baris.
Gunakan String.join(), compile, run, lalu amati hasilnya.
```java
1 for (int i = 0; i < penonton.length; i++) {
2 System.out.println("Penonton pada baris ke-" + (i + 1) + ": " +
String.join(", ", penonton[i]));
3 }
```
11. Menurut Anda, apa kekurangan dan kelebihan foreach loop dibandingkan for loop? 
Kelebihan: lebih singkat dan mudah dibaca, tanpa indeks. Kekurangan: tidak bisa mengakses indeks dan tidak praktis untuk mengubah isi elemen.  
12. Berapa indeks baris maksimal untuk array penonton? Dari mana nilai itu diperoleh?  
Indeks baris maksimal adalah 3, dari penonton.length - 1.  
13. Berapa indeks kolom maksimal untuk array penonton? Apakah nilainya sama untuk setiap
baris?  
Indeks kolom maksimal adalah 1, dari penonton[i].length - 1. Nilainya sama untuk setiap baris karena semua baris punya 2 kolom.
14. Apa fungsi dari String.join()? Jelaskan parameter yang diterimanya    
String.join() menggabungkan elemen-elemen String menjadi satu String. Parameter pertama adalah pemisah (misalnya ", "), parameter kedua adalah array String yang digabung.  

### 2.2 Percobaan 2
#### 2.2.1 Kode Program
[BioskopWithScanner10.java](./BioskopWithScanner10.java)
#### 2.2.2 Output
![Hasil](./Screenshot%202026-12-15%20192028.png)
#### 2.2.3 Pertanyaan
1. Apakah pengisian elemen array dari Scanner harus dilakukan secara berurutan mulai dari
indeks ke-0? Jelaskan!  
Tidak. Pengguna boleh mengisi kursi mana saja, misalnya baris 3 kolom 2 lebih dulu sebelum baris 1 kolom 1. Posisi ditentukan oleh baris dan kolom yang diketik (penonton[baris - 1][kolom - 1]), sedangkan kursi yang belum diisi tetap null.  
2. Modifikasi program agar menampilkan menu berikut:

|Menu | Fungsi |
|---|---|
|1 |Input data penonton
|2 |Tampilkan daftar penonton
|3 |Exit |  

```java
while (jalan) {
    System.out.println("\nMenu\tFungsi");
    System.out.println("1\tInput data penonton");
    System.out.println("2\tTampilkan daftar penonton");
    System.out.println("3\tExit");
    System.out.print("Pilih menu: ");
    menu = sc.nextInt();
    sc.nextLine();

    switch (menu) {
        case 1:
            break;
        case 2:
            break;
        case 3:
            System.out.println("Terima kasih.");
            jalan = false;
            break;
        default:
            System.out.println("Menu tidak valid!");
    }
}
```
3. Modifikasi program untuk menangani nomor baris atau kolom yang tidak tersedia
(misalnya baris 7 atau kolom 0).
4. Pada menu 1, tampilkan peringatan jika kursi yang dipilih sudah terisi penonton lain, lalu
minta baris dan kolom kembali.
Petunjuk: Kursi terisi dapat dicek dengan penonton[baris - 1][kolom - 1] != null.
Pengecekan rentang juga perlu dilakukan terhadap penonton.length untuk baris, dan
penonton[baris - 1].length untuk kolom.  
Kode no 3 dan 4:
```java
System.out.print("Masukkan nama: ");
nama = sc.nextLine();

boolean berhasil = false;
while (!berhasil) {
    System.out.print("Masukkan baris: ");
    baris = sc.nextInt();
    System.out.print("Masukkan kolom: ");
    kolom = sc.nextInt();
    sc.nextLine();

    if (baris < 1 || baris > penonton.length) {
        System.out.println("Baris tidak tersedia!");
    } else if (kolom < 1 || kolom > penonton[baris - 1].length) {
        System.out.println("Kolom tidak tersedia!");
    } else if (penonton[baris - 1][kolom - 1] != null) {
        System.out.println("Kursi sudah terisi oleh " + penonton[baris - 1][kolom - 1] + "!");
    } else {
        penonton[baris - 1][kolom - 1] = nama;
        System.out.println("Data penonton berhasil disimpan.");
        berhasil = true;
    }
}
```
5. Pada menu 2, jika sebuah kursi kosong (null), tampilkan *** sebagai pengganti null
```java
System.out.println("\nDaftar penonton:");
for (int i = 0; i < penonton.length; i++) {
    for (int j = 0; j < penonton[i].length; j++) {
        if (penonton[i][j] == null) {
            System.out.print("***\t");
        } else {
            System.out.print(penonton[i][j] + "\t");
        }
    }
    System.out.println();
}
```

### 2.3 Percobaan 3
#### 2.3.1 Kode Program
[Numbers10.java](./Numbers10.java)
#### 2.3.2 Output
![Hasil](./Screenshot%202026-12-15%20193953.png)
#### 2.3.3 Pertanyaan
1. Apa fungsi dari Arrays.toString()?  
Arrays.toString() mengubah isi array 1 dimensi menjadi String berbentuk [a, b, c] supaya mudah dicetak.  
2. Pada Kode 16, Arrays.toString() dipanggil pada myNumbers[i]. Ganti pemanggilannya
menjadi Arrays.toString(myNumbers), lalu compile dan jalankan. Apa yang tampil?  
Jelaskan.  
Yang tampil: [[I@659e0bfd, [I@2a139a55, [I@15db9742]]]]. Elemen myNumbers adalah array (int[]), bukan angka, jadi yang tercetak adalah kode alamat objeknya, bukan isinya. Angka setelah @ bisa berbeda di komputermu.
3. Jalankan juga System.out.println(Arrays.deepToString(myNumbers));. Bandingkan
hasilnya dengan Kode 16. Mengapa deepToString() diperlukan untuk array 2 dimensi?  
deepToString() menghasilkan [[0, 0, 0, 0, 0], [0, 0, 0], [0]], isi semua baris tampil dalam satu baris, sedangkan Kode 16 mencetak satu baris per baris array. deepToString() diperlukan karena ia membuka array di dalam array (rekursif), sedangkan toString() hanya satu tingkat.
4. Apa nilai default untuk elemen array dengan tipe data int?  
Nilai default elemen array int adalah 0.  
5. Tambahkan kode berikut untuk menampilkan panjang setiap baris. Compile dan run, lalu
amati hasilnya.  
```java
1 for (int i = 0; i < myNumbers.length; i++) {
2 System.out.println("Panjang baris ke-" + (i + 1) + ": " +
myNumbers[i].length);
3 }
```
Hasilnya:  
Panjang baris ke-1: 5  
Panjang baris ke-2: 3  
Panjang baris ke-3: 1  
6. Array myNumbers memiliki panjang yang berbeda untuk setiap barisnya. Apakah panjang
array dapat dimodifikasi setelah diinstansiasi? Jelaskan.
Tidak bisa. Panjang array tetap sejak diinstansiasi. Untuk panjang yang berbeda, harus dibuat array baru.  
7. Jalankan myNumbers[0] = new int[7]; setelah instansiasi, lalu cetak myNumbers.length dan
myNumbers[0].length. Bagian mana yang berubah? Mengapa?  
Hasilnya 3 lalu 7. Yang berubah hanya myNumbers[0].length (dari 5 menjadi 7), karena baris pertama diganti dengan array baru berukuran 7. myNumbers.length tetap 3 karena jumlah barisnya tidak berubah.

### 2.3 Percobaan 3
#### 2.3.1 Kode Program
[Siakad10.java](./Siakad10.java)
#### 2.3.2 Output
![Hasil](./Screenshot%202026-12-15%20201433.png)
#### 2.3.3 Pertanyaan
1. Bagaimana jika jumlah mahasiswa dan jumlah mata kuliah berubah? Modifikasi program
SIAKAD agar jumlah mahasiswa dan mata kuliah dapat ditentukan saat program berjalan.  
```java
System.out.print("Masukkan jumlah mahasiswa: ");
int jumlahMahasiswa = sc.nextInt();
System.out.print("Masukkan jumlah mata kuliah: ");
int jumlahMataKuliah = sc.nextInt();

int[][] nilai = new int[jumlahMahasiswa][jumlahMataKuliah];
```
## 3. Tugas
#### 3.1 Kode program
[Survei.java](./Survei.java)
#### 3.2 Output
![Hasil](./Screenshot%202026-12-15%20201822.png)