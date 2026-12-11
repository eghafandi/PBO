package Pertemuan_04.Contoh;

public class parametervalue {
    
    public static void manipulateValue(int x) {
        x = x + 1;
    }

    public static void main(String[] args) {
        int number = 5;

        manipulateValue(number);

        System.out.println(number);

    }
}