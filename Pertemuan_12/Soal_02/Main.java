package Pertemuan_12.Soal_02;

import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Perulangan untuk mengulang jika input salah
        boolean berhasil = false;

        while (!berhasil) {

            try {

                // Menampilkan menu kendaraan
                System.out.println("=== PROGRAM BIAYA PARKIR ===");
                System.out.println("1. Motor");
                System.out.println("2. Mobil");
                System.out.println("3. Bus");
                System.out.print("Pilih jenis kendaraan : ");

                int pilihan = input.nextInt();

                // Variabel superclass untuk polymorphism
                Kendaraan kendaraan;

                // Memilih objek berdasarkan input
                switch (pilihan) {
                    case 1:
                        kendaraan = new Motor();
                        break;

                    case 2:
                        kendaraan = new Mobil();
                        break;

                    case 3:
                        kendaraan = new Bus();
                        break;

                    default:
                        throw new IllegalArgumentException(
                            "Pilihan kendaraan tidak tersedia."
                        );
                }

                // Meminta lama parkir
                System.out.print("Masukkan lama parkir : ");
                int jam = input.nextInt();

                // Validasi lama parkir
                if (jam <= 0) {
                    throw new IllegalArgumentException(
                        "Lama parkir harus lebih dari 0."
                    );
                }

                // Menghitung biaya melalui polymorphism
                int total = kendaraan.hitungBiaya(jam);

                // Menampilkan struk parkir
                System.out.println();
                System.out.println("===== STRUK PARKIR =====");
                System.out.println("Jenis kendaraan : "
                        + kendaraan.getJenisKendaraan());
                System.out.println("Tarif per jam : Rp"
                        + kendaraan.getTarif());
                System.out.println("Lama parkir : " + jam + " jam");
                System.out.println("Total biaya : Rp" + total);

                berhasil = true;

            } catch (InputMismatchException e) {

                System.out.println("Input harus berupa angka.");

                // Membersihkan input yang salah
                input.nextLine();

            } catch (IllegalArgumentException e) {

                // Menangani pilihan atau lama parkir yang tidak valid
                System.out.println(e.getMessage());

            } finally {

                System.out.println("Proses pengecekan parkir selesai.");
            }

            // Meminta input ulang kalau transaksi belum berhasil
            if (!berhasil) {
                System.out.println("Silakan masukkan kembali data.");
                System.out.println();
            }
        }

        input.close();
    }
}