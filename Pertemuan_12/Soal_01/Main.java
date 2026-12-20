package Pertemuan_12.Soal_01;

import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Nampilin pilihan hewan
        System.out.println("=== SUARA HEWAN ===");
        System.out.println("1. Kucing");
        System.out.println("2. Anjing");
        System.out.print("Masukkan pilihan : ");

        try {
            int pilihan = input.nextInt();

            Hewan hewan;

            // milih objek berdasarkan input pengguna
            switch (pilihan) {
                case 1:
                    hewan = new Kucing();
                    System.out.println("Hewan yang dipilih : Kucing");
                    break;

                case 2:
                    hewan = new Anjing();
                    System.out.println("Hewan yang dipilih : Anjing");
                    break;

                default:
                    System.out.println("Pilihan hewan tidak tersedia");
                    input.close();
                    return;
            }

            // manggil method suara sesuai objek yang dipilih
            System.out.print("Suara hewan : ");
            hewan.suara();

        } catch (InputMismatchException e) {

            // Menangani inputan kalo bukan angka
            System.out.println("Terjadi kesalahan!");
            System.out.println("Input harus berupa angka");

        }
        input.close();
    }
}