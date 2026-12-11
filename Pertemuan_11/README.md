
# Soal 1 — Tebak Output (Try, Catch, Finally)

## Pertanyaan
Perhatikan potongan kode berikut. Tuliskan output lengkap yang akan muncul di console saat program dijalankan, lalu jelaskan singkat apakah baris "B" ikut tercetak atau tidak beserta alasannya.

## Kode Program

```java
public class Soal1 {
    public static void main(String[] args) {
        int[] angka = {10, 20, 30};

        try {
            System.out.println("A");
            System.out.println(angka[3]);
            System.out.println("B");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("C");
        } finally {
            System.out.println("D");
        }

        System.out.println("E");
    }
}
```

## Output Program

```text
A
C
D
E
```

## Penjelasan

1. **A** dicetak karena perintah pertama dalam blok `try` berhasil dijalankan.
2. Program mengalami error saat mengakses `angka[3]` karena indeks array hanya tersedia dari `0` sampai `2`.
3. **C** dicetak karena exception ditangkap oleh blok `catch`.
4. **D** dicetak karena blok `finally` tetap dijalankan meskipun terjadi exception.
5. **E** dicetak karena program melanjutkan perintah setelah blok `try-catch-finally`.

## apakah baris "B" ikut tercetak atau tidak?

Tidak. Huruf **B ngga tercetak** karena program mengalami exception ketika mengakses `angka[3]`. Setelah exception terjadi, program langsung berpindah ke blok `catch`, sehingga perintah berikutnya di dalam blok `try` dilewati.

# Soal 2 — Identifikasi Jenis Exception

## Pertanyaan

Sebutkan nama class Exception di Java yang akan muncul pada masing-masing potongan kode berikut:

1. `int hasil = 15 / 0;`
2. `String nama = null; System.out.println(nama.length());`
3. `int nilai = Integer.parseInt("sepuluh");`
4. `int[] data = {1, 2}; System.out.println(data[5]);`

## Jawaban:

### 1. ArithmeticException

```java
int hasil = 15 / 0;
```

Terjadi karena program melakukan operasi pembagian dengan angka nol. Dalam Java, pembagian bilangan integer dengan nol akan menghasilkan `ArithmeticException`.

### 2. NullPointerException

```java
String nama = null;
System.out.println(nama.length());
```

Terjadi karena program mencoba memanggil method `length()` pada variabel `nama` yang memiliki nilai `null`.

### 3. NumberFormatException

```java
int nilai = Integer.parseInt("sepuluh");
```

Terjadi karena teks `"sepuluh"` bukan angka yang valid sehingga tidak dapat dikonversi menjadi tipe data `int`.

### 4. ArrayIndexOutOfBoundsException

```java
int[] data = {1, 2};
System.out.println(data[5]);
```
Terjadi karena program mencoba mengakses indeks array `5`, sedangkan array hanya memiliki dua elemen dengan indeks `0` dan `1`.


# Soal 3 — Cari dan Perbaiki Bug (Debugging)

## Pertanyaan

Kode di bawah ini bermaksud meminta input umur berupa angka secara berulang sampai valid. Namun terdapat 2 kesalahan pada kode tersebut. Temukan keduanya, jelaskan penyebabnya, lalu tulis versi perbaikannya.

```java
while (true) {
    try {
        System.out.print("Masukkan umur: ");
        int umur = sc.nextInt();
        System.out.println("Umur: " + umur);
        break;
    } catch (Exception e) {
        System.out.println("Terjadi error lain.");
    } catch (InputMismatchException e) {
        System.out.println("Harus berupa angka!");
    }
}
```


### Kesalahan Pertama: Urutan Catch Salah

```java
catch (Exception e) {
    System.out.println("Terjadi error lain.");
} catch (InputMismatchException e) {
    System.out.println("Harus berupa angka!");
}
```

**Penyebab:**

`Exception` merupakan superclass dari `InputMismatchException`. Jika `catch (Exception e)` diletakkan lebih dahulu, maka `InputMismatchException` tidak dapat ditangani oleh blok `catch` berikutnya.

**Perbaikan:**

Letakkan `InputMismatchException` terlebih dahulu, kemudian `Exception`.

### Kesalahan Kedua: Input yang Salah Tidak Dibersihkan

**Penyebab:**

Ketika pengguna memasukkan huruf atau teks, Scanner akan menghasilkan `InputMismatchException`. Input yang salah masih tertinggal di dalam Scanner sehingga dapat menyebabkan error berulang kali.

**Perbaikan:**

Tambahkan `sc.next()` di dalam blok `catch` untuk membuang input yang tidak valid.

## Kode Program Setelah Diperbaiki

```java
import java.util.Scanner;
import java.util.InputMismatchException;

public class Soal3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan umur: ");
                int umur = sc.nextInt();

                System.out.println("Umur: " + umur);
                break;

            } catch (InputMismatchException e) {
                System.out.println("Harus berupa angka!");
                sc.next();

            } catch (Exception e) {
                System.out.println("Terjadi error lain.");
            }
        }

        sc.close();
    }
}
```

## Contoh Output Program

```text
Masukkan umur: abc
Harus berupa angka!
Masukkan umur: halo
Harus berupa angka!
Masukkan umur: 20
Umur: 20
```


# Soal 4 — Penggunaan `throw` dan `throws`

## 1. Pertanyaan
Buatlah sebuah method public static void tarikSaldo(int saldo, int jumlah) throws Exception dengan ketentuan:

Jika jumlah <= 0, lempar exception dengan pesan "Jumlah penarikan harus lebih dari 0".
Jika jumlah > saldo, lempar exception dengan pesan "Saldo tidak mencukupi".
Jika valid, tampilkan "Penarikan berhasil. Sisa saldo: " + (saldo - jumlah).
Kemudian panggil method tersebut dari main() di dalam blok try-catch (uji dengan kasus gagal, misalnya tarikSaldo(50000, 100000)) dan tampilkan pesan error menggunakan e.getMessage().
## 2. Kode Program

```java
public class Soal4 {

    public static void tarikSaldo(int saldo, int jumlah) throws Exception {

        if (jumlah <= 0) {
            throw new Exception("Jumlah penarikan harus lebih dari 0");
        }

        if (jumlah > saldo) {
            throw new Exception("Saldo tidak mencukupi");
        }

        System.out.println("Penarikan berhasil. Sisa saldo: " + (saldo - jumlah));
    }

    public static void main(String[] args) {
        try {
            tarikSaldo(50000, 100000);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
```

## 3. Output Program

```text
Error: Saldo tidak mencukupi
```

# Soal 5 — Praktik Ngoding (Multi-catch + Loop + finally)

## Pertanyaan

Buat program Java sederhana yang meminta user memasukkan dua bilangan bulat a dan b melalui Scanner, lalu menampilkan hasil pembagian a / b. Ketentuan:

Tangani jika user memasukkan bukan angka (InputMismatchException).
Tangani jika b bernilai 0 (ArithmeticException).
Gunakan while (true) agar user diminta mengulang input sampai pembagian berhasil.
Gunakan blok finally untuk mencetak "--- Proses pengecekan selesai ---" pada setiap percobaan.

## 2. Kode Program

```java
import java.util.Scanner;
import java.util.InputMismatchException;

public class Soal5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan bilangan a: ");
                int a = sc.nextInt();

                System.out.print("Masukkan bilangan b: ");
                int b = sc.nextInt();

                int hasil = a / b;

                System.out.println("Hasil pembagian: " + hasil);
                break;

            } catch (InputMismatchException e) {
                System.out.println("Error: Input harus berupa angka!");
                sc.nextLine();

            } catch (ArithmeticException e) {
                System.out.println("Error: Tidak bisa membagi dengan nol!");

            } finally {
                System.out.println("--- Proses pengecekan selesai ---");
            }
        }

        sc.close();
    }
}
```

## 3. Contoh Output Program

### Percobaan Pertama; Input Bukan Angka

```text
Masukkan bilangan a: abc
Error: Input harus berupa angka!
--- Proses pengecekan selesai ---
```

### Percobaan Kedua; Pembagian dengan Nol

```text
Masukkan bilangan a: 10
Masukkan bilangan b: 0
Error: Tidak bisa membagi dengan nol!
--- Proses pengecekan selesai ---
```

### Percobaan Ketiga; Pembagian Berhasil

```text
Masukkan bilangan a: 10
Masukkan bilangan b: 2
Hasil pembagian: 5
--- Proses pengecekan selesai ---
```

