import java.util.List;

public class App {
    public static void main(String[] args) throws Exception {
       List<Relatorio> relatorios = List.of(
            new RelatorioPDF()
            
        );

        for (Relatorio relatorio : relatorios) {
            relatorio.gerarRelatorio("relatorio_vendas");
        }
    }
}
