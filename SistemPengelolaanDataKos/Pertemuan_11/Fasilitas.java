package SistemPengelolaanDataKos.Pertemuan_11;

public class Fasilitas extends PropertiKos {

    private String namaFasilitas;
    private boolean tersedia;

    public Fasilitas(String namaProperti, String namaFasilitas) {
        super(namaProperti);
        this.namaFasilitas = namaFasilitas;
        this.tersedia = true;
    }

    @Override
    public void tampilkanInfo() {
        System.out.println(namaFasilitas + " | "
                + (tersedia ? "Tersedia" : "Tidak tersedia"));
    }
}