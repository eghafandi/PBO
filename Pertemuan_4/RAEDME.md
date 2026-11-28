# Week 4 – Function and Parameter

## Deskripsi
Pada pertemuan keempat mata kuliah Object Oriented Programming (OOP), materi yang dibahas adalah **Function and Parameter** dalam bahasa pemrograman Java. Materi ini menjelaskan cara membuat fungsi, memberikan parameter, memanggil fungsi, serta memahami jenis-jenis fungsi yang digunakan dalam sebuah program.

## Tujuan Pembelajaran
Setelah mempelajari materi ini, mahasiswa diharapkan mampu:
- Memahami konsep Function dan Parameter.
- Membuat fungsi menggunakan bahasa pemrograman Java.
- Memahami fungsi yang mengembalikan nilai (*returning value*) dan fungsi `void`.
- Memahami cara mengirimkan parameter ke dalam fungsi.
- Mengimplementasikan Function dan Parameter ke dalam aplikasi Java menggunakan NetBeans.

## Materi Pembelajaran

### 1. Pengertian Function
Function atau fungsi adalah sekumpulan perintah (*statements*) yang akan dijalankan ketika fungsi tersebut dipanggil pada bagian tertentu dalam program.

Fungsi digunakan agar kode program lebih terstruktur dan dapat digunakan kembali tanpa harus menulis perintah yang sama berulang kali.

### 2. Deklarasi Function
Dalam Java, fungsi dideklarasikan dengan struktur berikut:

```java
public static tipeData namaFungsi(parameter) {
    // perintah yang dijalankan
}
```

Keterangan:
- `public`: menentukan hak akses fungsi.
- `static`: memungkinkan fungsi dipanggil tanpa membuat objek terlebih dahulu.
- `tipeData`: menentukan jenis nilai yang dikembalikan oleh fungsi.
- `namaFungsi`: nama yang digunakan untuk memanggil fungsi.
- `parameter`: variabel yang menerima nilai dari pemanggil fungsi.
- `statements`: kumpulan perintah yang dijalankan oleh fungsi.

### 3. Jenis Function

**A. Function yang Mengembalikan Nilai (Returning Value)**

Fungsi ini menghasilkan nilai setelah selesai dijalankan. Nilai tersebut dikembalikan menggunakan keyword `return`.

Contoh:

```java
public static float area(float panjang, float lebar) {
    return panjang * lebar;
}
```

Cara memanggil fungsi:

```java
float luas = area(4, 5);
System.out.println("Luas: " + luas);
```

Hasilnya adalah 20 karena panjang dikalikan dengan lebar.

**B. Function yang Tidak Mengembalikan Nilai (Void)**

Fungsi `void` digunakan untuk menjalankan perintah tanpa menghasilkan nilai kembalian. Biasanya digunakan untuk menampilkan informasi atau menjalankan proses tertentu.

Contoh:

```java
public static void printHello(String username) {
    System.out.println("Hello World, " + username);
}
```

Cara memanggil fungsi:

```java
printHello("PBO");
```

Fungsi tersebut akan menampilkan pesan ke layar tanpa mengembalikan nilai.

### 4. Deklarasi dan Pemanggilan Fungsi pada Kelas
Dalam konsep OOP, fungsi didefinisikan di dalam sebuah kelas bersama dengan data yang dimiliki kelas tersebut.

Fungsi dapat dipanggil melalui objek yang memiliki fungsi tersebut. Komunikasi antarobjek melalui permintaan untuk menjalankan fungsi dikenal sebagai *message passing*.

### 5. Parameter Fungsi
Parameter merupakan variabel yang digunakan untuk menerima nilai ketika sebuah fungsi dipanggil.

Dalam materi ini, terdapat dua jenis parameter:

**A. Value Parameter**

Value parameter adalah parameter yang menerima salinan nilai dari variabel atau argumen yang dikirimkan.

Jika nilai parameter diubah di dalam fungsi, perubahan tersebut tidak memengaruhi variabel asli yang dikirimkan.

**B. Reference Parameter**

Reference parameter berkaitan dengan pengiriman lokasi atau referensi data, bukan sekadar salinan nilainya.

Menurut materi, reference parameter berguna untuk:
- Mengubah nilai dari parameter aktual.
- Mengembalikan lebih dari satu nilai.
- Mengirim data berukuran besar agar proses pengiriman lebih hemat memori.

Materi juga menjelaskan bahwa dalam Java, tipe data primitif dikirimkan berdasarkan nilai (*pass by value*). Untuk objek, Java juga tetap menggunakan mekanisme *pass by value*, tetapi nilai yang disalin adalah referensi objek.

### 6. Fungsi Rekursif
Fungsi rekursif adalah fungsi yang memanggil dirinya sendiri untuk menyelesaikan suatu proses.

Rekursif dapat digunakan untuk beberapa kebutuhan, seperti pengurutan data dan menghitung faktorial.

Contoh konsep faktorial:

```text
n! = n × (n-1) × (n-2) × ... × 1
```

Contoh implementasi:

```java
public static int faktorial(int n) {
    if (n <= 1) {
        return 1;
    }
    return n * faktorial(n - 1);
}
```

Fungsi tersebut akan terus memanggil dirinya sendiri sampai mencapai kondisi berhenti, yaitu ketika `n` bernilai 1 atau kurang.

## Praktik dan Tugas
Pada pertemuan ini, mahasiswa diminta untuk melanjutkan program atau proyek yang telah dibuat pada pertemuan sebelumnya.


## Kesimpulan
Function dan Parameter merupakan bagian penting dalam pemrograman Java. Fungsi membantu membuat kode lebih terstruktur dan dapat digunakan kembali, sedangkan parameter memungkinkan fungsi menerima data dari bagian program lain. Dengan memahami returning value, void, parameter, dan rekursif, program dapat dibuat lebih rapi dan mudah dikembangkan.

- Mata Kuliah: Object Oriented Programming
- Pertemuan: 4
- Materi: Function and Parameter
