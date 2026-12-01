import java.io.ByteArrayOutputStream;

import org.openpdf.text.Document;
import org.openpdf.text.Paragraph;
import org.openpdf.text.pdf.PdfWriter;



public class RelatorioPDF extends Relatorio {

    @Override
    protected void formatarConteudo() throws Exception {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();

        // 1. Cria o documento
        Document documento = new Document();

        // 2. Define que o PDF será montado em memória
        PdfWriter.getInstance(documento, baos);

        // 3. Abre o documento
        documento.open();

        // 4. Adiciona conteúdo ao PDF
        documento.add(new Paragraph("Relatório de vendas"));
        for (int i = 0; i < listaDeVendas.size(); i++) {
            documento.add(new Paragraph("-------------------"));
            String linha1 = "Produto:   " + listaDeVendas.get(i).getProduto();
            String linha2 = "Preço " + listaDeVendas.get(i).getPreco();
            String linha3 = "Quantidade " + listaDeVendas.get(i).getQuantidade();
            String linha4 = "Total " + listaDeVendas.get(i).getTotal();
            documento.add(new Paragraph(linha1));
            documento.add(new Paragraph(linha2));
            documento.add(new Paragraph(linha3));
            documento.add(new Paragraph(linha4));
        }

        // 5. Fecha o documento e guarda os bytes gerados
        documento.close();
        conteudo = baos.toByteArray();
    }
}