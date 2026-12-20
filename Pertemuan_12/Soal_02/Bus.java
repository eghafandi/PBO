package Pertemuan_12.Soal_02;

// Subclass Bus mewarisi class Kendaraan
public class Bus extends Kendaraan {

    public Bus() {
        super("Bus", 10000);
    }

    @Override
    public int hitungBiaya(int jam) {
        return tarif * jam;
    }
}