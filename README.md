# 🛒 MarketPrice Java - Calculadora de Precificação para E-commerce

O **MarketPrice** é uma aplicação Java desenvolvida para auxiliar vendedores de marketplaces a calcularem com precisão o preço de venda sugerido de seus produtos, considerando custos de fornecedor, taxas de plataformas (Shopee, Mercado Livre, etc.), frete e margem de lucro desejada.

---

## 🛠️ Funcionalidades

- **Cálculo de Preço Sugerido:** Precificação dinâmica baseada no custo total e margens desejadas.
- **Dedução Automática de Taxas:** Apuração exata da comissão retida pela plataforma.
- **Projeção de Lucro em Estoque:** Projeção do retorno financeiro líquido caso todo o estoque seja vendido.
- **Validação de Inputs:** Tratamento de entradas via console com suporte a símbolos (`R$`, `%`, vírgulas/pontos).
- **Tratamento de Exceções:** Bloqueio de simulações com margens inviáveis (superiores a 100%).

---

## ⚙️ Demonstração do Projeto

```text
==================================================
      BEM-VINDO AO MARKETPRICE - PRECIFICAÇÃO     
==================================================
Digite o SKU do produto (ou Enter para N/A): SKU123
Digite o Nome do produto: Calça Jeans
Digite o Preço de Custo (R$): 25,00
Digite a Comissão da Plataforma (%): 14
Digite o Custo de Frete/Embalagem (R$): 1
Digite a Margem de Lucro Desejada (%): 50
Digite a Quantidade em Estoque: 100

==================================================
      RELATÓRIO DE PRECIFICAÇÃO - MARKETPRICE     
==================================================
Produto: Calça Jeans (SKU: SKU123)
Estoque Atual: 100 unidades
Custo Unitário (Fornecedor): R$ 25,00
Frete/Embalagem Fixa: R$ 1,00
--------------------------------------------------
>>> PREÇO DE VENDA SUGERIDO: R$ 72,22
--------------------------------------------------
Deduções e Margem Unitária:
- Comissão da Plataforma (14,0%): R$ 10,11
- Lucro Líquido por Unidade (50,0%): R$ 36,11
--------------------------------------------------
PROJEÇÃO DE VENDAS DO ESTOQUE TOTAL:
>>> LUCRO LÍQUIDO TOTAL (Se vender 100 un): R$ 3.611,11
==================================================
