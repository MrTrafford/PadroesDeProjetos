public class App {
    public static void main(String[] args) throws Exception {
        
        Relatorio relatorioPDF = new RelatorioPDF();
        relatorioPDF.gerarRelatorio("relatorio.pdf");
        Relatorio relatorioCSV = new RelatorioCSV();
        relatorioCSV.gerarRelatorio("relatorio.csv");
       
    }
}
