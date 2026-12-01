
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;



public abstract class Relatorio {
    protected   ArrayList <Venda>listaDeVendas;

    protected  String nomeArquivo;
    protected  Double totalGeral;

    protected  byte[] conteudo;
    //Método template
    public  void gerarRelatorio(String nomeArquivo) throws Exception{
        //Coordenar as estapas do processo de geração de relatório
        this.nomeArquivo=nomeArquivo;
        carregarDados();
        processarInformacoes();
        formatarConteudo();
        exportarRelatorio();
    }
    //Etapa 1
    private void carregarDados(){
        System.out.println("Carregando dados");
        listaDeVendas  = new ArrayList<Venda>();
        listaDeVendas.add(new Venda("Smartphone", 2, 2000.0));
        listaDeVendas.add(new Venda("Smartwatch", 3, 200.0));
        listaDeVendas.add(new Venda("TV", 4, 3000.0));

    }
    //Etapa 2
    private void processarInformacoes(){
        System.out.println("Processando informações");
        this.totalGeral =0.0;
        for (int i = 0; i < listaDeVendas.size(); i++) {
            totalGeral=totalGeral+listaDeVendas.get(i).getTotal();
        }
    }
    //Etapa 3
    protected abstract void formatarConteudo() throws  Exception;
    //Etapa 4
    private void exportarRelatorio() throws Exception{
        System.out.println("Exportando o relatório");
        FileOutputStream arquivo = new FileOutputStream(nomeArquivo);
        arquivo.write(conteudo);
        arquivo.close();
    }
    

}
