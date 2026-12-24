import redeneural.Neuronio;

import java.util.Random;

public class Main {

    public static void main(String[] args) {
        double[] entradas = {20, 20};

        Neuronio neuronio = new Neuronio(entradas.length, new Random(42));

        System.out.println(neuronio.calcular(entradas));

    }

}
