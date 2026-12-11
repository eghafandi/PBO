# Data Type, Variable, Method and Expression

## 📌 Deskripsi
Rangkuman materi pertemuan ke-2 mata kuliah **Object Oriented Programming (OOP)**. Pada pertemuan ini, kita mempelajari dasar-dasar pemrograman Java, mulai dari tipe data, variabel, method, hingga ekspresi dan berbagai jenis operator yang digunakan dalam program.

Materi ini menjadi dasar untuk membuat program Java yang lebih terstruktur dan memahami bagaimana data diproses di dalam sebuah program.

## 🎯 Tujuan Pembelajaran
Setelah mempelajari materi ini, diharapkan dapat:
- Memahami pengertian tipe data, variabel, method, dan ekspresi.
- Mengetahui jenis-jenis tipe data dalam Java.
- Memahami aturan penamaan dan penggunaan variabel.
- Mengetahui cara membuat dan memanggil method.
- Memahami penggunaan operator dalam ekspresi Java.
- Mampu menerapkan materi tersebut menggunakan NetBeans Java.

## 📚 Materi Pembelajaran

### 1. Tipe Data (Data Type)
Tipe data merupakan klasifikasi nilai yang digunakan oleh variabel agar program dapat mengenali jenis data yang disimpan.

Beberapa tipe data yang tersedia dalam Java:

| Tipe Data | Kegunaan |
|---|---|
| boolean | Menyimpan nilai true atau false |
| char | Menyimpan satu karakter |
| byte | Menyimpan bilangan bulat berukuran kecil |
| short | Menyimpan bilangan bulat |
| int | Menyimpan bilangan bulat |
| long | Menyimpan bilangan bulat berukuran besar |
| float | Menyimpan bilangan desimal |
| double | Menyimpan bilangan desimal dengan presisi lebih tinggi |

### 2. Variabel (Variable)
Variabel merupakan lokasi memori yang digunakan untuk menyimpan suatu nilai. Nilai tersebut bisa diubah sesuai kebutuhan program.

Contoh deklarasi variabel Java:

```java
int umur = 19;
String nama = "Egha";
double nilai = 85.5;
```

**Aturan penamaan variabel:**
- Karakter pertama harus berupa huruf atau garis bawah (_).
- Karakter berikutnya boleh berupa huruf, angka, atau garis bawah.
- Tidak boleh menggunakan spasi.
- Tidak boleh diawali dengan angka.
- Huruf besar dan kecil dibedakan (case sensitive).

Contoh penamaan yang benar:
- `_nama`
- `alamat`
- `Alamat2`

Contoh penamaan yang salah:
- `nama mahasiswa` (mengandung spasi).
- `2alamat` (diawali angka).
- `alamat-alamat` (menggunakan tanda penghubung).

### 3. Method
Method adalah blok kode program yang dibuat untuk menjalankan tugas tertentu. Method dapat dipanggil ketika dibutuhkan sehingga kode program tidak perlu ditulis berulang kali.

Dalam Java, program mulai dijalankan melalui method `main()`.

Contoh:

```java
public class ContohMethod {

    static void tampilkanPesan() {
        System.out.println("Belajar Java");
    }

    public static void main(String[] args) {
        tampilkanPesan();
    }
}
```

Java juga menyediakan method bawaan, salah satunya dari class `Math`.

Beberapa contoh method Math:

| Method | Kegunaan |
|---|---|
| Math.abs(x) | Menghasilkan nilai mutlak |
| Math.ceil(x) | Membulatkan ke atas |
| Math.round(x) | Membulatkan ke bilangan terdekat |
| Math.sin(x) | Menghitung nilai sinus |

### 4. Ekspresi, Operator, dan Operand
Ekspresi merupakan kombinasi nilai, variabel, dan operator yang digunakan untuk menghasilkan suatu nilai.

Contoh:

```java
int hasil = 5 + 7 - 2;
```

Pada contoh tersebut:
- **Ekspresi:** `5 + 7 - 2`
- **Operator:** `+` dan `-`
- **Operand:** `5`, `7`, dan `2`

### 5. Jenis-Jenis Operator

**a. Arithmetic Operator (Operator Aritmatika)**

Digunakan untuk melakukan perhitungan matematika.

| Operator | Fungsi | Contoh |
|---|---|---|
| + | Penjumlahan | 4 + 3 = 7 |
| - | Pengurangan | 5 - 4 = 1 |
| * | Perkalian | 4 * 2 = 8 |
| / | Pembagian | 9 / 2 = 4 |
| % | Sisa hasil bagi | 7 % 2 = 1 |

**b. Assignment Operator (Operator Penugasan)**

Digunakan untuk memberikan atau mengubah nilai variabel.

| Operator | Fungsi |
|---|---|
| = | Memberikan nilai |
| += | Menambahkan nilai |
| -= | Mengurangi nilai |
| /= | Membagi nilai |
| %= | Mengambil sisa hasil bagi |

Contoh:

```java
int x = 10;
x += 5;
// Hasil x = 15
```

**c. Comparison Operator (Operator Perbandingan)**

Digunakan untuk membandingkan dua nilai dan menghasilkan nilai `true` atau `false`.

| Operator | Fungsi |
|---|---|
| == | Sama dengan |
| != | Tidak sama dengan |
| < | Kurang dari |
| > | Lebih dari |
| <= | Kurang dari atau sama dengan |
| >= | Lebih dari atau sama dengan |

**d. Logic Operator (Operator Logika)**

Digunakan untuk menggabungkan beberapa kondisi.

| Operator | Fungsi |
|---|---|
| && | AND |
| \|\| | OR |
| ^ | XOR |
| ! | NOT |

### 6. Statement dan Text Displaying
Statement merupakan instruksi yang digunakan untuk menjalankan operasi dalam program Java. Setiap statement umumnya diakhiri dengan tanda titik koma (`;`).

Java memiliki beberapa perintah untuk menampilkan output:

```java
System.out.println("Hello World");
System.out.print("Belajar Java");
System.out.printf("Nilai: %d", 100);
```

Perbedaannya:
- `println()` menampilkan teks dan pindah ke baris baru.
- `print()` menampilkan teks tanpa pindah baris.
- `printf()` menampilkan teks dengan format tertentu.

### 7. Escape Sequences
Escape sequence merupakan karakter khusus yang diawali dengan tanda backslash (`\`).

| Escape Sequence | Kegunaan |
|---|---|
| \n | Pindah baris |
| \t | Memberikan tab |
| \f | Form feed |
| \b | Backspace |
| \\ | Menampilkan backslash |
| \" | Menampilkan tanda kutip |

### 8. Separator
Separator digunakan untuk memisahkan bagian-bagian dalam kode program Java.

Beberapa separator yang umum digunakan:
- `()` untuk parameter method atau ekspresi.
- `{}` untuk membuat blok program.
- `[]` untuk deklarasi dan akses array.
- `;` untuk mengakhiri statement.
- `,` untuk memisahkan variabel atau parameter.
- `.` untuk mengakses anggota class atau objek.

## 📝 Kesimpulan
Pada pertemuan kedua ini, kita mempelajari dasar penggunaan tipe data, variabel, method, dan ekspresi dalam Java. Keempat materi tersebut merupakan bagian penting dalam pembuatan program karena digunakan untuk menyimpan data, mengolah nilai, menjalankan perintah, dan melakukan perhitungan.

Dengan memahami materi ini, kita sudah memiliki dasar untuk membuat program Java sederhana dan mulai mengembangkan ide project yang akan dilanjutkan pada pertemuan berikutnya.

---

**Materi:** Data Type, Variable, Method and Expression  
**Pertemuan 2**
