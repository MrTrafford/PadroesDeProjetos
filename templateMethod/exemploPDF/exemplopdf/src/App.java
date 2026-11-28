import java.io.FileOutputStream;

import org.openpdf.text.Document;
import org.openpdf.text.Paragraph;
import org.openpdf.text.pdf.PdfWriter;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
        // 1. Cria o documento
        Document documento = new Document();

        // 2. Define onde o PDF será salvo
        PdfWriter.getInstance(
            documento,
            new FileOutputStream("relatorio.pdf")
        );

        // 3. Abre o documento
        documento.open();

        // 4. Adiciona conteúdo ao PDF
        documento.add(new Paragraph("Meu primeiro PDF!"));

        documento.add(new Paragraph("Nome: Tiago"));

        documento.add(new Paragraph("Idade: 30"));

        // 5. Fecha o documento
        documento.close();

    }
}
