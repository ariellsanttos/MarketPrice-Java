import model.Produto;
import service.CalculadoraMargemService;

public class Main {
    public static void main(String[] args) {

        //1. Criando um produto de teste (Exemplo: Kit Teclado e mouse Gamer)
        // ID, SKU, Nome, Preço Custo, Taxa Plataforma %, Frete Fixo R$, Margem Lucro %, Estoque
        Produto produto1 = new Produto(
                "1",
                "TECL-GAMER-01",
                "Teclado Mecânico RGB",
                80.00,
                14.00,
                6.00,
                20.00,
                15
        );

        // 2. Instanciamento nosso serviço de cálculo
        CalculadoraMargemService calculadora = new CalculadoraMargemService();

        // 3. Calculando o preço de venda sugerido
        double precoSugerido = calculadora.CalcularPrecoVendaSugerido(produto1);

        // 4. Calculando o lucro em reais R$ se vendermos por esse preço
        double lucroLiquidoReais = calculadora.calcularLucroLiquidoReais(produto1, precoSugerido);
        double valorComissao = precoSugerido * (produto1.getTaxaPlataformaPorcentagem() / 100.0);

        System.out.println("==================================================");
        System.out.println("      RELATÓRIO DE PRECIFICAÇÃO - MARKETPRICE     ");
        System.out.println("==================================================");
        System.out.println("Produto: " + produto1.getNome() + " (SKU: " + produto1.getSku() + ")");
        System.out.println("Custo do Fornecedor :R$ " + String.format("%.2f", produto1.getPrecoCusto()));
        System.out.println("Frete/Embalagem Fixa: R$ " + String.format("%.2f", produto1.getFreteFixo()));
        System.out.println("--------------------------------------------------");
        System.out.println(">>> PREÇO DE VENDA SUGERIDO: R$ " + String.format("%.2f", precoSugerido));
        System.out.println("--------------------------------------------------");
        System.out.println("Deduções e Margem:");
        System.out.printf("- Comissão da Plataforma (%.1f%%): R$ %.2f%n", produto1.getTaxaPlataformaPorcentagem(), valorComissao);
        System.out.println("- Lucro Líquido Real (" + produto1.getMargemLucroDesejada() + "%): R$ " + String.format("%.2f", lucroLiquidoReais));
        System.out.println("==================================================");
    }
}
