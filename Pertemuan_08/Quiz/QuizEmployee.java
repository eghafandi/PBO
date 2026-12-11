package Pertemuan_08.Quiz;

    // Super Class
class Employee {
    String nama;
    int salary = 8000000;

    Employee(String nama) {
        this.nama = nama;
    }
}

// Sub Class 1
class Lecturer extends Employee {
    int benefits = 5000000;

    Lecturer(String nama) {
        super(nama);
    }
}

// Sub Class 2 (tambahan)
class Staff extends Employee {
    int uangMakan = 1500000;

    Staff(String nama) {
        super(nama);
        salary = 5000000; // gaji staff beda dari default
    }
}

// Sub Class 3 (tambahan)
class Manager extends Employee {
    int tunjanganJabatan = 7000000;

    Manager(String nama) {
        super(nama);
        salary = 15000000;
    }
}

public class QuizEmployee {
    public static void main(String[] args) {
        Lecturer l1 = new Lecturer("Budi");
        Staff s1 = new Staff("Siti");
        Manager m1 = new Manager("Andi");

        System.out.println("=== Lecturer ===");
        System.out.println("Nama      : " + l1.nama);
        System.out.println("Salary    : " + l1.salary);
        System.out.println("Benefit   : " + l1.benefits);

        System.out.println("\n=== Staff ===");
        System.out.println("Nama      : " + s1.nama);
        System.out.println("Salary    : " + s1.salary);
        System.out.println("Uang Makan: " + s1.uangMakan);

        System.out.println("\n=== Manager ===");
        System.out.println("Nama      : " + m1.nama);
        System.out.println("Salary    : " + m1.salary);
        System.out.println("Tunjangan : " + m1.tunjanganJabatan);
    }
}
