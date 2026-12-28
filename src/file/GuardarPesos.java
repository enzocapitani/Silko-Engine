package file;

import redeneural.Neuronio;
import redeneural.RedeNeural;

import java.io.FileNotFoundException;
import java.io.PrintWriter;

public class GuardarPesos {

    public static void guardar(RedeNeural redeNeural, String arquivo){
        try {
            PrintWriter printWriter = new PrintWriter(arquivo);

            guardarPesos(redeNeural.getNeuronios(), printWriter);

            guardarPesos(redeNeural.getSaida(), printWriter);

            printWriter.close();

        } catch (FileNotFoundException e){
            System.out.println("Arquivo não encontrado");
        }
    }

    private static void guardarPesos(Neuronio[] neuronios, PrintWriter printWriter){
        for(Neuronio neuronio : neuronios){

            guardarPesos(neuronio, printWriter);

        }
    }

    private static void guardarPesos(Neuronio neuronio, PrintWriter printWriter){

        for (int i = 0; i < neuronio.getPesos().length; i++){
            printWriter.println(neuronio.getPesos()[i]);
        }
        printWriter.println(neuronio.getBias());
    }

}
