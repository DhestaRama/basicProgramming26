# JOBSHEET 12 - Fungsi

**Identitas Mahasiswa:**

- **Nama:** Dhesta Ramadhani Pramana
- **NIM:** 264107020215
- **Kelas / No. Presensi:** TI-1D / 10
---

## 1. TUJUAN PRAKTIKUM
1. Mahasiswa mampu memahami penggunaan fungsi static pada Java dengan parameter 
dan mengembalikan nilai. 
2. Mahasiswa mampu membuat program menggunakan fungsi static dan mengeksekusi 
fungsi tersebut. 
3. Mahasiswa mampu menggunakan parameter varargs dan membandingkan program 
yang ditulis dengan fungsi dan tanpa fungsi. 
    
      
---
## 2. PERCOBAAN & ANALISIS
### 2.1 Percobaan 1 
#### 2.1.1 Kode Program
[Kafe10.java](./Kafe10.java)
#### 2.1.2 Output
![Hasil](./Screenshot%202026-11-25%20232833.png)
#### 2.1.3 Pertanyaan
1.	Apakah fungsi tanpa parameter selalu harus bertipe void? Jelaskan, lalu berikan satu contoh fungsi tanpa parameter yang mengembalikan nilai dalam konteks program kafe (misalnya jumlahMenu() yang mengembalikan nilai 6).  
**Jawab:** Tidak, fungsi tanpa parameter tidak harus void. Tipe fungsi ditentukan oleh nilai yang dikembalikan, bukan oleh ada atau tidaknya parameter. Contoh:
```java
public static int jumlahMenu() {
    return 6; 
}
 ```

 
2.	Panggil fungsi Menu() sebanyak tiga kali di dalam fungsi main, lalu jalankan program. Bandingkan dengan cara menampilkan daftar menu tiga kali dengan menulis langsung perintahnya di main tanpa fungsi: berapa baris kode yang harus ditulis pada masing-masing cara? Apa keuntungan menggunakan fungsi?

    **Jawab:**  
•	Dengan fungsi: main hanya berisi 3 baris pemanggilan Menu();. Definisi fungsi (11 baris) ditulis sekali, jadi totalnya sekitar 14 baris.        
•	Tanpa fungsi: 10 baris println ditulis 3 kali, sehingga main berisi 30 baris.       
•	Keuntungan fungsi: kode tidak berulang, lebih ringkas dan rapi, perubahan cukup dilakukan di satu tempat, dan bisa dipakai ulang.

3.	Hapus kata kunci static pada fungsi Menu(), lalu kompilasi program. Pesan error apa yang muncul? Jelaskan mengapa error tersebut terjadi.  
**Jawab:** Error yang muncul: non-static method Menu() cannot be referenced from a static context. Penyebabnya, main bersifat static sehingga berjalan tanpa membuat objek. Fungsi non-static hanya bisa dipanggil lewat objek, jadi main tidak bisa memanggilnya langsung.
4.	Pindahkan deklarasi fungsi Menu() ke bawah fungsi main, lalu jalankan program. Apakah hasilnya berubah? Uraikan alur eksekusi program, mulai dari program dijalankan sampai daftar menu tampil di layar, lalu jelaskan mengapa urutan penulisan fungsi di dalam class tidak memengaruhi urutan eksekusinya.
**Jawab:** Tidak ada perubahan hasil   
Urutan penulisan tidak berpengaruh karena compiler membaca seluruh isi class lebih dulu sehingga semua fungsi sudah dikenali. Eksekusi dimulai dari main, bukan dari baris paling atas file.

### 2.2 Percobaan 2
#### 2.2.1 Kode Program
[Kafe10.java](./Kafe10.java) 
#### 2.2.2 Output
![Hasil](./Screenshot%202026-11-25%20233220.png)
#### 2.2.3 Pertanyaan
1.	Apakah kegunaan parameter di dalam fungsi? Jelaskan dengan mengacu pada parameter namaPelanggan dan isMember pada fungsi Menu(): bagaimana nilai yang dikirim dari main memengaruhi output? Bandingkan hasil Menu("Andi", true) dan Menu("Budi", false) pada langkah 4.  
**Jawab:**  
Parameter berfungsi menerima suatu nilai dari fungsi lain .Parameter membuat fungsi fleksibel karena perilakunya bisa berubah sesuai nilai yang dikirim dari main.  
•	Menu("Andi", true) menampilkan "Selamat datang, Andi!", pesan diskon member 10%, lalu daftar menu.  
•	Menu("Budi", false) menampilkan "Selamat datang, Budi!" dan daftar menu, tanpa pesan member karena if (isMember) bernilai false.

2.	Jelaskan perbedaan antara parameter dan argumen dengan menunjuk langsung pada deklarasi Menu(String namaPelanggan, boolean isMember) dan pemanggilan Menu("Andi", true).  
**Jawab:**  
•	Parameter adalah variabel yang dideklarasikan di definisi fungsi, yaitu String namaPelanggan dan boolean isMember.  
•	Argumen adalah nilai nyata yang dikirim saat pemanggilan, yaitu "Andi" dan true.

3.	Coba dua pemanggilan berikut secara bergantian: Menu() dan Menu(true, "Andi"). Tuliskan pesan error yang muncul untuk masing-masing pemanggilan. Berdasarkan kedua error tersebut, aturan apa saja yang harus dipenuhi argumen ketika memanggil sebuah fungsi?  
**Jawab:**  
•	Menu() error: method Menu in class KafeNoAbsen cannot be applied to given types; required: String,boolean; found: no arguments; reason: actual and formal argument lists differ in length.  
•	Menu(true, "Andi") error: incompatible types: boolean cannot be converted to String.
Aturan argumen: (1) jumlahnya harus sama dengan parameter, (2) tipe datanya harus sesuai, dan (3) urutannya harus sama dengan deklarasi.

4.	Modifikasi program sebagai berikut:
a.	Tambahkan parameter jamKunjung (int) pada fungsi Menu(). Jika jamKunjung bernilai 14 sampai 16, tampilkan pesan "Happy Hour! Diskon 20% untuk semua minuman".
b.	Ubah fungsi main agar nama pelanggan, status member (y/n), dan jam kunjung dibaca dari keyboard menggunakan Scanner, lalu dikirim sebagai argumen ke Menu().
c.	Uji program untuk pelanggan "Budi" yang merupakan member dan datang pukul 15.

5.	Perhatikan potongan kode berikut. Tuliskan output yang dihasilkan, lalu jelaskan mengapa perubahan nilai nama di dalam fungsi ubahNama() tidak memengaruhi variabel nama di fungsi main. Berdasarkan hasil tersebut, apakah parameter sama dengan variabel di main? Jelaskan.  
**Jawab:**
Output:  
Di dalam fungsi: Tamu  
Di main: Andi       

    Perubahan tidak memengaruhi main karena Java memakai pass-by-value. Parameter nama adalah variabel lokal tersendiri yang hanya menerima salinan nilai dari main. Perintah nama = "Tamu" hanya mengubah salinan itu. Jadi parameter tidak sama dengan variabel di main. Keduanya terpisah dan hanya kebetulan bernama sama.

### 2.3 Percobaan 3
#### 2.3.1 Kode Program
[Kafe10.java](./Kafe10.java) 
#### 2.3.2 Output
![Hasil](./Screenshot%202026-11-25%20233605.png)
#### 2.3.3 Pertanyaan
1.	Sebutkan tipe data nilai kembalian dan parameter fungsi hitungTotalHargaNoAbsen serta arti masing-masing parameter dalam konteks program kafe. Bandingkan dengan fungsi Menu() yang bertipe void. Kapan suatu fungsi membutuhkan nilai kembalian dan kapan tidak?  
**Jawab:**  
•	Tipe kembalian: int (total harga).  
•	Parameter: int pilihanMenu (nomor menu 1-6) dan int banyakItem (jumlah porsi yang dipesan).  
•	Beda dengan Menu(): Menu() bertipe void karena hanya menampilkan teks. hitungTotalHargaNoAbsen menghasilkan nilai yang akan dipakai lagi oleh main.  
•	Kapan perlu return: saat hasil fungsi dibutuhkan oleh pemanggil, misalnya untuk disimpan atau dihitung lagi. Tidak perlu return jika fungsi hanya melakukan aksi, seperti mencetak.  

2.	Lakukan dua percobaan berikut, lalu bandingkan hasilnya:  
a.	Panggil hitungTotalHargaNoAbsen tanpa menyimpan nilai   kembaliannya ke variabel totalBayar.  
b.	Hapus baris return hargaTotal; lalu kompilasi.  
Mana yang menimbulkan error dan mana yang tidak? Apa yang dapat disimpulkan tentang aturan penggunaan return?  
**Jawab:**  
•	a. Memanggil tanpa menyimpan nilai kembalian tidak error. Nilainya hanya dibuang.  
•	b. Menghapus return hargaTotal; error: missing return statement.  
Kesimpulannya, fungsi non-void wajib mengembalikan nilai sesuai tipenya, sedangkan pemanggil bebas menyimpan atau mengabaikan nilai itu.

3.	Jalankan program lalu masukkan nomor menu 7, kemudian 0. Error apa yang muncul dan apa penyebabnya? 
Menu 7 menghasilkan ArrayIndexOutOfBoundsException: Index 6 out of bounds for length 6. Menu 0 menghasilkan Index -1 out of bounds for length 6. Penyebabnya, hargaItems[pilihanMenu - 1] mengakses indeks di luar rentang 0-5.
Selanjutnya, modifikasi program agar:  
a.	pengguna dapat memesan lebih dari satu jenis menu (misalnya menu 1 dan 3 sekaligus) dan program menampilkan total keseluruhan pesanan;  
b.	nomor menu di luar 1 sampai 6 ditolak dengan pesan "Menu tidak tersedia".       
**Jawab:**
```java
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    Menu("Andi", true, 15);
    int totalBayar = 0;

    while (true) {
        System.out.print("\nNomor menu (0 untuk selesai): ");
        int pilihanMenu = sc.nextInt();
        if (pilihanMenu == 0) break;
        if (pilihanMenu < 1 || pilihanMenu > 6) {
            System.out.println("Menu tidak tersedia");
            continue;
        }
        System.out.print("Jumlah item: ");
        int banyakItem = sc.nextInt();
        totalBayar += hitungTotalHargaNoAbsen(pilihanMenu, banyakItem);
    }
    System.out.println("Total keseluruhan: Rp" + totalBayar);
}
```
4.	Buat fungsi baru hitungDiskon(int total, String kodePromo, boolean isMember) yang mengembalikan nominal diskon.  
a.	Jika kodePromo adalah "DISKON50", diskonnya 50%. Jika "DISKON30", diskonnya 30%. Selain itu, tampilkan "Kode promo invalid" dan tidak ada diskon dari kode promo.  
b.	Pelanggan member mendapat tambahan diskon 10%.  
c.	Fungsi main menampilkan total harga, besar diskon, dan total yang harus dibayar.  
(Petunjuk: perhatikan urutan operasi perkalian dan pembagian pada tipe int agar hasil diskon tidak terpotong.)
**Jawab:**
```java
public static int hitungDiskon(int total, String kodePromo, boolean isMember) {
        int persen = 0;
        if (kodePromo.equals("DISKON50")) {
            persen = 50;
        } else if (kodePromo.equals("DISKON30")) {
            persen = 30;
        } else {
            System.out.println("Kode promo invalid");
        }
        if (isMember) {
            persen += 10;
        }
        return total * persen / 100;
    }

//main
System.out.print("Masukkan kode promo (DISKON50/DISKON30): ");
        String kode = sc.next();
        int diskon = hitungDiskon(totalBayar, kode, isMember);
        System.out.println("Total harga : Rp" + totalBayar);
        System.out.println("Diskon      : Rp" + diskon);
        System.out.println("Total bayar : Rp" + (totalBayar - diskon));
```

### 2.4 Percobaan 3
#### 2.4.1 Kode Program
[PengunjungCafe10.java](./PengunjungCafe10.java) 
#### 2.4.2 Output
![Hasil](./Screenshot%202026-11-27%20144447.png)
#### 2.4.3 Pertanyaan

1. Jelaskan arti penulisan parameter String... namaPengunjung pada Percobaan 4.   
Berapa banyak argumen yang boleh dikirim ke fungsi tersebut? Buktikan dengan memanggil daftarPengunjung() tanpa argumen: apakah program error saat kompilasi, error saat dijalankan, atau tetap berjalan? Bagaimana outputnya?     
**Jawab:** String... (varargs) berarti fungsi menerima 0 atau lebih argumen bertipe String, jadi jumlahnya bebas. Jika dipanggil daftarPengunjung() tanpa argumen, program tidak error, baik saat kompilasi maupun saat dijalankan. Outputnya hanya Daftar Nama Pengunjung: tanpa daftar nama, karena panjang array 0.
2. Di dalam fungsi, namaPengunjung diperlakukan sebagai array. Buktikan hal tersebut   
dengan dua cara berikut:    
a. Modifikasi fungsi daftarPengunjung menggunakan perulangan for-each.  
   ```java
    static void daftarPengunjung(String... namaPengunjung) {
        System.out.println("Daftar Nama Pengunjung:");
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }
   ```  
   b. Jalankan pemanggilan pada potongan kode berikut:   
    ```java
    String[] tamu = {"Ali","Budi","Citra"};
    daftarPengunjung(tamu);
    ```
    **daftarPengunjung(tamu); berjalan dan mencetak Ali, Budi, Citra.**

   Apa yang dapat disimpulkan tentang hubungan antara parameter varargs dan array?   
**Jawab:** parameter varargs pada dasarnya adalah array. Di dalam fungsi ia bisa memakai .length, indeks, dan for-each, dan dari luar ia bisa menerima array langsung.  
3. Ubah fungsi menjadi daftarPengunjung(int nomorMeja, String... 
namaPengunjung) sehingga dapat menampilkan nomor meja beserta daftar pengunjungnya. Kemudian coba ubah deklarasinya menjadi kedua bentuk berikut, lalu kompilasi:    
a. (String... namaPengunjung, int nomorMeja)   
b. (String... namaPengunjung, int... nomorMeja)   
Berdasarkan hasilnya, sebutkan dua aturan penulisan parameter varargs di Java.   
**Jawab:**   
a. error  
b. error  
Dua aturan varargs di Java:  
Varargs harus menjadi parameter paling akhir.  
Hanya boleh ada satu varargs dalam satu fungsi.  
4. Buat fungsi hitungTotalBelanja(int... harga) yang mengembalikan jumlah seluruh harga yang dikirimkan. Uji fungsi tersebut dengan 1, 3, dan 5 argumen, lalu 
tampilkan hasilnya di fungsi main.  
**Jawab:**   
```java
static int hitungTotalBelanja(int... harga) {
    int total = 0;
    for (int h : harga) {
        total += h;
    }
    return total;
}

public static void main(String[] args) {
    System.out.println(hitungTotalBelanja(15000));                            // 1 argumen: 15000
    System.out.println(hitungTotalBelanja(15000, 20000, 22000));              // 3 argumen: 57000
    System.out.println(hitungTotalBelanja(15000, 20000, 22000, 12000, 10000)); // 5 argumen: 79000
}
```

   
   
### 2.5 Percobaan 3
#### 2.5.1 Kode Program
[HitungBalok.java](./HitungBalok10.java) 
#### 2.5.2 Output
![Hasil](./Screenshot%202026-11-27%20153425.png)
#### 2.5.3 Pertanyaan
1. Jalankan program HitungBalokNoAbsen versi tanpa fungsi dan versi dengan fungsi menggunakan input panjang = 4, lebar = 3, dan tinggi = 5. Apakah outputnya sama?   
Uraikan urutan eksekusi pada versi dengan fungsi, mulai dari program dijalankan sampai luas persegi panjang dan volume balok tampil, termasuk saat fungsi hitungLuas dipanggil dari dalam hitungVolume.   
**jawab:**  
Dengan input p=4, l=3, t=5, output sama pada kedua versi: luas = 12 dan volume = 60.   
Urutan eksekusi versi dengan fungsi:
main dijalankan dan membaca p=4, l=3, t=5.
hitungLuas(p, l) dipanggil dengan pjg=4 dan lb=3, menghasilkan 12 yang disimpan ke L, lalu dicetak.
hitungVolume(t, p, l) dipanggil dengan tinggi=5, a=4, b=3.
Di dalamnya, hitungLuas(4, 3) dipanggil dan mengembalikan 12.
Nilai 12 dikalikan tinggi (5) menjadi 60, lalu dikembalikan ke main.
main mencetak volume 60.  

2. Perhatikan program berikut. Tanpa menjalankannya, tuliskan output program tersebut, lalu jalankan untuk memeriksa jawaban Anda.   
Jelaskan urutan pemanggilan fungsi yang terjadi pada baris 18 sampai 21.  
**jawab:**  
hasilnya:  
8 6 4 2   
3 1  
Penjelasan:  
Baris 18: kali2(3) menghasilkan 6, jadi a = 6.  
Baris 19: argumen kali2(1) dihitung lebih dulu (hasil 2), lalu tambah(6, 2) menghasilkan 8, jadi b = 8.  
Baris 20: cetak(8) mencetak 8, 6, 4, 2.  
Baris 21: fungsi dievaluasi dari dalam ke luar. -a = -6, tambah(8, -6) = 2, lalu + 1 = 3, sehingga cetak(3) mencetak 3, 1.  

3. Fungsi hitungVolume dideklarasikan dengan urutan parameter (int tinggi, int a, int b) dan dipanggil dengan hitungVolume(t, p, l). Jika pemanggilan diubah menjadi hitungVolume(p, l, t), apakah hasilnya berbeda? Mengapa?   
Berikan satu contoh fungsi lain yang hasilnya menjadi salah jika urutan argumennya tertukar. Apakah compiler dapat mendeteksi kesalahan tersebut? Bandingkan dengan pemanggilan Menu(true, "Andi") di Percobaan 2. 8 Dasar Pemrograman 2026  
**jawab:**  
Hasilnya tidak berbeda (tetap 60). Pada pemanggilan hitungVolume(p, l, t) nilainya masuk sebagai tinggi=4, a=3, b=5, sehingga 3×5×4 = 60. Hasilnya sama karena perkalian bersifat komutatif.  
Contoh fungsi yang hasilnya salah jika argumen tertukar: selisih(int a, int b) yang mengembalikan a - b. Pemanggilan selisih(10, 3) = 7, tetapi selisih(3, 10) = -7.  
Compiler tidak bisa mendeteksinya karena semua tipenya sama-sama int, sehingga ini menjadi kesalahan logika. Sebaliknya, Menu(true, "Andi") langsung error saat kompilasi karena tipenya (boolean dan String) tidak cocok dengan deklarasi.
4. Tambahkan fungsi hitungLuasPermukaanBalok(int p, int l, int t) yang memanfaatkan fungsi hitungLuas. Kemudian gunakan program tersebut untuk menghitung luas permukaan dan volume 3 balok dengan ukuran berbeda. Bandingkan jika hal yang sama dilakukan pada versi tanpa fungsi: versi mana yang kodenya lebih ringkas dan lebih mudah diperbaiki jika ada rumus yang salah? Jelaskan alasannya.   
**jawab:**  
```java
    static int hitungLuasPermukaanBalok(int p, int l, int t) {
        int hasil = 2 * (hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(l, t));
        return hasil;
    }

System.out.println("Balok 1: LP=" + hitungLuasPermukaanBalok(4, 3, 5) + ", V=" + hitungVol(5, 4, 3));
System.out.println("Balok 2: LP=" + hitungLuasPermukaanBalok(6, 2, 4) + ", V=" + hitungVol(4, 6, 2));
System.out.println("Balok 3: LP=" + hitungLuasPermukaanBalok(7, 5, 3) + ", V=" + hitungVol(3, 7, 5));
```  
Versi dengan fungsi lebih ringkas dan lebih mudah diperbaiki. Rumus ditulis sekali, jadi jika ada yang salah cukup memperbaiki satu tempat. Pada versi tanpa fungsi, rumus yang sama harus ditulis ulang untuk tiap balok (3 kali). Ini lebih panjang, dan ada risiko lupa memperbaiki salah satunya.

---
  
## 3. TUGAS
### 3.1 Tugas 1
#### 3.1.1 Kode Program  
[KubusLimas10.java](./KubusLimas10.java)
#### 3.1.2 Hasil Output
![hasil](./Screenshot%202026-11-29%20165047.png)
---
### 3.2 Tugas 2
#### 3.2.1 Kode Program  
[BankSampah10.java](./BankSampah10.java)
#### 3.2.2 Hasil Output
![hasil](./Screenshot%202026-11-29%20174206.png)
---
### 3.3 Tugas 3
#### 3.3.1 Kode Program 
[Tugas310.java](./Tugas310.java)
#### 3.3.2 Hasil Output 3a
![hasil](./Screenshot%202026-12-13%20155700.png)
#### 3.3.3 Hasil Output 3b
![hasil](./Screenshot%202026-12-13%20162317.png)
---