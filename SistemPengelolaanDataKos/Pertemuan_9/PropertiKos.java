package SistemPengelolaanDataKos.Pertemuan_9;

public class PropertiKos {

    private String namaProperti;

    public PropertiKos(String namaProperti) {
        this.namaProperti = namaProperti;
    }

    public String getNamaProperti() {
        return namaProperti;
    }

    public void tampilkanNamaProperti() {
        System.out.println("Nama properti : " + namaProperti);
    }
}