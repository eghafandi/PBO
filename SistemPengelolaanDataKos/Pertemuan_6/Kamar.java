package SistemPengelolaanDataKos.Pertemuan_6;

public class Kamar {

    // atribut private (enkapsulasi)
    private int nomorKamar;
    private double hargaPerBulan;
    private String namaPenghuni;
    private int lamaSewa; // dalam bulan

    // constructor
    public Kamar(int nomorKamar, double hargaPerBulan) {
        this.nomorKamar = nomorKamar;
        this.hargaPerBulan = hargaPerBulan;
        this.namaPenghuni = "-";
        this.lamaSewa = 0;
    }

    // getter
    public int getNomorKamar() {
        return this.nomorKamar;
    }

    public String getNamaPenghuni() {
        return this.namaPenghuni;
    }

    // setter
    public void setNamaPenghuni(String nama) {
        this.namaPenghuni = nama;
    }

    // setter n validasi, lama sewa harus lebih dari 0
    public void setLamaSewa(int lama) {
        if (lama > 0) {
            this.lamaSewa = lama;
        } else {
            this.lamaSewa = 0;
        }
    }

    // kamar dianggap terisi kalau lama sewanya lebih dari 0
    public boolean isTerisi() {
        return this.lamaSewa > 0;
    }

    // total bayar = harga x lama sewa
    public double hitungTotalBayar() {
        return this.hargaPerBulan * this.lamaSewa;
    }

    // nampilin info kamar
    public void tampilkanInfo() {
        System.out.println("Kamar " + this.nomorKamar + " | Rp " + (int) this.hargaPerBulan + "/bulan");
        if (this.isTerisi()) {
            System.out.println("Terisi oleh " + this.namaPenghuni + " (" + this.lamaSewa + " bulan)");
        } else {
            System.out.println("Kosong");
        }
        System.out.println("-------------------------");
    }
}