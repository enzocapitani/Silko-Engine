import file.GuardarPesos;
import model.RegistroDiario;
import redeneural.Normalizador;
import redeneural.RedeNeural;

import java.util.Scanner;

public class Main {

    static RedeNeural redeNeural;

    public static void main(String[] args) {
        double[][] entradas = { {1,1},{1,0},{0,1},{0,0} };
        redeNeural = new RedeNeural(entradas.length, 8, 42);
        GuardarPesos.guardar(redeNeural ,"teste.txt");
    }

    /*
     Aprende a prever o meu provavel humor do dia,
     Leva em consideração os seguintes atributos:
     O clima e temperatura (de Macapá);
     Horas de sono, de lazer e de quanto tempo fiquei na rua;
     Valor em escala de 1 a 5 do meu cansaço e do humor de ontem.
    */
    private static void humor(){
        Scanner scr = new Scanner(System.in);
        RegistroDiario registroDiario = new RegistroDiario();
        registroDiario.capturarDados();
        boolean certo = false;

        double[] normalizados = Normalizador.normalizarRegistro(registroDiario);

        redeNeural = new RedeNeural(normalizados.length, 8, 42);

        while(!certo){
            double previsao = Normalizador.normalizarSaida(redeNeural.prever(normalizados), 5, 1);
            double humorReal;

            System.out.printf("Acho que seu humor hoje em uma escala de 1 a 5 é de : %.1f\n", previsao);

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

    }

    public static void treinarHumor(RedeNeural redeNeural, double[] normalizados, double humorReal, double taxa){
        for(int i = 0; i < 10; i++){
            redeNeural.treinar(normalizados, humorReal, taxa);
        }
    }

    /*
        Aprende a tabela XOR (Ou exclusivo), simplificadamente a rede aprende que quando a quantidade de "1" for impar,
        a tabela da 1 se não imprime 0
     */
    private static void tabelaXor(){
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
