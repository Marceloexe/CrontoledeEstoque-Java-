package atv_avaliativa;
import java.util.Scanner;

public class Estoque {
    public static void main (String[] args){
    Scanner entrada = new Scanner(System.in);
    
    String [] produtos = new String[10];
    int [] quantidade = new int[10];
    
    int totalProdutos = 0;
    int totalQuantidade = 0;
    
    while(true){
        System.out.println("===== CONTROLE DE ESTOQUE =====");
        System.out.println("1 - Cadastrar Produto");
        System.out.println("2 - Alterar Estoque");
        System.out.println("3 - Mostrar Estoque");
        System.out.println("4 - Sair");
    
        int decisao = entrada.nextInt();
        
        entrada.nextLine();
        
        while (decisao <1 || decisao > 4){
            System.out.println("Opcao invalida, digite um numero de 1 a 4: ");
            decisao = entrada.nextInt();
        }
        
        if(decisao == 1){ 
            if (totalProdutos < produtos.length){
                System.out.println("Digite o nome do produto que deseja cadastrar: ");
                String produto = entrada.nextLine();
                produtos[totalProdutos] = produto;
                totalProdutos++;
            }
            
            if (totalQuantidade < quantidade.length){
                System.out.println("Digite a quantidade do produto: ");
                int estoque = entrada.nextInt();
                quantidade [totalQuantidade] = estoque;
                totalQuantidade++;
                
                System.out.println("Produto cadastrado!");
            }
        }
        
        if(decisao == 2){
            
            System.out.println("\n============ ESTOQUE ATUAL ============");
                for (int i = 0; i < totalProdutos; i++) {
                    System.out.println("Posicao: " + i + " | Produto: "
                    + "" + produtos[i] + " | Quantidade: " + quantidade[i]);
                }
                System.out.println("=======================================\n");
                
            System.out.println("Digite o nome do produto: ");
            String nomeBusca = entrada.nextLine();
            
            int posicaoEncontrada = -1; 
            
            for (int i = 0; i < totalProdutos; i++) {
                if (produtos[i].equalsIgnoreCase(nomeBusca)) {
                    posicaoEncontrada = i; 
                    break;
                }
            } 
            
            if (posicaoEncontrada != -1) {
                System.out.println("Nova quantidade: ");
                int novaQuantidade = entrada.nextInt();
                
                quantidade[posicaoEncontrada] = novaQuantidade;
                
                System.out.println("Estoque atualizado com sucesso!");
                
            } else {
                System.out.println("Produto nao encontrado.");
            }
        };
        
        if(decisao == 3){
            if (totalProdutos == 0){
                System.out.println("Estoque vazio!");
            }
            
            else {
                System.out.println("\n============ ESTOQUE ATUAL ============");
                for (int i = 0; i < totalProdutos; i++) {
                    System.out.println("Posicao: " + i + " | Produto: "
                    + "" + produtos[i] + " | Quantidade: " + quantidade[i]);
                }
                
                int totalItens = 0;
                
                int maiorQuantidade = quantidade[0];
                int menorQuantidade = quantidade[0];
                int posicaoMaior = 0;
                int posicaoMenor = 0;
                
                for (int i = 0; i < totalProdutos; i++) {
                    System.out.println("Posicao: " + i + " | Produto: " 
                        + produtos[i] + " | Quantidade: " + quantidade[i]);
                    
                    totalItens += quantidade[i];
                    
                    if (quantidade[i] > maiorQuantidade) {
                        maiorQuantidade = quantidade[i];
                        posicaoMaior = i; 
                    }
                    
                    if (quantidade[i] < menorQuantidade) {
                        menorQuantidade = quantidade[i];
                        posicaoMenor = i;
                    }
                }
                
                System.out.println("\nProduto com maior estoque: " + 
                        produtos[posicaoMaior] + " (" + maiorQuantidade + ")");
                
                System.out.println("Produto com menor estoque: " 
                        + produtos[posicaoMenor] + " (" + menorQuantidade + ")");
                
                System.out.println("Total de itens armazenados: " + totalItens);
                System.out.println("=======================================\n");
            }
        };
        
        if (decisao == 4){
            System.out.println("Saindo do sistema de estoque...");
            break;
        };
    }
    }
}