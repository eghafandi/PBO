package SistemPengelolaanDataKos.Pertemuan_6;

import java.util.Scanner;

public class Main {

    // function buat nyari kamar berdasarkan nomor, kalau ga ketemu return null
    static Kamar cariKamar(Kamar[] data, int nomor) {
        for (int i = 0; i < data.length; i++) {
            if (data[i].getNomorKamar() == nomor) {
                return data[i];
            }
        }
        return null;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // data awal 3 kamar
        Kamar[] daftar = new Kamar[3];
        daftar[0] = new Kamar(101, 600000);
        daftar[1] = new Kamar(102, 600000);
        daftar[2] = new Kamar(103, 800000);

        int pilihan;
        int nomor;
        Kamar k;

        // menu diulang terus sampai milih 0
        do {
            System.out.println("=== DATA KOS ===");
            System.out.println("1. Lihat kamar");
            System.out.println("2. Sewa kamar");
            System.out.println("3. Checkout");
            System.out.println("0. Keluar");
            System.out.print("Pilih : ");
            pilihan = input.nextInt();
            input.nextLine(); // buang enter sisa nextInt

            switch (pilihan) {
                case 1:
                    for (int i = 0; i < daftar.length; i++) {
                        daftar[i].tampilkanInfo();
                    }
                    break;

                case 2:
                    System.out.print("Nomor kamar : ");
                    nomor = input.nextInt();
                    input.nextLine();
                    k = cariKamar(daftar, nomor);

                    if (k == null) {
                        System.out.println("Kamar tidak ditemukan!");
                    } else if (k.isTerisi()) {
                        System.out.println("Kamar sudah terisi!");
                    } else {
                        System.out.print("Nama penghuni : ");
                        String nama = input.nextLine();
                        System.out.print("Lama sewa (bulan) : ");
                        int lama = input.nextInt();
                        input.nextLine();

                        if (lama > 0) {
                            k.setNamaPenghuni(nama);
                            k.setLamaSewa(lama);
                            System.out.println("Berhasil! Total bayar : Rp " + (int) k.hitungTotalBayar());
                        } else {
                            System.out.println("Lama sewa harus lebih dari 0!");
                        }
                    }
                    break;

                case 3:
                    System.out.print("Nomor kamar : ");
                    nomor = input.nextInt();
                    input.nextLine();
                    k = cariKamar(daftar, nomor);

                    if (k == null) {
                        System.out.println("Kamar tidak ditemukan!");
                    } else if (!k.isTerisi()) {
                        System.out.println("Kamar masih kosong.");
                    } else {
                        System.out.println(k.getNamaPenghuni() + " sudah checkout.");
                        k.setNamaPenghuni("-");
                        k.setLamaSewa(0);
                    }
                    break;

                case 0:
                    System.out.println("Program selesai.");
                    break;

                default:
                    System.out.println("Menu tidak valid!");
            }
            System.out.println();

        } while (pilihan != 0);

        input.close();
    }
}