package redeneural;

import java.util.Random;

public class RedeNeural {

    Neuronio[] neuronios;
    Neuronio saida;

    public RedeNeural(int qtdEntradas, int qtdOcultos, long seed){
        Random rand = new Random(seed);
        neuronios = new Neuronio[qtdOcultos];
        for(int i = 0; i < qtdOcultos; i++)
            neuronios[i] = new Neuronio(qtdEntradas, rand);

        saida = new Neuronio(qtdOcultos, rand);
    }

    public double prever(double[] entradas){
        double[] saidaOcultos = new double[neuronios.length];

        for(int i = 0; i < neuronios.length; i++)
            saidaOcultos[i] = neuronios[i].calcular(entradas);

        return saida.calcular(saidaOcultos);

    }

}
