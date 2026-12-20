package Pertemuan_12.Soal_01;

// Subclass Anjing mewarisi class Hewan
public class Anjing extends Hewan {

    // override method suara dari class Hewan
    @Override
    public void suara() {
        System.out.println("Guk guk");
    }
}