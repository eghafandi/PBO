# Control Statement

## 📌 Deskripsi
Pertemuan ketiga mata kuliah **Object Oriented Programming (OOP)**. Pada pertemuan ini, kita mempelajari Control Statement dalam bahasa pemrograman Java.

Control Statement digunakan untuk mengatur alur jalannya program berdasarkan kondisi tertentu. Dengan fitur ini, program bisa menentukan perintah mana yang akan dijalankan sesuai dengan kondisi yang diberikan.

## 🎯 Tujuan Pembelajaran
Setelah mempelajari materi ini, diharapkan dapat:
- Memahami konsep Control Statement dalam Java.
- Mengetahui penggunaan percabangan atau pemilihan kondisi.
- Memahami penggunaan `if`, `if-else`, dan `else-if`.
- Memahami penggunaan `switch-case` dan `break`.
- Mampu menerapkan Control Statement ke dalam program Java menggunakan NetBeans.

## 📚 Materi Pembelajaran

### 1. Pengertian Control Statement
Control Statement adalah pernyataan yang digunakan untuk mengatur jalannya program berdasarkan kondisi tertentu.

Dengan Control Statement, program dapat memilih perintah yang akan dijalankan sesuai hasil dari suatu kondisi.

Dalam Java, pengaturan alur program menggunakan percabangan dapat dilakukan dengan `if-else` maupun `switch-case`.

### 2. Percabangan IF
IF merupakan pernyataan yang digunakan untuk menjalankan perintah jika suatu kondisi bernilai benar (`true`).

Terdapat beberapa jenis percabangan IF:

**a. IF Satu Kondisi**

Digunakan ketika hanya ada satu kondisi yang perlu diperiksa.

Contoh:

```java
int nilai = 80;

if (nilai >= 75) {
    System.out.println("Selamat, kamu lulus!");
}
```

Jika nilai memenuhi kondisi, program akan menampilkan pesan. Jika tidak, program akan melewati perintah tersebut.

**b. IF-ELSE (Dua Kondisi)**

Digunakan ketika terdapat dua kemungkinan hasil, yaitu kondisi benar atau kondisi salah.

Contoh:

```java
int nilai = 60;

if (nilai >= 75) {
    System.out.println("Lulus");
} else {
    System.out.println("Tidak Lulus");
}
```

**c. IF-ELSE IF (Tiga Kondisi atau Lebih)**

Digunakan ketika program harus memeriksa beberapa kondisi secara berurutan.

Contoh:

```java
int nilai = 85;

if (nilai >= 90) {
    System.out.println("Grade A");
} else if (nilai >= 80) {
    System.out.println("Grade B");
} else {
    System.out.println("Grade C");
}
```

Program akan memeriksa kondisi dari atas ke bawah. Jika salah satu kondisi sudah terpenuhi, perintah pada kondisi tersebut akan dijalankan.

### 3. SWITCH-CASE
Switch merupakan alternatif percabangan yang digunakan untuk memilih beberapa perintah berdasarkan nilai dari suatu ekspresi.

Contoh:

```java
int hari = 2;

switch (hari) {
    case 1:
        System.out.println("Senin");
        break;
    case 2:
        System.out.println("Selasa");
        break;
    case 3:
        System.out.println("Rabu");
        break;
    default:
        System.out.println("Hari tidak ditemukan");
}
```

Pada contoh tersebut, program akan menampilkan Selasa karena nilai variabel `hari` adalah 2.

**Bagian penting dalam Switch:**
- `switch`: Memulai proses pemilihan kondisi.
- `case`: Menentukan nilai yang akan diperiksa.
- `break`: Menghentikan eksekusi agar tidak lanjut ke case berikutnya.
- `default`: Dijalankan jika tidak ada case yang sesuai.

### 4. Penggunaan BREAK
Break merupakan pernyataan yang digunakan untuk menghentikan atau keluar dari suatu blok program tertentu.

Dalam materi ini, break memiliki beberapa kegunaan:
- Menghentikan urutan pernyataan dalam switch.
- Keluar dari sebuah perulangan (loop).
- Digunakan sebagai pengganti bentuk penggunaan goto dalam konteks tertentu.

### 5. Pernyataan RETURN
Return merupakan pernyataan kontrol yang digunakan untuk mengembalikan nilai dari sebuah method.

Return juga dapat digunakan untuk mengakhiri eksekusi sebuah method.

Contoh:

```java
public static int tambah(int a, int b) {
    return a + b;
}
```

Method tersebut akan mengembalikan hasil penjumlahan dari dua bilangan. :)
