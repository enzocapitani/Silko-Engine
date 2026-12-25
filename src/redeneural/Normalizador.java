package redeneural;

import model.RegistroDiario;

public class Normalizador {

    public static double normalizar(double valor, double maximo, double minimo){
        return (valor - minimo)/(maximo-minimo);
    }

    public static double[] normalizarRegistro(RegistroDiario registroDiario){
        double[] dados = new double[8];

        dados[0] = normalizar(registroDiario.getClima(), 2, 0);
        dados[1] = normalizar(registroDiario.getTemperatura(), 37, 29);
        dados[2] = normalizar(registroDiario.getSono(), 10, 2);
        dados[3] = registroDiario.getTreino();
        dados[4] = normalizar(registroDiario.getCansaco(), 5, 1);
        dados[5] = normalizar(registroDiario.getHorasRua(), 12, 0);
        dados[6] = normalizar(registroDiario.getLazer(), 6, 0);
        dados[7] = normalizar(registroDiario.getHumorOntem(), 5, 1);

        return dados;
    }

    public static double normalizarSaida(double saida, double maximo, double minimo){
        return saida * (maximo - minimo) + minimo;
    }

}
