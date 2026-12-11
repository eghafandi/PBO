# Week 5 – Encapsulation (Concept)

## Deskripsi
Pada pertemuan kelima mata kuliah Object Oriented Programming (OOP), materi yang dibahas adalah **Encapsulation** atau enkapsulasi. Materi ini menjelaskan proses pembungkusan data dan method dalam sebuah class serta cara melindungi data agar tidak bisa diakses atau diubah secara sembarangan dari luar class.

## Tujuan Pembelajaran
Setelah mempelajari materi ini, mahasiswa diharapkan mampu:
- Memahami konsep Encapsulation dalam OOP.
- Memahami hubungan antara class, object, dan encapsulation.
- Memahami penggunaan access modifier.
- Memahami fungsi getter dan setter.
- Memahami cara menerapkan encapsulation dalam pemrograman Java menggunakan NetBeans.

## Materi Pembelajaran

### 1. Pengertian Encapsulation
Encapsulation atau enkapsulasi adalah proses pembungkusan data dan method dalam sebuah class. Konsep ini juga dikenal sebagai *information hiding*, yaitu menyembunyikan detail data atau proses agar tidak dapat diakses secara langsung oleh bagian luar class.

Tujuan utamanya adalah melindungi data dan memberikan batasan akses pada sebuah class.

### 2. Pengertian Class dan Object
**Class** adalah blueprint atau cetak biru yang digunakan untuk membuat objek. Class mendefinisikan variabel dan method yang dimiliki oleh objek.

- Variabel menunjukkan status atau data.
- Method menunjukkan perilaku atau fungsi.

**Object** adalah hasil dari sebuah class yang berisi variabel dan method terkait.

### 3. Abstraction
Abstraction adalah konsep menyederhanakan sesuatu dengan menampilkan bagian yang penting saja tanpa harus mengetahui detail proses di dalamnya.

Contohnya seperti menggunakan iPod. Pengguna cukup mengetahui fungsi tombol dan layar tanpa harus memahami komponen elektronik di dalam perangkat tersebut.

### 4. Konsep Encapsulation
Encapsulation menyembunyikan detail implementasi dari pengguna atau bagian luar program.

Beberapa tujuan encapsulation:
- Memisahkan tampilan luar atau perilaku objek dari keadaan internalnya.
- Melindungi integritas data objek.
- Membatasi akses terhadap variabel dalam class.

Untuk menerapkan encapsulation, terdapat dua langkah utama:
- Mendeklarasikan atribut atau variabel sebagai `private`.
- Menyediakan method publik `getter` dan `setter` untuk mengambil serta memperbarui nilai variabel tersebut.

### 5. Access Modifier
Access modifier digunakan untuk mengatur hak akses terhadap variabel dan method dalam sebuah class.

Terdapat tiga jenis access modifier yang dibahas:

**A. Private**
- Hanya dapat diakses dari dalam class yang memilikinya.
- Biasanya digunakan untuk melindungi atribut.

**B. Protected**
- Dapat diakses oleh class itu sendiri dan class turunannya.

**C. Public**
- Dapat diakses dari berbagai bagian program, baik class yang memiliki hubungan turunan maupun yang tidak.

### 6. Getter dan Setter
Getter dan setter merupakan method yang digunakan untuk mengakses dan mengubah nilai variabel yang bersifat private.

**Getter**
- Digunakan untuk mengambil atau membaca nilai variabel.
- Biasanya menggunakan keyword `return`.

**Setter**
- Digunakan untuk mengatur atau memperbarui nilai variabel.
- Biasanya menerima parameter untuk menentukan nilai baru.

### 7. Constructor
Constructor adalah fungsi khusus dalam sebuah class yang digunakan untuk melakukan inisialisasi anggota atau data suatu objek.

Ciri-ciri constructor:
- Nama constructor harus sama dengan nama class.
- Constructor tidak memiliki tipe pengembalian (*return type*).

### 8. Manfaat Encapsulation
Beberapa manfaat penggunaan encapsulation adalah:
- Memberikan kontrol yang lebih baik terhadap atribut dan method dalam class.
- Atribut dapat dibuat hanya bisa dibaca (*read-only*) dengan getter saja.
- Atribut dapat dibuat hanya bisa diperbarui (*write-only*) dengan setter saja.
- Membuat program lebih fleksibel karena perubahan pada satu bagian kode tidak selalu memengaruhi bagian lainnya.
- Meningkatkan keamanan data.


## Kesimpulan
Encapsulation merupakan salah satu konsep penting dalam OOP yang berfungsi untuk melindungi data dalam sebuah class. Dengan menggunakan access modifier, getter, dan setter, akses terhadap data dapat diatur dengan lebih baik. Konsep ini juga membuat program menjadi lebih aman, terstruktur, dan mudah dikembangkan.
