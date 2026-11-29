import java.io.FileWriter;

import com.opencsv.CSVWriter;

public class App {
    public static void main(String[] args) throws Exception {
        //Criar o arquivo csv

        CSVWriter  escritor= new CSVWriter(new FileWriter("planilha.csv"));

        //Criar o cabeçalho 

        String [] cabeçalho = {"Nome", "Curso","Período"};

        escritor.writeNext(cabeçalho);

        //Adicionando dados na planilha

        String [] linha1 = {"Tiago", "ADS","1º"};
        String [] linha2 = {"Zezinho", "Informática","2º"};

        escritor.writeNext(linha1);
        escritor.writeNext(linha2);

        // Fechando o arquivo
        escritor.close();
       

    }
}
