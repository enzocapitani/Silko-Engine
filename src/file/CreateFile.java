package file;

import java.io.File;
import java.io.IOException;

public class CreateFile {

    public static void create(String filename){
        File file = new File(filename);
        try {
            if(file.createNewFile()){
                System.out.println("Arquivo criado com sucesso!");
            }
        } catch (IOException e){
            e.printStackTrace();
        }
    }

}
