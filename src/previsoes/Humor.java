package previsoes;

import file.GuardarPesos;
import model.RegistroDiario;
import redeneural.Normalizador;
import redeneural.RedeNeural;

import java.util.Scanner;

public class Humor {

     RedeNeural redeNeural;

    public Humor(){
        redeNeural = new RedeNeural();

        redeNeural.gerarNeuronios(8, 16, 42);
    }

    /*
     Aprende a prever o meu provavel humor do dia,
     Leva em consideração os seguintes atributos:
     O clima e temperatura (de Macapá);
     Horas de sono, de lazer e de quanto tempo fiquei na rua;
     Valor em escala de 1 a 5 do meu cansaço e do humor de ontem.
    */
    public void prever(){
        Scanner scr = new Scanner(System.in);
        RegistroDiario registroDiario = new RegistroDiario();
        registroDiario.capturarDados();
        boolean certo = false;
        double humorReal;

        double[] normalizados = Normalizador.normalizarRegistro(registroDiario);

        while(!certo){
            preverHumor(normalizados, scr);

            System.out.println("Estou certo? true ou false");
            certo = scr.nextBoolean();

            if(certo){
                break;
            } else {
                System.out.println("Digite abaixo o seu humor de hoje: ");
                humorReal = scr.nextDouble();
            }

            treinarHumor(redeNeural, normalizados, Normalizador.normalizar(humorReal, 5, 1), 0.5);
        }

        GuardarPesos.guardar(redeNeural, "pesos.txt");

    }

    private void preverHumor(double[] normalizados, Scanner scr){
        double previsao = Normalizador.normalizarSaida(redeNeural.prever(normalizados), 5, 1);
        double humorReal;

        System.out.printf("Acho que seu humor hoje em uma escala de 1 a 5 é de : %.1f\n", previsao);
    }

    public void treinarHumor(RedeNeural redeNeural, double[] normalizados, double humorReal, double taxa){
        for(int i = 0; i < 10; i++){
            redeNeural.treinar(normalizados, humorReal, taxa);
        }
    }


}
