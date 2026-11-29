
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.util.ArrayList;

import org.openpdf.text.Document;
import org.openpdf.text.Paragraph;
import org.openpdf.text.pdf.PdfWriter;

import com.opencsv.CSVWriter;



public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
        ArrayList<Venda> listaDeVendas = new ArrayList<Venda>();
        listaDeVendas.add(new  Venda("Smartphone", 2, 2000));
        listaDeVendas.add(new  Venda("TV", 3, 3000));
        listaDeVendas.add(new  Venda("Smartwatch", 4, 200));


        //Gerando o Relatório em pdf
        //Cria o documento
         Document documento = new Document();

         // 2. Define onde o PDF será salvo
        PdfWriter.getInstance(
            documento,
            new FileOutputStream("relatorio.pdf")
        );

        // 3. Abre o documento
        documento.open();

        // 4. Adiciona conteúdo ao PDF
        documento.add(new Paragraph("Relatório de vendas"));
        for (int i=0;i<listaDeVendas.size();i++){
            documento.add(new Paragraph("-------------------"));
            String linha1= "Produto:   "+listaDeVendas.get(i).getProduto();
            String linha2= "Preço "+listaDeVendas.get(i).getPreco();
            String linha3= "Quantidade "+listaDeVendas.get(i).getQuantidade();
            String linha4= "Total "+listaDeVendas.get(i).getTotal();
            documento.add(new  Paragraph(linha1));
            documento.add(new  Paragraph(linha2));
            documento.add(new  Paragraph(linha3));
            documento.add(new  Paragraph(linha4));
        }
        // 5. Fecha o documento
        documento.close();

        //Gerar o relatório em planilh
        // Criar o csv
        CSVWriter  escritor= new CSVWriter(new FileWriter("planilha.csv"));

        //Criar o cabeçalho 

        String [] cabeçalho = {"Produto", "Preço","Quantidade","Total"};
        escritor.writeNext(cabeçalho);
        //Adicionando dados na planilha

        for (int i = 0; i < listaDeVendas.size(); i++) {
            String produto= listaDeVendas.get(i).getProduto();
            Double preco= listaDeVendas.get(i).getPreco();
            int quantidade= listaDeVendas.get(i).getQuantidade();
            Double total = listaDeVendas.get(i).getTotal();
            String [] linha = {produto, preco+"",quantidade+"",total+""};
            escritor.writeNext(linha);
           
        }
        escritor.close();



    }
}
