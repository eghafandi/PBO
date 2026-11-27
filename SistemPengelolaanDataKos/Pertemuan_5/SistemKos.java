package SistemPengelolaanDataKos.Pertemuan_5;
    import java.util.Scanner;

public class SistemKos {
    public static void main(String[] args) {

        // PERTEMUAN 2 DATA TYPE DAN VARIABLE
        String namaPenghuni;
        int nomorKamar;
        double hargaSewa;
        int lamaSewa;
        double totalSewa;
        String statusSewa;

        // SCANNER
        Scanner input = new Scanner(System.in);

        // INPUTAN
        System.out.print("Masukkan nama penghuni: ");
        namaPenghuni = input.nextLine();

        System.out.print("Masukkan nomor kamar: ");
        nomorKamar = input.nextInt();

        System.out.print("Masukkan harga sewa per bulan: ");
        hargaSewa = input.nextDouble();

        System.out.print("Masukkan lama sewa (bulan): ");
        lamaSewa = input.nextInt();

        // EXPRESSION
        totalSewa = hargaSewa * lamaSewa;

        // PERTEMUAN 3 CONTROL STATEMENT (IF-ELSE)
        if (lamaSewa >= 6) {
            statusSewa = "Penyewa Jangka Panjang";
        } else {
            statusSewa = "Penyewa Jangka Pendek";
        }

        // OUTPUT
        System.out.println("\n=== SISTEM PENGELOLAAN DATA KOS ===");
        System.out.println("Nama Penghuni : " + namaPenghuni);
        System.out.println("Nomor Kamar   : " + nomorKamar);
        System.out.println("Harga Sewa    : Rp" + hargaSewa);
        System.out.println("Lama Sewa     : " + lamaSewa + " bulan");
        System.out.println("Total Sewa    : Rp" + totalSewa);
        System.out.println("Status Sewa   : " + statusSewa);

        input.close();
    }
}