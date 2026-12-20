package Pertemuan_12.Soal_02;

// Subclass Motor mewarisi class Kendaraan
public class Motor extends Kendaraan {

    public Motor() {
        super("Motor", 2000);
    }

    // Override method hitungBiaya
    @Override
    public int hitungBiaya(int jam) {
        return tarif * jam;
    }
}