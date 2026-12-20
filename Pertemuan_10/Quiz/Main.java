package Pertemuan_10.Quiz;

public class Main {

    public static void main(String[] args) {

        Hewan[] daftarHewan = {
            new HewanBerjalan("Singa", 3, "Darat", "Karnivora"),
            new HewanTerbang("Burung Falcon", 5, "Udara dan Darat", "Karnivora"),
            new HewanBerenang("Ikan Piranha", 1, "Sungai/Air Tawar", "Karnivora")
        };

        for (Hewan hewan : daftarHewan) {

            System.out.println("================================");

            hewan.tampilkanInfo();
            hewan.bergerak();
        }

        System.out.println("================================");
    }
}