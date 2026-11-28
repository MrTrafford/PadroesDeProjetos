import org.openpdf.text.Document;
import org.openpdf.text.Font;
import org.openpdf.text.Paragraph;
import org.openpdf.text.pdf.PdfPTable;
import org.openpdf.text.pdf.PdfWriter;

import java.io.ByteArrayOutputStream;

public class RelatorioPDF extends Relatorio {

    @Override
    protected byte[] formatarConteudo()  {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        Document documento = new Document();

        PdfWriter.getInstance(documento, out);
        documento.open();

        Font fonteTitulo = new Font(Font.HELVETICA, 16, Font.BOLD);
        documento.add(new Paragraph("Relatório de Vendas", fonteTitulo));
        documento.add(new Paragraph(" ")); // Espaçamento

        PdfPTable tabela = new PdfPTable(4);
        tabela.addCell("Produto");
        tabela.addCell("Qtd.");
        tabela.addCell("Unitário (R$)");
        tabela.addCell("Total (R$)");

        for (int i= 0; i< dados.size();i++) {
            tabela.addCell(dados.get(i).getProduto());
            tabela.addCell(String.valueOf(dados.get(i).getQuantidade()));
            tabela.addCell(String.format("%.2f", dados.get(i).getPreco()));
            tabela.addCell(String.format("%.2f", dados.get(i).getTotal()));
        }

        documento.add(tabela);
        documento.add(new Paragraph(
            String.format("\nFaturamento Total: R$ %.2f", faturamentoTotal)
        ));

        documento.close();
        return out.toByteArray();
    }

    @Override
    protected String obterExtensao() {
        return "pdf";
    }
}