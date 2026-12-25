import redeneural.RedeNeural;
public class Main {

    public static void main(String[] args) {
        double[][] entradas = { {1,1},{1,0},{0,1},{0,0} };
        double[] esperado = {0, 1, 1, 0};
        RedeNeural redeNeural = new RedeNeural(entradas[0].length, 4, 40);
        int epocas = 10000;


        for(int i = 0 ; i <= epocas; i++){
            if(i % 1000 == 0) System.out.printf("============ EPOCA %d ============\n", i);
            for(int j = 0; j < entradas.length; j++){
                if(i % 1000 == 0) System.out.println(redeNeural.prever(entradas[j]));
                redeNeural.treinar(entradas[j], esperado[j], 0.5);
            }

        }
    }

}
