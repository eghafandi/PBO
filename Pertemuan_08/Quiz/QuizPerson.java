package Pertemuan_08.Quiz;

// Super Class
class Person {
    String nama;
    int umur;

    Person(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
    }

    void tampilData() {
        System.out.println("Nama  : " + nama);
        System.out.println("Umur  : " + umur);
    }
}

// Sub Class 1
class Student extends Person {
    String nim;
    String jurusan;

    Student(String nama, int umur, String nim, String jurusan) {
        super(nama, umur);
        this.nim = nim;
        this.jurusan = jurusan;
    }

    void tampilStudent() {
        tampilData();
        System.out.println("NIM   : " + nim);
        System.out.println("Prodi : " + jurusan);
    }
}

// Sub Class 2
class Teacher extends Person {
    String nidn;
    String mataKuliah;

    Teacher(String nama, int umur, String nidn, String mataKuliah) {
        super(nama, umur);
        this.nidn = nidn;
        this.mataKuliah = mataKuliah;
    }

    void tampilTeacher() {
        tampilData();
        System.out.println("NIDN  : " + nidn);
        System.out.println("Mata Kuliah : " + mataKuliah);
    }
}

public class QuizPerson {
    public static void main(String[] args) {
        Student s1 = new Student("Rina", 19, "20250801001", "Teknik Informatika");
        Teacher t1 = new Teacher("Pak Dedi", 40, "0412345678", "Pemrograman Berorientasi Objek");

        System.out.println("=== Student ===");
        s1.tampilStudent();

        System.out.println("\n=== Teacher ===");
        t1.tampilTeacher();
    }
}