package service;

import model.Produto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculadoraMargemServiceTest {

    private CalculadoraMargemService calculadora;
    private Produto produtoValido;

    @BeforeEach
    void setUp() {
        calculadora = new CalculadoraMargemService();
        // Custo: 25, Taxa: 14%, Frete: 1, Margem Desejada: 50%, Estoque: 100
        produtoValido = new Produto("1", "SKU123", "Calça Jeans", 25.0, 14.0, 1.0, 50.0, 100);
    }

    @Test
    @DisplayName("Deve calcular o preço de venda sugerido corretamente")
    void deveCalcularPrecoVendaSugeridoComSucesso() {
        double precoSugerido = calculadora.CalcularPrecoVendaSugerido(produtoValido);
        // Esperado: 26 / (1 - 0.64) = 72.2222...
        assertEquals(72.22, precoSugerido, 0.01);
    }

    @Test
    @DisplayName("Deve calcular o lucro líquido unitário em reais corretamente")
    void deveCalcularLucroLiquidoReaisComSucesso() {
        double precoEfetivo = 72.22;
        double lucroLiquido = calculadora.calcularLucroLiquidoReais(produtoValido, precoEfetivo);
        // Esperado: 72.22 - 26 - (72.22 * 0.14) = 36.11
        assertEquals(36.11, lucroLiquido, 0.01);
    }

    @Test
    @DisplayName("Deve calcular o lucro total do estoque corretamente")
    void deveCalcularLucroTotalEstoqueComSucesso() {
        double lucroUnitario = 36.11;
        double lucroTotal = calculadora.calcularLucroTotalEstoque(produtoValido, lucroUnitario);
        // Esperado: 36.11 * 100 = 3611.00
        assertEquals(3611.00, lucroTotal, 0.01);
    }

    @Test
    @DisplayName("Deve lançar exceção quando a soma das taxas e margem for igual ou maior que 100%")
    void deveLancarExcecaoQuandoTaxasExcederemCemPorCento() {
        Produto produtoInvalido = new Produto("2", "SKU456", "Camisa", 20.0, 60.0, 2.0, 50.0, 10);

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> calculadora.CalcularPrecoVendaSugerido(produtoInvalido)
        );

        assertTrue(exception.getMessage().contains("não pode ser igual ou maior que 100%"));
    }
}