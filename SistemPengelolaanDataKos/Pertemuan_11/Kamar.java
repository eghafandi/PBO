package SistemPengelolaanDataKos.Pertemuan_11;

public class Kamar extends PropertiKos {

    private int nomorKamar;
    private double hargaPerBulan;
    private String namaPenghuni;
    private int lamaSewa;
    private boolean sudahBayar;

    public Kamar(String namaProperti, int nomorKamar, double hargaPerBulan) {
        super(namaProperti);
        this.nomorKamar = nomorKamar;
        this.hargaPerBulan = hargaPerBulan;
        this.namaPenghuni = "-";
        this.lamaSewa = 0;
        this.sudahBayar = false;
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

    public boolean isSudahBayar() {
        return sudahBayar;
    }

    public void isiKamar(String nama, int lama) {
        if (lama > 0) {
            namaPenghuni = nama;
            lamaSewa = lama;
            sudahBayar = false;
        }
    }

    public void bayar() {
        if (isTerisi()) {
            sudahBayar = true;
        }
    }

    public void kosongkanKamar() {
        namaPenghuni = "-";
        lamaSewa = 0;
        sudahBayar = false;
    }

    public double hitungTotalBayar() {
        return hargaPerBulan * lamaSewa;
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("Kos : " + getNamaProperti());
        System.out.println("Kamar " + nomorKamar + " | Rp "
                + (int) hargaPerBulan + "/bulan");

        if (isTerisi()) {
            System.out.println("Terisi oleh " + namaPenghuni
                    + " (" + lamaSewa + " bulan)");

            System.out.println("Total sewa : Rp "
                    + (int) hitungTotalBayar());

            System.out.println("Status pembayaran : "
                    + (sudahBayar ? "Lunas" : "Belum Lunas"));
        } else {
            System.out.println("Kosong");
        }

        System.out.println("-------------------------");
    }
}