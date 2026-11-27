import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public abstract class Relatorio {

    

    protected List<Venda> dados = new ArrayList<Venda>();
    protected double faturamentoTotal;

    // TEMPLATE METHOD: define a sequência fixa e imutável do algoritmo
    public final void gerarRelatorio(String nomeArquivoBase) throws Exception {
        System.out.println("Iniciando geração do relatório (" + obterExtensao().toUpperCase() + ")...");
        carregarDados();
        processarInformacoes();
        byte[] conteudoFormatado = formatarConteudo();
        exportarRelatorio(conteudoFormatado, nomeArquivoBase);
        System.out.println("Relatório salvo em: " + nomeArquivoBase + "." + obterExtensao() + "\n");
    }

    // Etapa comum 1: simulação de carregamento (poderia vir de banco de dados ou API)
    protected void carregarDados() {
        dados.add(new Venda("tELEFONE", 2, 2));
    }

    // Etapa comum 2: ordenação e cálculo de agregados
    protected void processarInformacoes() {
        // Ordena as vendas pelo maior valor total primeiro
    dados.sort(Comparator.comparingDouble(Venda::getTotal).reversed());

    // Calcula o faturamento total acumulado
    faturamentoTotal = dados.stream()
            .mapToDouble(Venda::getTotal)
            .sum();
    }

    // Etapa comum 3: escrita física dos bytes gerados pela subclasse
    protected void exportarRelatorio(byte[] conteudo, String nomeArquivoBase) throws IOException {
        Path destino = Path.of(nomeArquivoBase + "." + obterExtensao());
        Files.write(destino, conteudo);
    }

    // Etapas variáveis: delegadas às subclasses concretas
    protected abstract byte[] formatarConteudo() throws Exception;
    protected abstract String obterExtensao();
}