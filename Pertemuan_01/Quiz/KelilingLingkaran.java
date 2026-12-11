package Pertemuan_01.Quiz;
    import java.util.Scanner;

public class KelilingLingkaran {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Menghitung Keliling Lingkaran ===");

        System.out.print("Masukkan jari-jari: ");
        double jariJari = input.nextDouble();

        double keliling = 2 * Math.PI * jariJari;

        System.out.println("Keliling lingkaran = " + keliling);

        input.close();
    }
}
