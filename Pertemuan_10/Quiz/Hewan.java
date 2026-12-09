package Pertemuan_10.Quiz;

public class Hewan {

    private String nama;
    private int umur;
    private String habitat;
    private String jenisMakanan;

    public Hewan(String nama, int umur, String habitat, String jenisMakanan) {
        this.nama = nama;
        this.umur = umur;
        this.habitat = habitat;
        this.jenisMakanan = jenisMakanan;
    }

    public String getNama() {
        return nama;
    }

    public int getUmur() {
        return umur;
    }

    public String getHabitat() {
        return habitat;
    }

    public String getJenisMakanan() {
        return jenisMakanan;
    }

    protected void bergerak() {
        System.out.println(nama + " sedang bergerak");
    }

    public void tampilkanInfo() {
        System.out.println("Nama          : " + nama);
        System.out.println("Umur          : " + umur + " tahun");
        System.out.println("Habitat       : " + habitat);
        System.out.println("Jenis Makanan : " + jenisMakanan);
    }
}