
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.util.ArrayList;

import org.openpdf.text.Document;
import org.openpdf.text.Paragraph;
import org.openpdf.text.pdf.PdfWriter;

import com.opencsv.CSVWriter;


public class App {
    public static void main(String[] args) throws Exception {
        

        //Gerar o relatorio PDF
        //Criar o documento
        Document documento = new  Document();

        //Definir onde o PDF será salvo
        PdfWriter.getInstance(documento, new FileOutputStream("relatorio.pdf"));

        //Abrir o documento
        documento.open();

        //Adicionar conteúdo ao PDF
        documento.add(new Paragraph("Relatório de vendas"));

        for (int i = 0; i < listaDeVendas.size(); i++) {
            documento.add(new Paragraph("-------------------"));
            String linha1 = "Produto:   " + listaDeVendas.get(i).getProduto();
            String linha2 = "Preço: " + listaDeVendas.get(i).getPreco();
            String linha3 = "Quantidade:    " + listaDeVendas.get(i).getQuantidade();
            String linha4 = "Total: " + listaDeVendas.get(i).getTotal();
            documento.add(new  Paragraph(linha1));
            documento.add(new  Paragraph(linha2));
            documento.add(new  Paragraph(linha3));
            documento.add(new  Paragraph(linha4));

        }
        //Fechar o documento
        documento.close();

        //Gerar o relatório em planilha
        //Criar o csv
        CSVWriter escritor = new  CSVWriter(new FileWriter("planilha.csv"));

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
    }
}
