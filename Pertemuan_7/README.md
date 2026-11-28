# Week 7 – Memory Management

## Deskripsi
Pada pertemuan ketujuh mata kuliah Object Oriented Programming (OOP), materi yang dibahas adalah **Memory Management** dalam bahasa pemrograman Java. Materi ini menjelaskan bagaimana Java mengatur penggunaan memori ketika program dijalankan, termasuk penyimpanan variabel, objek, dan proses pemanggilan method.

Selain itu, materi ini membahas pembagian memori seperti *Call Stack* dan *Heap*, proses pembuatan objek, serta pengelolaan memori secara otomatis menggunakan Garbage Collection.

## Tujuan Pembelajaran
Setelah mempelajari materi ini, mahasiswa diharapkan mampu:
- Memahami konsep Memory Management dalam Java.
- Mengetahui pembagian memori pada program Java.
- Memahami cara kerja Call Stack dan Heap.
- Memahami proses Call Frame ketika sebuah method dipanggil.
- Memahami perbedaan penyimpanan variabel sederhana dan variabel referensi.
- Memahami proses alokasi dan deallocation memori.
- Mengimplementasikan Memory Management ke dalam aplikasi Java menggunakan NetBeans.

## Materi Pembelajaran

### 1. Pengertian Memory Management
Memory Management adalah proses pengelolaan memori yang digunakan oleh program ketika dijalankan. Memori digunakan untuk menyimpan data, variabel, objek, dan informasi yang dibutuhkan selama program berjalan.

Dalam Java, pengelolaan memori dilakukan secara otomatis oleh sistem, sehingga programmer tidak perlu mengatur seluruh proses alokasi dan penghapusan memori secara manual.

### 2. Memory Allocation in Java
Memory Allocation adalah proses penyediaan ruang memori untuk menyimpan informasi yang dibutuhkan oleh program.

Ketika program dijalankan, Java menggunakan beberapa area memori untuk menyimpan:
- Class dan interface.
- Object atau objek.
- Variabel.
- Informasi method yang sedang dijalankan.

Secara umum, materi membahas dua bagian utama, yaitu **Call Stack** dan **Heap**.

### 3. Call Stack (Runtime Stack)
Call Stack atau Runtime Stack merupakan area memori yang digunakan untuk menyimpan informasi selama sebuah method dijalankan.

Informasi yang terdapat dalam Call Stack antara lain:
- Local variables atau variabel lokal.
- Formal parameters atau parameter method.
- Return value atau nilai yang dikembalikan.
- Informasi mengenai lokasi program untuk melanjutkan eksekusi setelah method selesai.

Ketika sebuah method dipanggil, sistem akan membuat Call Frame baru dan memasukkannya ke dalam Call Stack.

