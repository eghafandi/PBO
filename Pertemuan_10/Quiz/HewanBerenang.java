package Pertemuan_10.Quiz;

public class HewanBerenang extends Hewan {

    private String jenisGerakan = "berenang";

    public HewanBerenang(String nama, int umur, String habitat, String jenisMakanan) {
        super(nama, umur, habitat, jenisMakanan);
    }

    @Override
    public void bergerak() {
        System.out.println(getNama() + " bergerak dengan " + jenisGerakan);
    }
}   