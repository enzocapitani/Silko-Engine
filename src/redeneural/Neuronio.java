package redeneural;

import java.util.Random;

public class Neuronio {

    private double[] pesos;
    private double bias, delta, saida;

    public Neuronio(int qtdEntradas, Random random){
        pesos = new double[qtdEntradas];
        for(int i = 0;i <qtdEntradas; i++)
            pesos[i] = random.nextDouble() * 2 - 1;
        bias = random.nextDouble()*2-1;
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

    public void ajustar(double taxa, double[] entrada){
        for(int i = 0; i < pesos.length; i++)
            pesos[i] = pesos[i] - taxa * delta * entrada[i];

        bias = bias - taxa * delta;
    }

    public void setDelta(double delta){
        this.delta = delta;
    }

    public double[] getPesos(){
        return pesos;
    }

    public double getSaida(){
        return saida;
    }

    public double getBias(){
        return bias;
    }

    public void setPesos(double[] pesos){
        this.pesos = pesos;
    }

    public void setBias(double bias){
        this.bias = bias;
    }

    public void setBiasPesos(double[] pesosBias){

        for (int i = 0; i < pesos.length; i++) {
            pesos[i] = pesosBias[i];
        }

        setBias(pesosBias[pesosBias.length - 1]);

    }


}
