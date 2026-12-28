package file;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;

public class CarregarPesos {

    public static double[][] carregar(String file, int qtdEntradas, int qtdNeuronios) throws IOException{
        int iteracoes = 0;
        BufferedReader bufferedReader = new BufferedReader(new FileReader(file));

        double[][] pesos = new double[qtdNeuronios][qtdEntradas + 1];

        for(int i = 0; i < qtdNeuronios; i++){

            for (int j = 0; j < qtdEntradas; j++) {
                pesos[i][j] = Double.parseDouble(bufferedReader.readLine());
            }


            pesos[i][qtdEntradas] = Double.parseDouble(bufferedReader.readLine());

        }

        System.out.println(iteracoes);

        return pesos;
    }

}
