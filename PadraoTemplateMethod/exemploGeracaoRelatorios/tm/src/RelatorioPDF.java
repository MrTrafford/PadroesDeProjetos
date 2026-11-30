
import java.io.ByteArrayOutputStream;
import java.io.FileOutputStream;

import org.openpdf.text.Document;
import org.openpdf.text.Paragraph;
import org.openpdf.text.pdf.PdfWriter;

public class RelatorioPDF  extends  Relatorio{

    @Override
    protected void formatarConteudo() {
        // TODO Auto-generated method stub
        System.out.println("Formatando o PDF");
        ByteArrayOutputStream baos = new ByteArrayOutputStream();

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
        conteudo = baos.toByteArray();
    }

}
