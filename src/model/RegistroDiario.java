package model;

import java.util.Scanner;

public class RegistroDiario {

    private int clima;
    private int temperatura;
    private int sono;
    private int treino;
    private int cansaco;
    private int horasRua;
    private int lazer;
    private int humorOntem;

    public RegistroDiario(int clima, int temperatura, int sono, int treino, int cansaco, int horasRua, int lazer, int humorOntem){
        this.clima = clima;
        this.temperatura = temperatura;
        this.sono = sono;
        this.treino = treino;
        this.cansaco = cansaco;
        this.horasRua = horasRua;
        this.lazer = lazer;
        this.humorOntem = humorOntem;
    };

    public RegistroDiario() {

    }

    public void capturarDados(){
        Scanner scr = new Scanner(System.in);

        System.out.println("Digite o clima de hoje (0 = sol, 1 = nublado, 2 = chuva): ");
        this.clima = scr.nextInt();

        System.out.println("Digite a temperatura máxima de hoje da sua cidade em graus celsius: ");
        this.temperatura = scr.nextInt();

        System.out.println("Digite quantas horas de sono você teve hoje: ");
        this.sono = scr.nextInt();

        System.out.println("Você treinou hoje? (1 = sim, 0 = não)");
        this.treino = scr.nextInt();

        System.out.println("Digite na escala de 1 a 5 seu nivel de cansaço: ");
        this.cansaco = scr.nextInt();

        System.out.println("Digite quantas horas de lazer você teve hoje: ");
        this.lazer = scr.nextInt();

        System.out.println("Digite quantas horas você ficou na rua hoje: ");
        this.horasRua = scr.nextInt();

        System.out.println("Digite em escala de 1 a 5 o seu humor de ontem: ");
        this.humorOntem = scr.nextInt();

    };

    public int getClima(){
        return clima;
    }

    public int getTemperatura(){
        return temperatura;
    }

    public int getSono(){
        return sono;
    }

    public int getTreino(){
        return treino;
    }

    public int getCansaco(){
        return cansaco;
    }

    public int getHorasRua(){
        return horasRua;
    }

    public int getLazer(){
        return lazer;
    }

    public int getHumorOntem(){
        return humorOntem;
    }

}
