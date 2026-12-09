package Pertemuan_10.Quiz;

public class HewanBerjalan extends Hewan {

    public HewanBerjalan(String nama, int umur, String habitat, String jenisMakanan) {
        super(nama, umur, habitat, jenisMakanan);
    }

    @Override
    public void bergerak() {
        System.out.println(getNama() + " bergerak dengan berjalan");
    }
}