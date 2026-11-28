# Week 6 – Implementation Encapsulation in Case Study

## Deskripsi
Pada pertemuan keenam mata kuliah Object Oriented Programming (OOP), materi berfokus pada penerapan konsep **Encapsulation** ke dalam program Java. Materi ini merupakan lanjutan dari pertemuan sebelumnya, yaitu dengan membuat class yang memiliki atribut private serta method getter dan setter untuk mengatur dan mengambil data.

Contoh penerapannya menggunakan beberapa class untuk menghitung luas bangun datar, seperti segitiga, persegi panjang, dan lingkaran.

## Tujuan Pembelajaran
Setelah mempelajari materi ini, mahasiswa diharapkan mampu:
- Mengimplementasikan konsep encapsulation ke dalam program Java.
- Membuat atribut class dengan access modifier `private`.
- Membuat method setter untuk mengatur nilai atribut.
- Membuat method getter untuk mengambil atau menghitung nilai.
- Menggunakan beberapa class dan objek dalam satu program.

## Materi Pembelajaran

### 1. Penerapan Encapsulation pada Class
Dalam penerapan encapsulation, setiap atribut pada class dibuat menggunakan access modifier `private` agar tidak dapat diakses secara langsung dari luar class.

Untuk mengakses atau mengubah atribut tersebut, digunakan method getter dan setter yang memiliki access modifier `public`.

Contoh:

```java
public class Mahasiswa {
    private String nama;

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getNama() {
        return this.nama;
    }
}
```

Pada contoh tersebut:
- `nama` merupakan atribut private.
- `setNama()` digunakan untuk mengubah nilai nama.
- `getNama()` digunakan untuk mengambil nilai nama.

### 2. Implementasi Class Luas Segitiga
Class `LuasSegitiga` digunakan untuk menghitung luas segitiga dengan atribut alas, tinggi, dan luas.

Atribut dibuat private, kemudian nilai alas dan tinggi diatur menggunakan setter. Method getter digunakan untuk menghitung luas segitiga.

Rumus yang digunakan:

```text
Luas = 0.5 × alas × tinggi
```

### 3. Implementasi Class Persegi Panjang
Class `PersegiPanjang` digunakan untuk menghitung luas persegi panjang.

Atribut yang digunakan:
- `panjang`
- `lebar`
- `luas`

Nilai panjang dan lebar diatur melalui setter, sedangkan getter digunakan untuk menghitung luas.

Rumus yang digunakan:

```text
Luas = panjang × lebar
```

### 4. Implementasi Class Luas Lingkaran
Class `LuasLingkaran` digunakan untuk menghitung luas lingkaran.

Atribut yang digunakan:
- `jariJari`
- `luas`

Setter digunakan untuk mengatur nilai jari-jari, sedangkan getter digunakan untuk menghitung luas lingkaran.

Rumus yang digunakan:

```text
Luas = π × r²
```

Dalam Java, perhitungan dapat menggunakan `Math.PI` dan `Math.pow()`.

### 5. Penggunaan Class Main
Class `Main` digunakan sebagai tempat menjalankan program dan memanggil class-class yang sudah dibuat.

Pada contoh dalam materi, program melakukan beberapa proses:
- Membuat objek dari class `LuasSegitiga`.
- Mengatur nilai alas dan tinggi menggunakan setter.
- Mengambil hasil luas menggunakan getter.
- Membuat objek dari class `PersegiPanjang` dan menghitung luasnya.
- Membuat objek dari class `LuasLingkaran` dan menghitung luasnya.
- Menjumlahkan hasil perhitungan luas dan menampilkan hasilnya ke layar.

Dengan cara ini, setiap class memiliki tugas masing-masing dan data di dalamnya tetap terlindungi.


## Kesimpulan
Implementasi encapsulation membantu mengatur dan melindungi data dalam program Java. Dengan menggunakan atribut private serta method getter dan setter, data tidak dapat diakses secara langsung dari luar class. Contoh perhitungan luas segitiga, persegi panjang, dan lingkaran menunjukkan bahwa konsep encapsulation dapat diterapkan pada berbagai kebutuhan program.
