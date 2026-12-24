package redeneural;

import java.util.Random;

public class Neuronio {

    private double[] pesos;
    private double bias, delta, saida;

    public Neuronio(int qtdEntradas, Random random){
        pesos = new double[qtdEntradas];
        for(int i = 0;i <qtdEntradas; i++)
            //pesos[i] = random.nextDouble() * 2 - 1;
            pesos[i] = 20;
        //bias = random.nextDouble()*2-1;
        bias = -10;
    }

    public double calcular(double[] entradas){
        double soma = 0;
        for(int i = 0; i < entradas.length; i++){
            soma += entradas[i] * pesos[i];
        }

        this.saida = sigmoid(soma + bias);

        return saida;

    }

    private double sigmoid(double soma){
        return 1/(1+ Math.exp(-soma));
    }

}
