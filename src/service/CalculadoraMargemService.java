package service;

import model.Produto;

public class CalculadoraMargemService {

    /**
     * Calcula o Preço de Venda Sugerido para garantir a margem líquida desejada.
     */
    public double CalcularPrecoVendaSugerido(Produto produto) {
        double custoTotal = produto.getPrecoCusto() + produto.getFreteFixo();
        double percentualDeducoes = (produto.getTaxaPlataformaPorcentagem() + produto.getMargemLucroDesejada()) / 100.0;

        if (percentualDeducoes >= 1.0) {
            throw new IllegalArgumentException("A soma das taxas e da margem não pode ser igual ou maior que 100%.");
        }

        return custoTotal / (1.0 - percentualDeducoes);
    }

    /**
     * Calcula o valor em reais R$ que efetivamente vai para o bolso do vendedor.
     */
    public double calcularLucroLiquidoReais(Produto produto, double precoVendaEfetivo) {
        double valorComissao = precoVendaEfetivo * (produto.getTaxaPlataformaPorcentagem() / 100.0);
        double custoTotal = produto.getPrecoCusto() + produto.getFreteFixo();

        return precoVendaEfetivo - custoTotal - valorComissao;
    }

    /**
     * Calcula o Lucro Total em R$ se todas as unidades do estoque forem vendidas.
     */
    public double calcularLucroTotalEstoque(Produto produto, double lucroUnitarioReais) {
        return lucroUnitarioReais * produto.getQuantidadeEstoque();
    }
}
