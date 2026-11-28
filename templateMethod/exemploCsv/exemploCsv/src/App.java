import java.io.FileWriter;

import com.opencsv.CSVWriter;

public class App {
    public static void main(String[] args) throws Exception {
        // 1. Cria o arquivo CSV
        CSVWriter escritor = new CSVWriter(
            new FileWriter("planilha.csv")
        );

        // 2. Cria o cabeçalho
        String[] cabecalho = {"Nome", "Idade", "Curso"};

        escritor.writeNext(cabecalho);

        // 3. Adiciona os dados
        String[] aluno1 = {"João", "20", "Informática"};

        String[] aluno2 = {"Maria", "22", "ADS"};

        escritor.writeNext(aluno1);

        escritor.writeNext(aluno2);

        // 4. Fecha o arquivo
        escritor.close();
    
    }
}
