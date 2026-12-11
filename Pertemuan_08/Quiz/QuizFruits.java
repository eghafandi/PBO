package Pertemuan_08.Quiz;

// Super Class
class Fruits {
    String nama;
    String warna;

    Fruits(String nama, String warna) {
        this.nama = nama;
        this.warna = warna;
    }

    void info() {
        System.out.println("Nama buah : " + nama);
        System.out.println("Warna     : " + warna);
    }
}

// Sub Class 1
class Apple extends Fruits {
    String jenis;

    Apple(String jenis) {
        super("Apel", "Merah");
        this.jenis = jenis;
    }

    void infoApple() {
        info();
        System.out.println("Jenis     : " + jenis);
    }
}

// Sub Class 2
class Banana extends Fruits {
    int jumlahSisir;

    Banana(int jumlahSisir) {
        super("Pisang", "Kuning");
        this.jumlahSisir = jumlahSisir;
    }

    void infoBanana() {
        info();
        System.out.println("Sisir     : " + jumlahSisir);
    }
}

// Sub Class 3
class Orange extends Fruits {
    String rasa;

    Orange(String rasa) {
        super("Jeruk", "Oranye");
        this.rasa = rasa;
    }

    void infoOrange() {
        info();
        System.out.println("Rasa      : " + rasa);
    }
}

public class QuizFruits {
    public static void main(String[] args) {
        Apple a1 = new Apple("Fuji");
        Banana b1 = new Banana(3);
        Orange o1 = new Orange("Manis asam");

        System.out.println("=== Apple ===");
        a1.infoApple();

        System.out.println("\n=== Banana ===");
        b1.infoBanana();

        System.out.println("\n=== Orange ===");
        o1.infoOrange();
    }
}