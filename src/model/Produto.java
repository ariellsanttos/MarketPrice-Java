package model;

public class Produto {
    private String id;
    private String sku;
    private String nome;
    private double precoCusto;
    private double taxaPlataformaPorcentagem; // Ex: 14% de comissão da Shopee/Mercado Livre
    private double freteFixo;
    private double margemLucroDesejada;
    private int quantidadeEstoque;

    public Produto(String id, String sku, String nome, double precoCusto, double taxaPorcentagemPlataforma,
                   double freteFixo, double margemLucroDesejada, int quantidadeEstoque) {
        this.id = id;
        this.sku = sku;
        this.nome = nome;
        this.precoCusto = precoCusto;
        this.taxaPlataformaPorcentagem = taxaPorcentagemPlataforma;
        this.freteFixo = freteFixo;
        this.margemLucroDesejada = margemLucroDesejada;
        this.quantidadeEstoque = quantidadeEstoque;
    }

    public String getId() {return id; }
    public String getSku() { return sku; }
    public String getNome() { return nome; }

    public double getPrecoCusto() { return precoCusto; }
    public void setPrecoCusto(double precoCusto) { this.precoCusto = precoCusto; }

    public double getTaxaPlataformaPorcentagem() { return taxaPlataformaPorcentagem; }
    public void setTaxaPlataformaPorcentagem(double taxaPlataformaPorcentagem) { this.taxaPlataformaPorcentagem = taxaPlataformaPorcentagem; }

    public double getFreteFixo() { return freteFixo; }
    public void setFreteFixo(double FreteFixo) { this.freteFixo = FreteFixo; }

    public double getMargemLucroDesejada() { return margemLucroDesejada; }
    public void setmargemLucroDesejada(double margemLucroDesejada) { this.margemLucroDesejada = margemLucroDesejada; }

    public int getQuantidadeEstoque() { return quantidadeEstoque; }
    public void setQuantidadeEstoque(int quantidadeEstoque) { this.quantidadeEstoque = quantidadeEstoque; }
}
