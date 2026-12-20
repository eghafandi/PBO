package Pertemuan_12.Soal_02;

public class Kendaraan {
        protected String jenisKendaraan;
        protected int tarif;
    
    public Kendaraan(String jenisKendaraan, int tarif) {
        this.jenisKendaraan = jenisKendaraan;
        this.tarif = tarif;
    }

    // Method untuk menghitung biaya parkir
    public int hitungBiaya(int jam) {
        return tarif * jam;
    }

    public String getJenisKendaraan() {
        return jenisKendaraan;
    }

    public int getTarif() {
        return tarif;
    }
}