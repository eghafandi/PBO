# Pertemuan 8-9: Inheritance


## Apa Itu Inheritance?
**Inheritance** (pewarisan) adalah fitur utama OOP yang bikin kita bisa bikin *class* baru berdasarkan *class* yang udah ada sebelumnya. Dengan mekanisme ini, *class* baru bisa langsung pakai ulang atribut dan *method* dari *class* asalnya, sekaligus nambahin atribut atau *method* baru sesuai kebutuhan.

### Istilah Penting
* **Superclass (Kelas Induk / Dasar):** *Class* asal yang atribut dan *method*-nya diwariskan ke *class* lain.
* **Subclass (Kelas Anak / Turunan):** *Class* baru yang mewarisi fitur dari *superclass* pakai kata kunci `extends` (atau `implements` untuk *interface*).

## Kenapa Butuh Inheritance di Java?
* **Code Reusability (Kegunaan Ulang Kode):** Kode umum cukup ditulis sekali di *superclass*, lalu *subclass* tinggal pakai tanpa nulis ulang.
* **Method Overriding:** *Subclass* bisa menimpa/mengganti isi *method* milik *superclass* yang namanya sama. Ini jadi salah satu cara Java jalanin *Runtime Polymorphism*.
* **Abstraction:** Fokus nunjukin fungsionalitas utama tanpa harus ngasih lihat semua detailnya ke pengguna.

## 5 Tipe Inheritance di Java

1. **Single Inheritance**
   Satu *subclass* diturunkan langsung dari satu *superclass*.
2. **Multilevel Inheritance**
   Pewarisan berantai: *subclass* diturunkan dari *superclass*, lalu *subclass* itu jadi induk lagi buat *class* di bawahnya.
3. **Hierarchical Inheritance**
   Satu *superclass* punya beberapa *subclass* sekaligus
4. **Multiple Inheritance**
   Satu *subclass* mewarisi sifat dari lebih dari satu induk. Java **nggak mendukung** *multiple inheritance* langsung antar-`class`, tapi bisa diakali lewat `interface`).
5. **Hybrid Inheritance**
   Gabungan dari dua jenis *inheritance* atau lebih (misalnya kombinasi *hierarchical* dan *multilevel*).
