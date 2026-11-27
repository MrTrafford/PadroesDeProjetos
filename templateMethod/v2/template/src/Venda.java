public class Venda {
    private String produto;
    private int quantidade;
    private double preco;
    private double total;
    public Venda(String produto, int quantidade, double preco) {
        this.produto = produto;
        this.quantidade = quantidade;
        this.preco = preco;
        this.total=preco*quantidade;
    }
    public String getProduto() {
        return produto;
    }
    public int getQuantidade() {
        return quantidade;
    }
    public double getPreco() {
        return preco;
    }
    public double getTotal() {
        return total;
    }
}
