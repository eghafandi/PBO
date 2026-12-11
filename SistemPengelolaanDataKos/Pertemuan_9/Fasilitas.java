package SistemPengelolaanDataKos.Pertemuan_9;

public class Fasilitas extends PropertiKos {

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