package Pertemuan_02.Quiz;
    import java.util.Scanner;
public class LuasPermukaanBola {

public class quiz {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jari-jari bola: ");
        double jariJari = input.nextDouble();

        double luas = 4 * Math.PI * jariJari * jariJari;

        System.out.println("Luas permukaan bola = " + luas);

        input.close();
    }
}
}
