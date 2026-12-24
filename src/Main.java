import redeneural.Neuronio;
import redeneural.RedeNeural;

import java.util.Random;

public class Main {

    public static void main(String[] args) {
        double[] entradas = {1, 1};
        RedeNeural redeNeural = new RedeNeural(entradas.length, 4, 40);

        System.out.println(redeNeural.prever(entradas));

    }

}
