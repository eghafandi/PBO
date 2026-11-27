package SistemPengelolaanDataKos.Pertemuan_9;

public class Kamar extends PropertiKos {

    private int nomorKamar;
    private double hargaPerBulan;
    private String namaPenghuni;
    private int lamaSewa;

    public Kamar(String namaProperti, int nomorKamar, double hargaPerBulan) {
        super(namaProperti);
        this.nomorKamar = nomorKamar;
        this.hargaPerBulan = hargaPerBulan;
        this.namaPenghuni = "-";
        this.lamaSewa = 0;
    }

    public int getNomorKamar() {
        return nomorKamar;
    }

    public double getHargaPerBulan() {
        return hargaPerBulan;
    }

    public String getNamaPenghuni() {
        return namaPenghuni;
    }

    public boolean isTerisi() {
        return lamaSewa > 0;
    }

    public void isiKamar(String nama, int lama) {
        if (lama > 0) {
            namaPenghuni = nama;
            lamaSewa = lama;
        }
    }

    public void kosongkanKamar() {
        namaPenghuni = "-";
        lamaSewa = 0;
    }

    public double hitungTotalBayar() {
        return hargaPerBulan * lamaSewa;
    }

    public void tampilkanInfo() {
        System.out.println("Kos : " + getNamaProperti());
        System.out.println("Kamar " + nomorKamar + " | Rp "
                + (int) hargaPerBulan + "/bulan");

        if (isTerisi()) {
            System.out.println("Terisi oleh " + namaPenghuni
                    + " (" + lamaSewa + " bulan)");
        } else {
            System.out.println("Kosong");
        }

        System.out.println("-------------------------");
    }
}

class Fasilitas extends PropertiKos {

    private String namaFasilitas;
    private boolean tersedia;

    public Fasilitas(String namaProperti, String namaFasilitas) {
        super(namaProperti);
        this.namaFasilitas = namaFasilitas;
        this.tersedia = true;
    }

    public void tampilkanInfo() {
        System.out.println(namaFasilitas + " | "
                + (tersedia ? "Tersedia" : "Tidak tersedia"));
    }
}