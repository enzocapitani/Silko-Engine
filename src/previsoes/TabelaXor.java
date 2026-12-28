package previsoes;

import redeneural.RedeNeural;

public class TabelaXor {
    /*
        Aprende a tabela XOR (Ou exclusivo), simplificadamente a rede aprende que quando a quantidade de "1" for impar,
        a tabela da 1 se não imprime 0
     */
    public void prever(){
        double[][] entradas = { {1,1},{1,0},{0,1},{0,0} };
        double[] esperado = {0, 1, 1, 0};
        RedeNeural redeNeural = new RedeNeural();
        redeNeural.gerarNeuronios(entradas[0].length, 10, 42);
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
