# Loja Virtual com Carrinho de Compras
 
Aplicação de console em Java que simula uma loja virtual. O usuário escolhe produtos de um catálogo, informa a quantidade de cada um e, ao finalizar, recebe o resumo do carrinho com subtotais e o total a pagar.
 
## Como funciona
 
1. O catálogo é exibido com cinco produtos: Televisão, Video-Game, Rádio, Tablet e Celular.
2. O usuário escolhe um produto e informa a quantidade desejada.
3. Cada escolha vira um `ItemCarrinho`, que guarda o produto e a quantidade, e é adicionada à lista do carrinho.
4. Ao digitar `0`, a compra é finalizada e o programa exibe o resumo com quantidade, dados do produto e subtotal de cada item, além do total a pagar.
 
## Estrutura
 
| Arquivo | Descrição |
|---|---|
| `Loja.java` | Classe principal: catálogo, leitura das escolhas e resumo do carrinho |
| `com/produtosdaloja/entity/Produto.java` | Classe abstrata com nome, preço e `exibirInformacoes` |
| `com/produtosdaloja/entity/Televisao.java` | Produto: televisão |
| `com/produtosdaloja/entity/VideoGame.java` | Produto: video game |
| `com/produtosdaloja/entity/Radio.java` | Produto: rádio |
| `com/produtosdaloja/entity/Tablet.java` | Produto: tablet |
| `com/produtosdaloja/entity/Celular.java` | Produto: celular |
| `com/produtosdaloja/entity/ItemCarrinho.java` | Item do carrinho: produto, quantidade e cálculo do subtotal |

## Exemplo de execução
 
```
Bem-vindo à nossa loja virtual
 
Catalogo:
1 - Televisão | preço: 700
2 - Video-Game | preço: 1200
3 - Radio | preço: 150
4 - Tablet | preço: 900
5 - Celular | preço: 2000
0 - finalizar compra
Escolha uma opcao:
2
Qual a quantidade desejada?
1
 
Catalogo:
...
Escolha uma opcao:
3
Qual a quantidade desejada?
2
 
Catalogo:
...
Escolha uma opcao:
0
 
===========================
    RESUMO DO CARRINHO
===========================
Quantidade: 1x
Produto: Video Game
Preço: 1200
Subtotal: R$ 1200.0
---------------------
Quantidade: 2x
Produto: Radio
Preço: 150
Subtotal: R$ 300.0
---------------------
TOTAL A PAGAR: R$ 1500.0
Obrigado pela compra!
```
 
## Conceitos praticados
 
- Herança com classe abstrata (`Produto`) e subclasses
- Polimorfismo: a variável `Produto` recebe qualquer produto da loja
- Composição: `ItemCarrinho` contém um `Produto`
- Encapsulamento com atributos `private` e getters
- Lista dinâmica com `ArrayList`
- Menu com laço `while` e variável de controle
- Organização em pacotes (`com.produtosdaloja.entity`)
