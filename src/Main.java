import redeneural.RedeNeural;
public class Main {

    public static void main(String[] args) {
        double[] entradas = {1, 1};
        RedeNeural redeNeural = new RedeNeural(entradas.length, 4, 40);

        redeNeural.treinar(entradas, 0, 0.5);
        redeNeural.treinar(entradas, 0, 0.5);

        System.out.println(redeNeural.prever(entradas));
    }

}
