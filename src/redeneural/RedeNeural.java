package redeneural;

import java.util.Random;

public class RedeNeural {

    private Neuronio[] neuronios;
    private Neuronio saida;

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

    public void treinar(double entradas[], double real, double taxa){
        double previsao = prever(entradas);
        double erro = previsao - real;
        double deltaSaida = erro * previsao * (1 - previsao);
        double[] saidasNeuronios = new double[neuronios.length];

        saida.setDelta(deltaSaida);

        for (int i = 0; i < neuronios.length; i++) {
            double saidaNeuronio = neuronios[i].getSaida();
            double delta = deltaSaida * saida.getPesos()[i] * saidaNeuronio * (1 - saidaNeuronio);
            neuronios[i].setDelta(delta);
        }



    }

}
