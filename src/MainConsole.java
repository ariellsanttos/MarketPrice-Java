package service;

import model.Produto;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.Scanner;

public class MainConsole {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CalculadoraMargemService calculadora = new CalculadoraMargemService();

        // Formatador para Moeda Brasileira (R$ 3.611,11)
        NumberFormat formatoMoeda = NumberFormat.getCurrencyInstance(Locale.of("pt", "BR"));

        boolean continuar = true;

        while (continuar) {
            System.out.println("\n==================================================");
            System.out.println("      BEM-VINDO AO MARKETPRICE - PRECIFICAÇÃO     ");
            System.out.println("==================================================");

            System.out.print("Digite o SKU do produto (ou Enter para N/A): ");
            String sku = scanner.nextLine().trim();
            if (sku.isEmpty()) {
                sku = "N/A";
            }

            System.out.print("Digite o Nome do produto: ");
            String nome = scanner.nextLine();

            double precoCusto = lerDoubleValidado(scanner, "Digite o Preço de Custo (R$): ");
            double taxaPlataforma = lerDoubleValidado(scanner, "Digite a Comissão da Plataforma (%): ");
            double freteFixo = lerDoubleValidado(scanner, "Digite o Custo de Frete/Embalagem (R$): ");
            double margemLucro = lerDoubleValidado(scanner, "Digite a Margem de Lucro Desejada (%): ");
            int estoque = lerIntValidado(scanner, "Digite a Quantidade em Estoque: ");

            // Instancia o produto
            Produto produtoUsuario = new Produto(
                    "1", sku, nome, precoCusto, taxaPlataforma, freteFixo, margemLucro, estoque
            );

            try {
                // Realiza os cálculos
                double precoSugerido = calculadora.CalcularPrecoVendaSugerido(produtoUsuario);
                double lucroLiquidoReais = calculadora.calcularLucroLiquidoReais(produtoUsuario, precoSugerido);
                double valorComissao = precoSugerido * (produtoUsuario.getTaxaPlataformaPorcentagem() / 100.0);
                double lucroTotalEstoque = calculadora.calcularLucroTotalEstoque(produtoUsuario, lucroLiquidoReais);

                // Exibe o relatório com formatação profissional de moeda
                System.out.println("\n==================================================");
                System.out.println("      RELATÓRIO DE PRECIFICAÇÃO - MARKETPRICE     ");
                System.out.println("==================================================");
                System.out.println("Produto: " + produtoUsuario.getNome() + " (SKU: " + produtoUsuario.getSku() + ")");
                System.out.println("Estoque Atual: " + produtoUsuario.getQuantidadeEstoque() + " unidades");
                System.out.println("Custo Unitário (Fornecedor): " + formatoMoeda.format(produtoUsuario.getPrecoCusto()));
                System.out.println("Frete/Embalagem Fixa: " + formatoMoeda.format(produtoUsuario.getFreteFixo()));
                System.out.println("--------------------------------------------------");
                System.out.println(">>> PREÇO DE VENDA SUGERIDO: " + formatoMoeda.format(precoSugerido));
                System.out.println("--------------------------------------------------");
                System.out.println("Deduções e Margem Unitária:");
                System.out.printf("- Comissão da Plataforma (%.1f%%): %s%n", produtoUsuario.getTaxaPlataformaPorcentagem(), formatoMoeda.format(valorComissao));
                System.out.printf("- Lucro Líquido por Unidade (%.1f%%): %s%n", produtoUsuario.getMargemLucroDesejada(), formatoMoeda.format(lucroLiquidoReais));
                System.out.println("--------------------------------------------------");
                System.out.println("PROJEÇÃO DE VENDAS DO ESTOQUE TOTAL:");
                System.out.println(">>> LUCRO LÍQUIDO TOTAL (Se vender " + produtoUsuario.getQuantidadeEstoque() + " un): " + formatoMoeda.format(lucroTotalEstoque));
                System.out.println("==================================================");

            } catch (IllegalArgumentException e) {
                System.out.println("\n[ERRO DE CÁLCULO]: " + e.getMessage());
                System.out.println("Por favor, execute novamente e informe valores ou margens válidas.");
            }

            // Pergunta se deseja fazer outra simulação
            System.out.print("\nDeseja realizar outro cálculo? (S/N): ");
            String resposta = scanner.nextLine().trim();
            if (!resposta.equalsIgnoreCase("S")) {
                continuar = false;
                System.out.println("\nObrigado por utilizar o MarketPrice! Programa encerrado.");
            }
        }

        scanner.close();
    }

    private static double lerDoubleValidado(Scanner scanner, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine();
            entrada = entrada.replace("R$", "").replace("%", "").replace(" ", "").replace(",", ".");

            try {
                return Double.parseDouble(entrada);
            } catch (NumberFormatException e) {
                System.out.println(" Entrada inválida! Por favor, insira apenas um valor numérico válido.\n");
            }
        }
    }

    private static int lerIntValidado(Scanner scanner, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine().trim();

            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println(" Valor de estoque inválido! Favor colocar um número inteiro.\n");
            }
        }
    }
}
