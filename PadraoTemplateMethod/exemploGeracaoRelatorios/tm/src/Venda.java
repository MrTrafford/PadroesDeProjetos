public class Venda {
    private String produto;
    private int quantidade;
    private Double preco;
    private Double total;

    public Venda(String produto, int quantidade,Double preco) {
        this.preco = preco;
        this.produto = produto;
        this.quantidade = quantidade;
        this.total=quantidade*preco;
    }

    public String getProduto() {
        return produto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public Double getPreco() {
        return preco;
    }

    public Double getTotal() {
        return total;
    }
}
