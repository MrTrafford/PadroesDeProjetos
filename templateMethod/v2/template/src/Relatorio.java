import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public abstract class Relatorio {

    

    protected ArrayList<Venda> dados = new ArrayList<Venda>();
    //Cria um ArraList chamada dados

    protected double faturamentoTotal;
    //Variável que calcula o faturamento total

    // TEMPLATE METHOD: define a sequência fixa e imutável do algoritmo
    public final void gerarRelatorio(String nomeArquivoBase) throws Exception {
        System.out.println("Iniciando geração do relatório (" + obterExtensao() + ")...");
        carregarDados();
        processarInformacoes();
        byte[] conteudoFormatado = formatarConteudo();
        exportarRelatorio(conteudoFormatado, nomeArquivoBase);
        System.out.println("Relatório salvo em: " + nomeArquivoBase + "." + obterExtensao() + "\n");
    }

    // Etapa comum 1: simulação de carregamento (poderia vir de banco de dados ou API)
    protected void carregarDados() {
        dados.add(new Venda("Telefone", 2, 2000));
        dados.add(new Venda("TV", 5, 4000));
        dados.add(new Venda("SmartWatch", 7, 200));
    }

    // Etapa comum 2: ordenação e cálculo de agregados
    protected void processarInformacoes() {

        // Ordena as vendas pelo maior valor total primeiro
    dados.sort(Comparator.comparingDouble(Venda::getTotal).reversed());

    // Calcula o faturamento total acumulado
    for (int i =0;i<dados.size();i++){
        faturamentoTotal=faturamentoTotal+dados.get(i).getTotal();
    }
    }

    // Etapa comum 3: escrita física dos bytes gerados pela subclasse
    protected void exportarRelatorio(byte[] conteudo, String nomeArquivoBase) throws IOException {
        Path destino = Path.of(nomeArquivoBase + "." + obterExtensao());
        Files.write(destino, conteudo);
    }

    // Etapas variáveis: delegadas às subclasses concretas
    protected abstract byte[] formatarConteudo();
    protected abstract String obterExtensao();
}