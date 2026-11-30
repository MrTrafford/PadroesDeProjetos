
import java.io.FileWriter;
import java.io.StringWriter;

import com.opencsv.CSVWriter;

public class RelatorioCSV  extends  Relatorio{

    @Override
    protected void formatarConteudo() {
        // TODO Auto-generated method stub
        System.out.println("Formatando a planilha");
        StringWriter sw = new  StringWriter();

        //Criando o csv namemória
        CSVWriter escritor = new  CSVWriter(sw);

        // Cabeçalho da planilha
        String cabeçalho []= {"Produto","Preço","Quantidade","Total"};
        escritor.writeNext(cabeçalho);

        for (int i =0; i<listaDeVendas.size();i++){
            String produto = listaDeVendas.get(i).getProduto();
            Double preco = listaDeVendas.get(i).getPreco();
            int quantidade= listaDeVendas.get(i).getQuantidade();
            Double total = listaDeVendas.get(i).getTotal();

            String linha[]= {produto,preco+"",quantidade+"",total+""};
            escritor.writeNext(linha);
        }
        escritor.close();
        conteudo= sw.toString().getBytes();
        

    }

}
