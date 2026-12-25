import model.RegistroDiario;
import redeneural.Normalizador;
import redeneural.RedeNeural;
public class Main {

    public static void main(String[] args) {
        humor();
    }

    /*
     Aprende a prever o meu provavel humor do dia,
     Leva em consideração os seguintes atributos:
     O clima e temperatura (de Macapá);
     Horas de sono, de lazer e de quanto tempo fiquei na rua;
     Valor em escala de 1 a 5 do meu cansaço e do humor de ontem.
    */
    private static void humor(){
        RegistroDiario registroDiario = new RegistroDiario();
        registroDiario.capturarDados();

        double[] normalizados = Normalizador.normalizarRegistro(registroDiario);

        RedeNeural redeNeural = new RedeNeural(normalizados.length, 8, 42);

        double previsao = Normalizador.normalizarSaida(redeNeural.prever(normalizados), 5, 1);

        System.out.printf("Acho que seu humor hoje em uma escala de 1 a 5 é de : %.1f\n", previsao);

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
