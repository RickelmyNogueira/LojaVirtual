import com.produtosdaloja.entity.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Loja {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<ItemCarrinho> produtos = new ArrayList<>();
        boolean continuarComprando = true;

        System.out.println("Bem-vindo à nossa loja virtual");

        while(continuarComprando){
            System.out.println("\nCatalogo:");
            System.out.println("1 - Televisão | preço: 700");
            System.out.println("2 - Video-Game | preço: 1200");
            System.out.println("3 - Radio | preço: 150");
            System.out.println("4 - Tablet | preço: 900");
            System.out.println("5 - Celular | preço: 2000");
            System.out.println("0 - finalizar compra");
            System.out.println("Escolha uma opcao: ");

            int escolha = sc.nextInt();

            if(escolha == 0){
                continuarComprando = false;
                continue;
            }
            System.out.println("Qual a quantidade desejada? ");
            int quantidade = sc.nextInt();

            Produto produtoEscolhido = null;

            if(escolha == 1 ){
                produtoEscolhido = new Televisao("Tv", 800);
            }else if(escolha == 2){
                produtoEscolhido = new VideoGame("Video Game", 1200);
            }else if(escolha == 3){
                produtoEscolhido = new Radio("Radio", 150);
            }else if(escolha == 4){
                produtoEscolhido = new Tablet("Tablet", 900);
            }else if(escolha == 5){
                produtoEscolhido = new Celular("Celular", 2000);
            }else{
                System.out.println("Opção invalida, Tente novamente!");
            }

            ItemCarrinho novoItem = new ItemCarrinho(produtoEscolhido, quantidade);
            produtos.add(novoItem);
        }

        System.out.println("\n===========================");
        System.out.println("    RESUMO DO CARRINHO     ");
        System.out.println("===========================");

        double valorTotal = 0;

        for (ItemCarrinho  item : produtos){
            System.out.println("Quantidade: " +  item.getQuantidade()+ "x");
            item.getProduto().exibirInformacoes();

            double subtotal = item.calcularSubtotal();
            System.out.println("Subtotal: R$ " + subtotal);
            System.out.println("---------------------");

            valorTotal += subtotal;
        }

        System.out.println("TOTAL A PAGAR: R$ " + valorTotal);
        System.out.println("Obrigado pela compra!");

        sc.close();

    }
}
